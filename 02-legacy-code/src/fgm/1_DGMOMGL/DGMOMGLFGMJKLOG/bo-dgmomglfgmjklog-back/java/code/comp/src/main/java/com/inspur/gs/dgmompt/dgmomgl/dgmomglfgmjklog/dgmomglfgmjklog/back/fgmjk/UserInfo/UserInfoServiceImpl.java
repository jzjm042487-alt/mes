package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.UserInfo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.AssemblyPlan.AssemblyPlanSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding.DgMomBgRecordsMx;
import com.alibaba.fastjson.JSON;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.DisDataStrsDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.EmpBasicInfoDisDataStrDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.OrgDisDataStrDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.webservice.SyncDataService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.BaseRuntimeException;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.StringUtils;

import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.sysmanager.api.common.TreeFilter;
import io.iec.edp.caf.sysmanager.api.data.group.GroupEntity;
import io.iec.edp.caf.sysmanager.api.data.org.GSPSysOrg;
import io.iec.edp.caf.sysmanager.api.data.org.SysOrgType;
import io.iec.edp.caf.sysmanager.api.data.user.User;
import io.iec.edp.caf.sysmanager.api.data.user.UserExtend;
import io.iec.edp.caf.sysmanager.api.data.user.UserType;
import io.iec.edp.caf.sysmanager.api.manager.org.SysOrgManager;
import io.iec.edp.caf.sysmanager.api.manager.user.UserManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;


@Service
public class UserInfoServiceImpl implements UserInfoService {

    private static final Logger log = LoggerFactory.getLogger(UserInfoServiceImpl.class);

    @Override
    public AjaxResult getEmpList() {
        log.info("getEmpList 开始");
        Connection conn = null;
        AjaxResult ajaxResult = null;
        List<TEmp> empList = new ArrayList<>();
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            // 获取员工列表SQL
            String sql = UserInfoSql.getEmpListSql().toString();
            empList = JDBCUtils.getForList(conn, TEmp.class, sql);
            if (empList == null) {
                empList = new ArrayList<>();
            }

            // 处理员工信息，同步到CAF系统
            log.info("getEmpList 查询到员工数量: {}", empList.size());
            if (!empList.isEmpty()) {
                processEmpList(empList, conn);
            }

            conn.commit();
            ajaxResult = AjaxResult.success("查询成功！", empList);
            log.info("getEmpList 完成, 结果: {}", ajaxResult != null ? "成功" : "失败");
        } catch (BaseRuntimeException e) {
            log.error("getEmpList 业务异常: {}", e.getAlterErrMessage(), e);
            JDBCUtils.dataRollback(conn);
            ajaxResult = AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            log.error("getEmpList 系统异常", e);
            JDBCUtils.dataRollback(conn);
            ajaxResult = AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

        return ajaxResult;
    }


    /**
     * 组织同步：查询临时组织表 T_ORG，按 C_ORG_ID 判断浪潮库中是否存在，不存在则同步创建。
     *
     * @return
     */
    @Override
    public AjaxResult getOrganizationList() {
        log.info("getOrganizationList 开始");
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            // 1. 查询临时组织表 T_ORG（有效状态）
            String tOrgSql = UserInfoSql.getTOrgListSql().toString();
            List<TOrg> orgList = JDBCUtils.getForList(conn, TOrg.class, tOrgSql);
            if (orgList == null || orgList.isEmpty()) {
                log.info("getOrganizationList 暂无待同步组织数据");
                conn.commit();
                return AjaxResult.success("暂无待同步组织数据");
            }
            log.info("getOrganizationList 待同步组织数量: {}", orgList.size());
            SysOrgManager sysOrgManager = (SysOrgManager) SpringBeanUtils.getBean(SysOrgManager.class);
            // 根组织ID（测试环境；正式环境可改为 d685281b-b0c7-0922-0888-e216ada6ebad）
            //String rootParentId = "9525b38f-2419-3c3f-820b-2dd6161a4d5f";
            int successCount = 0;
            int existedSkipCount = 0;
            int parentMissingSkipCount = 0;
            int invalidSkipCount = 0;
            int failCount = 0;
            int total = orgList.size();
            int idx = 0;

            for (TOrg tOrg : orgList) {
                idx++;
                try {
                    //G50272562
                    String orgId = tOrg.getC_ORG_ID();
                    if (StringUtils.isEmpty(orgId)) {
                        invalidSkipCount++;
                        log.warn("getOrganizationList 跳过[无效数据] 序号={}/{}, C_ORG_ID为空", idx, total);
                        continue;
                    }
                    log.info("getOrganizationList 处理组织 序号={}/{}, C_ORG_ID={}, C_ORG_PARENTID={}",
                            idx, total, orgId, tOrg.getC_ORG_PARENTID());
                    // 2. 根据 C_ORG_ID 判断浪潮库中是否存在
                    TreeFilter filter = new TreeFilter();
                    filter.setCode(orgId);
                    List<GSPSysOrg> existList = sysOrgManager.getOrgsByFilter(filter);
                    if (existList != null && !existList.isEmpty()) {
                        existedSkipCount++;
                        log.debug("getOrganizationList 组织已存在于浪潮库，跳过, C_ORG_ID={}", orgId);
                        continue;
                    }
                    // 3. 获取父级在浪潮库中的 id（C_ORG_PARENTID 格式如 G50272569_氢能子公司，取前半段为父级编码）
                    String parentIdInLangChao;
                    if (StringUtils.isEmpty(tOrg.getC_ORG_PARENTID())) {
                        parentMissingSkipCount++;
                        log.warn("getOrganizationList 上级为空，跳过, C_ORG_ID={}", orgId);
                        continue;
                    }
                    String parentCode = tOrg.getC_ORG_PARENTID().contains("_")
                            ? tOrg.getC_ORG_PARENTID().split("_")[0].trim()
                            : tOrg.getC_ORG_PARENTID().trim();
                    log.debug("getOrganizationList 父级编码解析完成, C_ORG_ID={}, parentCode={}", orgId, parentCode);
                    TreeFilter parentFilter = new TreeFilter();
                    parentFilter.setCode(parentCode);
                    List<GSPSysOrg> parentOrgList = sysOrgManager.getOrgsByFilter(parentFilter);
                    if (parentOrgList == null || parentOrgList.isEmpty()) {
                        parentMissingSkipCount++;
                        log.warn("getOrganizationList 父级在浪潮库不存在，跳过, C_ORG_ID={}, parentCode={}", orgId, parentCode);
                        continue;
                    }
                    parentIdInLangChao = parentOrgList.get(0).getId();
                    // 4. 浪潮库不存在，按 T_ORG 数据创建组织（抽成单独方法，便于调用测试）
                    String orgName = tOrg.getC_ORG_FULLCNAME();
                    Integer layer = parentOrgList.get(0).getLayer() + 1;
                    log.info("getOrganizationList 准备创建组织, C_ORG_ID={}, orgName={}, parentIdInLangChao={}, layer={}",
                            orgId, orgName, parentIdInLangChao, layer);
                    createSysOrg(orgId, orgName, parentIdInLangChao, sysOrgManager, layer);
                    // 5. 标记该条已同步到浪潮库，后续不会二次同步
                    JDBCUtils.update(conn, UserInfoSql.updateTOrgLangChaoSyncedSql(), orgId);
                    successCount++;
                    log.info("getOrganizationList 组织同步成功, C_ORG_ID={}, orgName={}", orgId, orgName);
                } catch (Exception e) {
                    failCount++;
                    log.error("getOrganizationList 组织同步失败, C_ORG_ID={}", tOrg.getC_ORG_ID(), e);
                }
            }
            conn.commit();
            log.info("getOrganizationList 完成, total={}, successCount={}, existedSkipCount={}, parentMissingSkipCount={}, invalidSkipCount={}, failCount={}",
                    total, successCount, existedSkipCount, parentMissingSkipCount, invalidSkipCount, failCount);
            return AjaxResult.success("组织同步完成");
        } catch (BaseRuntimeException e) {
            log.error("getOrganizationList 业务异常: {}", e.getAlterErrMessage(), e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            log.error("getOrganizationList 系统异常", e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 测试创建组织：直接在浪潮库中创建单个组织节点，便于验证 createSysOrg 逻辑。
     */
    @Override
    public AjaxResult testCreateOrg(String orgId, String orgName, String parentCode) {
        log.info("testCreateOrg 开始, orgId={}, orgName={}, parentCode={}", orgId, orgName, parentCode);
        try {
            if (StringUtils.isEmpty(orgId) || StringUtils.isEmpty(orgName) || StringUtils.isEmpty(parentCode)) {
                log.warn("testCreateOrg 参数为空");
                return AjaxResult.error("参数 orgId、orgName、parentCode 不能为空！");
            }
            SysOrgManager sysOrgManager = (SysOrgManager) SpringBeanUtils.getBean(SysOrgManager.class);

            // 根据 parentCode 查询父级在浪潮库中的组织
            TreeFilter parentFilter = new TreeFilter();
            parentFilter.setCode("DG_"+parentCode.trim());

            List<GSPSysOrg> parentOrgList = sysOrgManager.getOrgsByFilter(parentFilter);
            if (parentOrgList == null || parentOrgList.isEmpty()) {
                log.warn("testCreateOrg 父级组织不存在, parentCode={}", parentCode);
                return AjaxResult.error("父级组织不存在，parentCode=" + parentCode);
            }
            String parentIdInLangChao = parentOrgList.get(0).getId();
            Integer layer = parentOrgList.get(0).getLayer() + 1;
            // 创建组织
            createSysOrg(orgId.trim(), orgName.trim(), parentIdInLangChao, sysOrgManager, layer);
            log.info("testCreateOrg 创建成功, orgId={}", orgId);
            return AjaxResult.success("测试创建组织成功，orgId=" + orgId);

        } catch (Exception e) {
            log.error("testCreateOrg 失败, orgId={}", orgId, e);
            return AjaxResult.error("测试创建组织失败：" + e.getMessage());
        }
    }

    /**
     * 从临时表 T_ORG 读取组织数据（SQL 与 getOrganizationList 保持一致），
     * 逐条封装为 DisDataStrsDTO 后调用 pum 的 syncOrgBasicInfo 接口进行同步。
     *
     * <p>处理说明：
     * <ol>
     *   <li>查询 T_ORG 待同步组织；无数据时直接返回成功提示</li>
     *   <li>逐条组装 DTO 并调用 pum，同步结果按成功/失败/跳过分类统计</li>
     *   <li>同步成功后更新 T_ORG 同步标记；编辑场景下按需重算组织层级路径</li>
     *   <li>方法结束时返回汇总信息（okCount、failCount、skipCount、failDetail）</li>
     * </ol>
     *
     * <p>事务说明：每条 PUM 成功后的本地更新单独开启事务并立即提交（处理一条提交一条）；
     * 查询与远程调用在自动提交模式下执行，不在 PUM 期间持有写锁。
     */
    @Override
    public AjaxResult syncTOrgViaPumOrgBasicInfo() {
        log.info("===== syncTOrgViaPumOrgBasicInfo 开始 =====");
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(true);
            String tOrgSql = UserInfoSql.getTOrgListSql().toString();
            List<TOrg> orgList = JDBCUtils.getForList(conn, TOrg.class, tOrgSql);
            if (orgList == null || orgList.isEmpty()) {
                log.info("syncTOrgViaPumOrgBasicInfo 暂无待同步 T_ORG 数据");
                return AjaxResult.success("暂无待同步 T_ORG 数据");
            }
            log.info("syncTOrgViaPumOrgBasicInfo 查询到待同步组织数={}", orgList.size());
            SyncDataService syncDataService = SpringBeanUtils.getBean(SyncDataService.class);
            int okCount = 0;
            int failCount = 0;
            int skipCount = 0;
            Map<String, String> failDetail = new HashMap<>();
            for (TOrg tOrg : orgList) {
                OrgDisDataStrDTO dto = buildOrgDisDataFromTOrg(tOrg);
                if (dto == null) {
                    skipCount++;
                    log.warn("syncTOrgViaPumOrgBasicInfo 跳过无效组织数据, C_ORG_ID={}", tOrg.getC_ORG_ID());
                    continue;
                }
                DisDataStrsDTO<OrgDisDataStrDTO> one = new DisDataStrsDTO<>();
                one.setParameters(Collections.singletonList(dto));
                log.info("syncTOrgViaPumOrgBasicInfo 单条请求 C_ORG_ID={}, JSON: {}", tOrg.getC_ORG_ID(), JSON.toJSONString(one));
                boolean isEditOrg = existsAdminOrgByCode(conn, tOrg.getC_ORG_ID());
                ResultDTO result = syncDataService.syncOrgBasicInfo(one);
                if (result != null && "S".equals(result.getResult())) {
                    boolean localCommitted = false;
                    try {
                        conn.setAutoCommit(false);
                        applyLocalStateAfterPumOrgSuccess(conn, tOrg, isEditOrg);
                        applyLocalMasterOrgStateAfterPumOrgSuccess(conn, tOrg, isEditOrg);
                        conn.commit();
                        localCommitted = true;
                    } catch (Exception ex) {
                        JDBCUtils.dataRollback(conn);
                        failCount++;
                        failDetail.put(tOrg.getC_ORG_ID(), "PUM 成功但本地更新失败: " + ex.getMessage());
                        log.error("syncTOrgViaPumOrgBasicInfo 本地持久化失败 C_ORG_ID={}", tOrg.getC_ORG_ID(), ex);
                    } finally {
                        restoreAutoCommitQuietly(conn);
                    }
                    if (localCommitted) {
                        okCount++;
                    }
                } else {
                    failCount++;
                    String msg = result == null ? "pum 返回 null" : String.valueOf(result.getParameters());
                    failDetail.put(tOrg.getC_ORG_ID(), msg);
                    log.warn("syncTOrgViaPumOrgBasicInfo 单条失败 C_ORG_ID={}, result={}", tOrg.getC_ORG_ID(), result);
                }
            }
            Map<String, Object> summary = new HashMap<>();
            summary.put("okCount", okCount);
            summary.put("failCount", failCount);
            summary.put("skipCount", skipCount);
            summary.put("failDetail", failDetail.isEmpty() ? null : failDetail);
            if (okCount == 0 && failCount == 0 && skipCount > 0) {
                log.warn("syncTOrgViaPumOrgBasicInfo 全部跳过, summary={}", summary);
                return AjaxResult.warn("无有效可同步的组织数据（请检查名称、上级 C_ORG_PARENTID）", summary);
            }
            if (failCount > 0) {
                log.info("syncTOrgViaPumOrgBasicInfo 完成(部分失败), summary={}", summary);
                return AjaxResult.warn("逐条同步结束：成功 " + okCount + "，失败 " + failCount + "，跳过 " + skipCount, summary);
            }
            log.info("syncTOrgViaPumOrgBasicInfo 全部成功, okCount={}", okCount);
            return AjaxResult.success("pum 组织逐条同步成功，共 " + okCount + " 条", summary);
        } catch (BaseRuntimeException e) {
            log.error("syncTOrgViaPumOrgBasicInfo 业务异常: {}", e.getAlterErrMessage(), e);
            JDBCUtils.dataRollback(conn);
            log.info("syncTOrgViaPumOrgBasicInfo 业务异常后已回滚");
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            log.error("syncTOrgViaPumOrgBasicInfo 系统异常", e);
            JDBCUtils.dataRollback(conn);
            log.info("syncTOrgViaPumOrgBasicInfo 系统异常后已回滚");
            return AjaxResult.error("系统异常：" + e.getMessage());
        } finally {
            restoreAutoCommitQuietly(conn);
            JDBCUtils.closeResource(conn, null, null);
            log.info("===== syncTOrgViaPumOrgBasicInfo 结束 =====");
        }
    }

    private void restoreAutoCommitQuietly(Connection conn) {
        if (conn == null) {
            return;
        }
        try {
            if (!conn.getAutoCommit()) {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            log.warn("restoreAutoCommitQuietly 失败", e);
        }
    }

    /**
     * PUM 已成功前提下，单条事务内更新 T_ORG 同步标记并按需维护 BFADMINORGANIZATION 路径。
     * 调用方须已 {@code conn.setAutoCommit(false)}，由调用方 commit/rollback。
     */
    private void applyLocalStateAfterPumOrgSuccess(Connection conn, TOrg tOrg, boolean isEditOrg) throws Exception {
        JDBCUtils.update(conn, UserInfoSql.updateTOrgLangChaoSyncedSql(), tOrg.getC_ORG_ID());
        if (!isEditOrg) {
            return;
        }
        String parentRaw = tOrg.getC_ORG_PARENTID();
        if (StringUtils.isEmpty(parentRaw)) {
            return;
        }
        String parentCode = parentRaw.contains("_")
                ? parentRaw.split("_")[0].trim()
                : parentRaw.trim();
        if (StringUtils.isEmpty(parentCode)) {
            return;
        }
        String oldParentCode = JDBCUtils.getValue(
                conn,
                "SELECT PNTHRINFO_PARENTELEMENT FROM BFADMINORGANIZATION WHERE CODE = ?",
                tOrg.getC_ORG_ID()
        );
        String oldParentTrimmed = StringUtils.isEmpty(oldParentCode) ? "" : oldParentCode.trim();
        if (parentCode.equals(oldParentTrimmed)) {
            log.info("syncTOrgViaPumOrgBasicInfo 父级未变化，跳过路径层级重算: C_ORG_ID={}, parentCode={}",
                    tOrg.getC_ORG_ID(), parentCode);
            return;
        }
        String oldTreeInfoPath = JDBCUtils.getValue(
                conn,
                "SELECT TREEINFO_PATH FROM BFADMINORGANIZATION WHERE CODE = ?",
                tOrg.getC_ORG_ID()
        );
        String newTreeInfoPath = buildNextTreeInfoPath(conn, parentCode, tOrg.getC_ORG_ID());
        if (StringUtils.isEmpty(newTreeInfoPath)) {
            log.warn("syncTOrgViaPumOrgBasicInfo 生成 TREEINFO_PATH 失败，跳过 BFADMIN 路径更新: C_ORG_ID={}, parentCode={}",
                    tOrg.getC_ORG_ID(), parentCode);
            return;
        }
        int treeInfoLayer = newTreeInfoPath.length() / 4;
        JDBCUtils.update(
                conn,
                "UPDATE BFADMINORGANIZATION " +
                        "SET PNTHRINFO_PARENTELEMENT = ?, " +
                        " TREEINFO_PATH = ?,TREEINFO_LAYER=? " +
                        "WHERE CODE = ?",
                parentCode, newTreeInfoPath,
                treeInfoLayer,
                tOrg.getC_ORG_ID()
        );
        if (!StringUtils.isEmpty(oldTreeInfoPath) && !oldTreeInfoPath.equals(newTreeInfoPath)) {
            int descendantUpdated = JDBCUtils.update(
                    conn,
                    "UPDATE BFADMINORGANIZATION " +
                            "SET TREEINFO_PATH = ? || SUBSTR(TREEINFO_PATH, LENGTH(?) + 1), " +
                            " TREEINFO_LAYER = LENGTH(? || SUBSTR(TREEINFO_PATH, LENGTH(?) + 1)) / 4 " +
                            "WHERE TREEINFO_PATH LIKE ? || '%' " +
                            "AND CODE <> ?",
                    newTreeInfoPath, oldTreeInfoPath,
                    newTreeInfoPath, oldTreeInfoPath,
                    oldTreeInfoPath, tOrg.getC_ORG_ID()
            );
            log.info("syncTOrgViaPumOrgBasicInfo 级联更新后代组织路径 C_ORG_ID={}, oldPath={}, newPath={}, updated={}",
                    tOrg.getC_ORG_ID(), oldTreeInfoPath, newTreeInfoPath, descendantUpdated);
        }
    }

    /**
     * PUM 已成功前提下，按需维护 BFMASTERORGANIZATION 路径。
     * 注意：T_ORG 同步标记由调用方通过 applyLocalStateAfterPumOrgSuccess 统一更新，此处不再重复执行。
     * 调用方须已 {@code conn.setAutoCommit(false)}，由调用方 commit/rollback。
     */
    private void applyLocalMasterOrgStateAfterPumOrgSuccess(Connection conn, TOrg tOrg, boolean isEditOrg) throws Exception {
        if (!isEditOrg) {
            return;
        }
        String parentRaw = tOrg.getC_ORG_PARENTID();
        if (StringUtils.isEmpty(parentRaw)) {
            return;
        }
        String parentCode = parentRaw.contains("_")
                ? parentRaw.split("_")[0].trim()
                : parentRaw.trim();
        if (StringUtils.isEmpty(parentCode)) {
            return;
        }
        String oldParentCode = JDBCUtils.getValue(
                conn,
                "SELECT PNTHRINFO_PARENTELEMENT FROM BFMASTERORGANIZATION WHERE CODE = ?",
                tOrg.getC_ORG_ID()
        );
        String oldParentTrimmed = StringUtils.isEmpty(oldParentCode) ? "" : oldParentCode.trim();
        if (parentCode.equals(oldParentTrimmed)) {
            log.info("syncTOrgViaPumOrgBasicInfo BFMASTERORGANIZATION 父级未变化，跳过路径层级重算: C_ORG_ID={}, parentCode={}",
                    tOrg.getC_ORG_ID(), parentCode);
            return;
        }
        String oldTreeInfoPath = JDBCUtils.getValue(
                conn,
                "SELECT TREEINFO_PATH FROM BFMASTERORGANIZATION WHERE CODE = ?",
                tOrg.getC_ORG_ID()
        );
        String newTreeInfoPath = buildNextMasterTreeInfoPath(conn, parentCode, tOrg.getC_ORG_ID());
        if (StringUtils.isEmpty(newTreeInfoPath)) {
            log.warn("syncTOrgViaPumOrgBasicInfo 生成 BFMASTERORGANIZATION TREEINFO_PATH 失败，跳过路径更新: C_ORG_ID={}, parentCode={}",
                    tOrg.getC_ORG_ID(), parentCode);
            return;
        }
        int treeInfoLayer = newTreeInfoPath.length() / 4;
        JDBCUtils.update(
                conn,
                "UPDATE BFMASTERORGANIZATION " +
                        "SET PNTHRINFO_PARENTELEMENT = ?, " +
                        " TREEINFO_PATH = ?, TREEINFO_LAYER = ? " +
                        "WHERE CODE = ?",
                parentCode, newTreeInfoPath,
                treeInfoLayer,
                tOrg.getC_ORG_ID()
        );
        if (!StringUtils.isEmpty(oldTreeInfoPath) && !oldTreeInfoPath.equals(newTreeInfoPath)) {
            int descendantUpdated = JDBCUtils.update(
                    conn,
                    "UPDATE BFMASTERORGANIZATION " +
                            "SET TREEINFO_PATH = ? || SUBSTR(TREEINFO_PATH, LENGTH(?) + 1), " +
                            " TREEINFO_LAYER = LENGTH(? || SUBSTR(TREEINFO_PATH, LENGTH(?) + 1)) / 4 " +
                            "WHERE TREEINFO_PATH LIKE ? || '%' " +
                            "AND CODE <> ?",
                    newTreeInfoPath, oldTreeInfoPath,
                    newTreeInfoPath, oldTreeInfoPath,
                    oldTreeInfoPath, tOrg.getC_ORG_ID()
            );
            log.info("syncTOrgViaPumOrgBasicInfo BFMASTERORGANIZATION 级联更新后代组织路径 C_ORG_ID={}, oldPath={}, newPath={}, updated={}",
                    tOrg.getC_ORG_ID(), oldTreeInfoPath, newTreeInfoPath, descendantUpdated);
        }
    }

    /**
     * 生成 BFMASTERORGANIZATION 下一级组织的 TREEINFO_PATH：父级路径 + 4 位递增序号（0001,0002...）。
     */
    private String buildNextMasterTreeInfoPath(Connection conn, String parentCode, String orgCode) {
        String parentSql = "SELECT TREEINFO_PATH FROM BFMASTERORGANIZATION WHERE CODE = ? OR ID = ?";
        TreePathRecord parentRecord = JDBCUtils.getInstance(conn, TreePathRecord.class, parentSql, parentCode, parentCode);
        if (parentRecord == null || StringUtils.isEmpty(parentRecord.getTREEINFO_PATH())) {
            log.warn("buildNextMasterTreeInfoPath 未找到 BFMASTERORGANIZATION 父级 TREEINFO_PATH: parentCode={}, orgCode={}", parentCode, orgCode);
            return "";
        }

        String parentPath = parentRecord.getTREEINFO_PATH().trim();
        String maxChildSql = "SELECT MAX(TREEINFO_PATH) AS TREEINFO_PATH " +
                "FROM BFMASTERORGANIZATION WHERE TREEINFO_PATH LIKE ?";
        TreePathRecord maxChildRecord = JDBCUtils.getInstance(conn, TreePathRecord.class, maxChildSql, parentPath + "____");
        String maxChildPath = maxChildRecord == null ? null : maxChildRecord.getTREEINFO_PATH();
        if (StringUtils.isEmpty(maxChildPath)) {
            return parentPath + "0001";
        }

        String suffix = maxChildPath.substring(parentPath.length());
        int serial;
        try {
            serial = Integer.parseInt(suffix) + 1;
        } catch (Exception e) {
            log.warn("buildNextMasterTreeInfoPath 子级路径后缀异常，回退为0001: parentPath={}, maxChildPath={}", parentPath, maxChildPath);
            serial = 1;
        }
        return parentPath + String.format("%04d", serial);
    }

    /**
     * 从临时表 T_EMP 读取待同步人员数据，逐条封装为 MDM 格式（EmpBasicInfoDisDataStrDTO），
     * 再通过 pum 的 syncEmpBasicInfo 接口推送至主数据平台。
     *
     * <p>处理流程：
     * <ol>
     *   <li>从 T_EMP 查询符合条件的人员记录（劳动合同制在岗员工 + 东锅范围）</li>
     *   <li>逐条调用 buildEmpBasicInfoDisDataFromTEmp 将 T_EMP 行转为 MDM DTO</li>
     *   <li>转换失败（必填字段为空等）的条目记为 skip，不中断整体流程</li>
     *   <li>逐条调用 syncDataService.syncEmpBasicInfo 推送，pum 返回 "S" 视为成功</li>
     *   <li>汇总成功/失败/跳过数量及失败明细，统一返回给调用方</li>
     * </ol>
     *
     * <p>注意：本方法不更新 T_EMP 的同步标记，如需避免重复推送请在表中增加同步状态字段并在此处更新。
     */
    @Override
    public AjaxResult syncTEmpViaPumEmpBasicInfo() {
        log.info("===== syncTEmpViaPumEmpBasicInfo 开始 =====");
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            // 1. 查询 T_EMP 待同步人员列表
            String tEmpSql = UserInfoSql.getTEmpForPumSql().toString();
            log.info("syncTEmpViaPumEmpBasicInfo 执行查询 SQL: {}", tEmpSql);
            List<TEmp> empList = JDBCUtils.getForList(conn, TEmp.class, tEmpSql);

            if (empList == null || empList.isEmpty()) {
                conn.commit();
                log.info("syncTEmpViaPumEmpBasicInfo 查询结果为空，暂无待同步 T_EMP 数据，正常结束");
                return AjaxResult.success("暂无待同步 T_EMP 数据");
            }
            log.info("syncTEmpViaPumEmpBasicInfo 共查询到 {} 条待同步人员记录", empList.size());

            // 2. 获取 pum 同步服务 Bean
            SyncDataService syncDataService = SpringBeanUtils.getBean(SyncDataService.class);
            log.info("syncTEmpViaPumEmpBasicInfo 获取 SyncDataService Bean 成功");

            int okCount = 0;
            int failCount = 0;
            int skipCount = 0;
            Map<String, String> failDetail = new HashMap<>();

            // 3. 逐条处理：转换 DTO -> 调用 pum 接口 -> 统计结果
            for (TEmp tEmp : empList) {
                String empId = tEmp.getC_EMP_ID();
                log.info("syncTEmpViaPumEmpBasicInfo 开始处理 C_EMP_ID={}, C_EMP_NAME={}, C_ORG_ID={}",
                        empId, tEmp.getC_EMP_NAME(), tEmp.getC_ORG_ID());

                // 3-1. 将 T_EMP 行转为 MDM DTO，转换失败（必填为空）则跳过
                EmpBasicInfoDisDataStrDTO dto = buildEmpBasicInfoDisDataFromTEmp(tEmp);
                if (dto == null) {
                    skipCount++;
                    log.warn("syncTEmpViaPumEmpBasicInfo 跳过 C_EMP_ID={}，DTO 转换返回 null（必填字段缺失），累计跳过 {} 条", empId, skipCount);
                    continue;
                }

                // 3-2. 封装为 pum 接口所需的外层包装对象（单条推送）
                DisDataStrsDTO<EmpBasicInfoDisDataStrDTO> one = new DisDataStrsDTO<>();
                one.setParameters(Collections.singletonList(dto));
                log.info("syncTEmpViaPumEmpBasicInfo 推送 C_EMP_ID={} 请求体 JSON: {}", empId, JSON.toJSONString(one));

                // 3-3. 调用 pum syncEmpBasicInfo 接口
                ResultDTO result = syncDataService.syncEmpBasicInfo(one);
                log.info("syncTEmpViaPumEmpBasicInfo pum 响应 C_EMP_ID={}, result={}", empId, JSON.toJSONString(result));

                // 3-4. 判断 pum 返回结果：result="S" 为成功，否则记录失败明细
                if (result != null && "S".equals(result.getResult())) {
                    okCount++;
                    log.info("syncTEmpViaPumEmpBasicInfo 同步成功 C_EMP_ID={}，累计成功 {} 条", empId, okCount);
                } else {
                    failCount++;
                    String msg = result == null ? "pum 返回 null" : String.valueOf(result.getParameters());
                    failDetail.put(empId, msg);
                    log.warn("syncTEmpViaPumEmpBasicInfo 同步失败 C_EMP_ID={}，失败原因: {}，累计失败 {} 条", empId, msg, failCount);
                }
            }

            conn.commit();
            log.info("syncTEmpViaPumEmpBasicInfo 数据库事务提交成功");

            // 4. 汇总结果
            Map<String, Object> summary = new HashMap<>();
            summary.put("total", empList.size());
            summary.put("okCount", okCount);
            summary.put("failCount", failCount);
            summary.put("skipCount", skipCount);
            summary.put("failDetail", failDetail.isEmpty() ? null : failDetail);
            log.info("syncTEmpViaPumEmpBasicInfo 汇总: total={}, okCount={}, failCount={}, skipCount={}",
                    empList.size(), okCount, failCount, skipCount);

            // 4-1. 全部被跳过（无一条有效数据推送）
            if (okCount == 0 && failCount == 0 && skipCount > 0) {
                log.warn("syncTEmpViaPumEmpBasicInfo 所有记录均被跳过，请检查 T_EMP 中必填字段是否完整");
                return AjaxResult.warn("无有效可同步的人员数据（请检查必填字段）", summary);
            }
            // 4-2. 存在失败条目（部分成功、部分失败）
            if (failCount > 0) {
                log.warn("syncTEmpViaPumEmpBasicInfo 存在失败记录，失败明细: {}", failDetail);
                return AjaxResult.warn("逐条同步结束：成功 " + okCount + "，失败 " + failCount + "，跳过 " + skipCount, summary);
            }
            // 4-3. 全部成功
            log.info("===== syncTEmpViaPumEmpBasicInfo 全部成功结束, okCount={} =====", okCount);
            return AjaxResult.success("pum 人员逐条同步成功，共 " + okCount + " 条", summary);

        } catch (BaseRuntimeException e) {
            log.error("syncTEmpViaPumEmpBasicInfo 业务异常，已回滚: {}", e.getAlterErrMessage(), e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            log.error("syncTEmpViaPumEmpBasicInfo 系统异常，已回滚", e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统异常：" + e.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
            log.info("===== syncTEmpViaPumEmpBasicInfo 结束，数据库连接已释放 =====");
        }
    }

    /**
     * 将 T_EMP 一行记录转换为 MDM 人员基本信息 DTO（EmpBasicInfoDisDataStrDTO）。
     *
     * <p>必填字段校验（缺失直接返回 null，调用方计入 skip）：
     * <ul>
     *   <li>C_EMP_ID  — 人员代码（同时作为 EMP_ID 前缀补 U）</li>
     *   <li>C_EMP_NAME — 姓名</li>
     *   <li>C_ORG_ID   — 所属组织（提取 G 编码段作为 ORG_ID）</li>
     *   <li>C_EMP_CARDENO — 证件号码</li>
     *   <li>C_EMP_MOBILENUMBER — 移动电话</li>
     * </ul>
     *
     * <p>字段映射关键说明：
     * <ul>
     *   <li>EMP_ID = "U" + C_EMP_ID（MDM 规范要求加 U 前缀）</li>
     *   <li>ORG_ID 取 C_ORG_ID 下划线前半段（如 G50268311_工业所 → G50268311）</li>
     *   <li>ICTYP 由证件类型中文名映射为 MDM 数字代码（默认 111=身份证）</li>
     *   <li>GESCH 由中文性别映射为 MDM 代码（男=1, 女=2, 其他=0）</li>
     *   <li>ZRACKY 由中文民族映射为 MDM 代码（汉族=HA，其余暂默认 HA）</li>
     *   <li>NATIO 固定为 "CN"（国籍代码）</li>
     *   <li>EMP_EXT_RANKLEVEVL 由 C_POSTSERIESNAME 映射，不合法则回退 L98</li>
     *   <li>日期字段（生日/参工/入企）统一转为毫秒级时间戳字符串，为 null 时传空串</li>
     * </ul>
     *
     * @param tEmp T_EMP 表的一行映射对象
     * @return 封装好的 EmpBasicInfoDisDataStrDTO，必填字段缺失时返回 null
     */
    private EmpBasicInfoDisDataStrDTO buildEmpBasicInfoDisDataFromTEmp(TEmp tEmp) {
        // 必填：人员代码、姓名、组织均不能为空
        if (tEmp == null || StringUtils.isEmpty(tEmp.getC_EMP_ID())
                || StringUtils.isEmpty(tEmp.getC_EMP_NAME())
                || StringUtils.isEmpty(tEmp.getC_ORG_ID())) {
            log.warn("buildEmpBasicInfoDisDataFromTEmp 跳过：人员代码/姓名/组织为空, C_EMP_ID={}",
                    tEmp == null ? "null" : tEmp.getC_EMP_ID());
            return null;
        }
        // 必填：证件号码、移动电话
        if (StringUtils.isEmpty(tEmp.getC_EMP_CARDENO()) || StringUtils.isEmpty(tEmp.getC_EMP_MOBILENUMBER())) {
            log.warn("buildEmpBasicInfoDisDataFromTEmp 跳过：证件号码或手机号为空, C_EMP_ID={}", tEmp.getC_EMP_ID());
            return null;
        }

        EmpBasicInfoDisDataStrDTO dto = new EmpBasicInfoDisDataStrDTO();

        // ---- 默认系统字段（MDM 分发记录元数据）----
        dto.setDefaultFieldId(UUID.randomUUID().toString());      // 分发记录唯一 ID
        dto.setDefaultFieldMainid("0");                           // 主表主键，新增场景传 "0"
        dto.setDefaultFieldStatus("1");                           // 1=活动
        dto.setDefaultFieldVersion(2);                            // 数据版本
        dto.setDefaultFieldCreatorAccount(StringUtils.isEmpty(tEmp.getCREATEUSER()) ? "接口同步" : tEmp.getCREATEUSER());
        dto.setDefaultFieldCreatorOrgCode("1010");
        dto.setDefaultFieldCreatorOrgName("石化盈科信息技术有限责任公司");
        dto.setDefaultFieldCreatorName("管理员");
        // 创建时间：优先取 T_EMP.CREATETIME，为 null 时用当前时间
        dto.setDefaultFieldCreatorTime(tEmp.getCREATETIME() == null
                ? System.currentTimeMillis() : tEmp.getCREATETIME().getTime());
        dto.setDefaultFieldOriginId(tEmp.getC_EMP_ID());         // 对应源系统主表 ID
        dto.setDefaultFieldOperType("0");                         // 0=手动分发
        // 写入分发时间：优先取 T_EMP.MODIFYDATE，为 null 时用当前时间
        dto.setDefaultFieldInsTime(tEmp.getMODIFYDATE() == null
                ? System.currentTimeMillis() : tEmp.getMODIFYDATE().getTime());

        // ---- 人员基本信息字段 ----
        // EMP_ID：MDM 规范要求在人员代码前加 "U" 前缀（如 00201938 → U00201938）
        dto.setEmpId(resolveEmpId(tEmp.getC_EMP_ID()));
        dto.setEmpName(tEmp.getC_EMP_NAME());
        // ORG_ID：取 C_ORG_ID 下划线前半段组织编码（如 G50268311_工业所 → G50268311）
        dto.setOrgId(extractOrgCode(tEmp.getC_ORG_ID()));
        // ICTYP：证件类型中文 → MDM 数字代码（身份证=111，因私护照=414，...）
        dto.setIcTyp(resolveIcTyp(tEmp.getC_EMP_CARDTYPE()));
        dto.setEmpCardEno(tEmp.getC_EMP_CARDENO());
        dto.setEmpMobileNumber(tEmp.getC_EMP_MOBILENUMBER());
        dto.setEmpOfficeNumber(tEmp.getC_EMP_OFFICENUMBER());
        dto.setEmpEmail(tEmp.getC_EMAIL());
        dto.setEmpSort("");                                        // 排序号，暂无来源，传空串
        dto.setEmpPost("");                                        // 专技职务任职资格，暂无精确来源，传空串
        dto.setEmpJobId(tEmp.getC_EMP_JOBID());
        dto.setEmpJobFullName(tEmp.getC_EMP_JOBFULLNAME());
        // 日期字段统一转毫秒时间戳字符串；date 为 null 时传空串，避免 pum 校验报错
        dto.setEmpBirthday(toTimestampString(tEmp.getC_EMP_BIRTHDAY()));
        dto.setEmpWorkDate(toTimestampString(tEmp.getC_EMP_WORKDATE()));
        dto.setEmpCompanyDate(toTimestampString(tEmp.getC_EMP_COMPANYDATE()));
        dto.setEmpDegree(tEmp.getC_EMP_DEGREE());
        dto.setEmpEducation(tEmp.getC_EMP_EDUCATION());
        // GESCH：性别中文 → MDM 代码（男=1, 女=2, 其他=0）
        dto.setGesch(resolveGesch(tEmp.getC_EMP_SEX()));
        // ZRACKY：民族中文 → MDM 代码（汉族=HA，其余暂默认 HA）
        dto.setZracky(resolveZracky(tEmp.getC_EMP_NATION()));
        // NATIO：国籍，固定传 MDM 代码 "CN"
        dto.setNatio("CN");
        dto.setWerks(tEmp.getC_WERKS());
        dto.setWerksTxt(tEmp.getC_WERKSTXT());
        // 员工组代码/名称：来自 T_EMP，为空时使用默认值
        dto.setPersg(StringUtils.isEmpty(tEmp.getC_PERSG()) ? "1" : tEmp.getC_PERSG());
        dto.setEmpGroup(StringUtils.isEmpty(tEmp.getC_EMP_GROUP()) ? "劳动合同制在岗员工" : tEmp.getC_EMP_GROUP());
        // 员工子组代码/名称：来自 T_EMP，为空时使用默认值
        dto.setPersk(StringUtils.isEmpty(tEmp.getC_PERSK()) ? "1D" : tEmp.getC_PERSK());
        dto.setEmpSubGroup(StringUtils.isEmpty(tEmp.getC_EMP_SUBGROUP()) ? "员工" : tEmp.getC_EMP_SUBGROUP());
        // 员工职级：C_POSTSERIESNAME 若不是 L 开头的合法代码，则回退为 L98（其他/未定级）
        dto.setEmpExtRankLevel(resolveEmpExtRankLevel(tEmp.getC_POSTSERIESNAME()));

        log.debug("buildEmpBasicInfoDisDataFromTEmp 转换完成 C_EMP_ID={}, EMP_ID={}, ORG_ID={}, ICTYP={}, GESCH={}, ZRACKY={}, EMP_EXT_RANKLEVEVL={}",
                tEmp.getC_EMP_ID(), dto.getEmpId(), dto.getOrgId(),
                dto.getIcTyp(), dto.getGesch(), dto.getZracky(), dto.getEmpExtRankLevel());
        return dto;
    }

    /**
     * 人员代码补 "U" 前缀。
     * MDM 规范：人员代码在下发时统一加 U 前缀（如 00201938 → U00201938）。
     * 若已以 U 开头则不重复添加。
     */
    private String resolveEmpId(String empId) {
        if (StringUtils.isEmpty(empId)) {
            return empId;
        }
        return empId.startsWith("U") ? empId : "U" + empId;
    }

    /**
     * 将 Date 对象转换为毫秒级时间戳字符串。
     * pum 接口的日期字段接收毫秒时间戳，为 null 时传空串。
     */
    private String toTimestampString(java.util.Date date) {
        if (date == null) {
            return "";
        }
        return String.valueOf(date.getTime());
    }

    /**
     * 证件类型中文名 → MDM 数字代码映射。
     * 映射关系参考 MDM ICTYP 字典：
     * <ul>
     *   <li>身份证       → 111</li>
     *   <li>因私护照     → 414</li>
     *   <li>因公护照     → 412</li>
     *   <li>港澳通行证   → 513</li>
     *   <li>台湾通行证   → 517</li>
     *   <li>其他/空     → 111（身份证兜底）</li>
     * </ul>
     */
    private String resolveIcTyp(String cardType) {
        if (StringUtils.isEmpty(cardType) || "身份证".equals(cardType)) {
            return "111";
        }
        if ("因私护照".equals(cardType)) {
            return "414";
        }
        if ("因公护照".equals(cardType)) {
            return "412";
        }
        if ("港澳通行证".equals(cardType)) {
            return "513";
        }
        if ("台湾通行证".equals(cardType)) {
            return "517";
        }
        log.warn("resolveIcTyp 未识别的证件类型: {}，默认使用身份证代码 111", cardType);
        return "111";
    }

    /**
     * 性别中文 → MDM GESCH 代码映射。
     * <ul>
     *   <li>男 → 1</li>
     *   <li>女 → 2</li>
     *   <li>其他/空 → 0（Unknown）</li>
     * </ul>
     */
    private String resolveGesch(String sex) {
        if ("男".equals(sex)) {
            return "1";
        }
        if ("女".equals(sex)) {
            return "2";
        }
        log.warn("resolveGesch 未识别的性别值: {}，默认使用 0 (Unknown)", sex);
        return "0";
    }

    /**
     * 民族中文名 → MDM ZRACKY 代码映射。
     * 当前仅映射汉族，其余民族暂统一返回 "HA"，后续可按需扩展完整字典。
     */
    private String resolveZracky(String nation) {
        if ("汉族".equals(nation)) {
            return "HA";
        }
        if (!StringUtils.isEmpty(nation)) {
            log.warn("resolveZracky 未映射的民族: {}，暂默认使用 HA（汉族）", nation);
        }
        return "HA";
    }

    /**
     * 员工职级代码规范化。
     * pum 校验要求 EMP_EXT_RANKLEVEVL 值域为 L1~L10/L97/L98，
     * C_POSTSERIESNAME 若不是合法 L 开头代码（可能为汉字描述），则统一回退为 L98（其他/未定级）。
     */
    private String resolveEmpExtRankLevel(String rankLevel) {
        if (StringUtils.isEmpty(rankLevel)) {
            return "L98";
        }
        if (rankLevel.startsWith("L")) {
            return rankLevel;
        }
        log.warn("resolveEmpExtRankLevel 职级值 [{}] 不是合法 L 代码，回退为 L98", rankLevel);
        return "L98";
    }

    /**
     * 组织类型中文明文 → MDM 数字代码映射。
     * 数据库 C_ORG_CATECODE 存储的是中文名称，需转换为 MDM 要求的两位数字代码。
     * <ul>
     *   <li>企业法人       → 01</li>
     *   <li>部门/直属单位  → 02</li>
     *   <li>事业部         → 03</li>
     *   <li>分公司         → 04</li>
     *   <li>分厂/车间      → 05</li>
     *   <li>工段           → 06</li>
     *   <li>处室           → 07</li>
     *   <li>班组           → 08</li>
     *   <li>其他/空/未识别 → 99</li>
     * </ul>
     */
    private String resolveOrgCate(String orgCateText) {
        if (StringUtils.isEmpty(orgCateText)) {
            return "02";
        }
        switch (orgCateText.trim()) {
            case "企业法人":      return "01";
            case "部门":
            case "直属单位":
            case "部门/直属单位": return "02";
            case "事业部":        return "03";
            case "分公司":        return "04";
            case "分厂":
            case "车间":
            case "分厂/车间":     return "05";
            case "工段":          return "06";
            case "处室":          return "07";
            case "班组":          return "08";
            default:
                log.warn("resolveOrgCate 未识别的组织类型: [{}]，默认使用 02（部门/直属单位）", orgCateText);
                return "02";
        }
    }

    /**
     * 将 T_ORG 一行转为 MDM 组织分发 DTO（字段需满足 ValidateUtils#validateOrgDisData）。
     */
    private OrgDisDataStrDTO buildOrgDisDataFromTOrg(TOrg tOrg) {
        if (tOrg == null || StringUtils.isEmpty(tOrg.getC_ORG_ID())) {
            return null;
        }
        String parentRaw = tOrg.getC_ORG_PARENTID();
        if (StringUtils.isEmpty(parentRaw)) {
            log.warn("buildOrgDisDataFromTOrg 跳过:上级为空, C_ORG_ID={}", tOrg.getC_ORG_ID());
            return null;
        }
        // C_ORG_PARENTID 格式如 "G50182928_某组织名"，取下划线前半段作为父级编码
        String parentCode = parentRaw.contains("_") ? parentRaw.split("_")[0].trim() : parentRaw.trim();
        if (StringUtils.isEmpty(parentCode)) {
            return null;
        }
        String fullName = tOrg.getC_ORG_FULLCNAME();
        String simpleName = tOrg.getC_ORG_SIMPLECNAME();
        if (StringUtils.isEmpty(fullName)) {
            fullName = simpleName;
        }
        if (StringUtils.isEmpty(simpleName)) {
            simpleName = fullName;
        }
        if (StringUtils.isEmpty(fullName)) {
            log.warn("buildOrgDisDataFromTOrg 跳过: 名称为空, C_ORG_ID={}", tOrg.getC_ORG_ID());
            return null;
        }


        // 组织类型：数据库存中文明文，需映射为 MDM 数字代码
        // 01 企业法人；02 部门/直属单位；03 事业部；04 分公司；05 分厂/车间；06 工段；07 处室；08 班组；99 其他组织
        String orgCate = resolveOrgCate(tOrg.getC_ORG_CATECODE());

        OrgDisDataStrDTO dto = new OrgDisDataStrDTO();

        dto.setDefaultFieldId(UUID.randomUUID().toString());
        dto.setDefaultFieldMainid("");
        dto.setDefaultFieldVersion(1);

        dto.setDefaultFieldCreatorAccount(StringUtils.isEmpty(tOrg.getCREATEUSER()) ? "接口同步" : tOrg.getCREATEUSER());
        dto.setDefaultFieldCreatorOrgCode("");
        dto.setDefaultFieldCreatorOrgName("");
        dto.setDefaultFieldCreatorName("");

        // 创建时间：优先取数据库 CREATETIME，为 null 时用当前时间
        dto.setDefaultFieldCreatorTime(tOrg.getCREATETIME() != null
                ? tOrg.getCREATETIME().getTime() : System.currentTimeMillis());

        String originId = tOrg.getC_ORG_ID();
        if (originId != null && originId.startsWith("G")) {
            dto.setDefaultFieldOriginId(originId.substring(1));
        } else {
            dto.setDefaultFieldOriginId(originId);
        }
        dto.setDefaultFieldOperType("1");
        // 写入分发时间：优先取数据库 MODIFYDATE，为 null 时用当前时间
        dto.setDefaultFieldInsTime(tOrg.getMODIFYDATE() != null
                ? tOrg.getMODIFYDATE().getTime() : System.currentTimeMillis());

        dto.setOrgId(tOrg.getC_ORG_ID());
        dto.setOrgFullCname(fullName.trim());
        dto.setOrgSimpleCname(simpleName.trim());
        dto.setOrgFullEname("");
        dto.setOrgSimpleEname("");
        dto.setOrgParentId(parentCode);
        dto.setOrgCate(orgCate);
        dto.setOrgErpCode("");
        String seq = tOrg.getC_ORG_SEQUENCE() != null ? String.valueOf(tOrg.getC_ORG_SEQUENCE()) : "1";
        dto.setOrgXzseQuence(seq);
        String pathBase = fullName.trim();
        dto.setOrgXzfullPath(pathBase);
        dto.setOrgUnitpath(pathBase);
        dto.setOrgDeptpath(simpleName.trim());
        return dto;
    }


    /**
     * 按指定信息创建浪潮组织，便于单独调用测试。
     *
     * @param orgId              组织编码（来自临时表 C_ORG_ID）
     * @param orgName            组织名称（临时表全称或简称）
     * @param parentIdInLangChao 父级在浪潮库中的组织 ID
     * @param sysOrgManager      组织管理器
     */
    private void createSysOrg(String orgId, String orgName, String parentIdInLangChao, SysOrgManager sysOrgManager, Integer layer) {
        log.debug("createSysOrg 创建组织, orgId={}, orgName={}, parentId={}, layer={}", orgId, orgName, parentIdInLangChao, layer);
        GSPSysOrg sysOrg = new GSPSysOrg();
        sysOrg.setId(UUID.randomUUID().toString());
        sysOrg.setCode("DG_"+orgId);
        sysOrg.setName(orgName+"（接口同步）");
        sysOrg.setNote("接口同步");
        sysOrg.setNodeType(SysOrgType.org);
        //sysOrg.setPath("2"); //分级码
        //sysOrg.setLayer(layer);  //级数
        sysOrg.setParentId(parentIdInLangChao);
        sysOrgManager.addSysOrg(sysOrg);
        log.debug("createSysOrg 完成, 新组织id={}", sysOrg.getId());
    }


    /**
     * 处理员工列表，同步到CAF系统
     */
    private void processEmpList(List<TEmp> empList, Connection conn) throws Exception {
        if (empList == null || empList.isEmpty()) {
            log.info("processEmpList 无员工数据，结束");
            return;
        }
        log.info("processEmpList 开始, 员工数量={}", empList.size());
        try {
            UserManager userManager = (UserManager) SpringBeanUtils.getBean(UserManager.class);
            int createdCount = 0;
            int existsCount = 0;
            int skippedCount = 0;
            int failedCount = 0;

            for (TEmp emp : empList) {
                try {
                    int action = syncOneEmp(emp, conn, userManager);
                    if (action == 1) {
                        createdCount++;
                    } else if (action == 0) {
                        existsCount++;
                    } else {
                        skippedCount++;
                    }
                } catch (Exception e) {
                    failedCount++;
                    log.error("processEmpList 处理员工失败, C_EMP_ID={}", emp.getC_EMP_ID(), e);
                }
            }
            log.info("processEmpList 完成, total={}, created={}, exists={}, skipped={}, failed={}",
                    empList.size(), createdCount, existsCount, skippedCount, failedCount);
        } catch (Exception e) {
            log.error("processEmpList 获取用户管理Bean失败", e);
            throw e;
        }
    }

    /**
     * 同步单个员工。
     *
     * @return 1=新增用户，0=已存在用户，-1=跳过
     */
    private int syncOneEmp(TEmp emp, Connection conn, UserManager userManager) {
        if (emp == null || StringUtils.isEmpty(emp.getC_EMP_ID())) {
            log.warn("syncOneEmp 员工主键为空，跳过");
            return -1;
        }
        String orgCode = extractOrgCode(emp.getC_ORG_ID());
        if (StringUtils.isEmpty(orgCode)) {
            log.warn("syncOneEmp 员工组织编码为空, C_EMP_ID={}, C_ORG_ID={}", emp.getC_EMP_ID(), emp.getC_ORG_ID());
            return -1;
        }
        GSPSysOrg sysOrg = findSysOrgByEmpOrgCode(conn, orgCode);
        if (sysOrg == null) {
            log.warn("syncOneEmp 未匹配到组织, C_EMP_ID={}, orgCode={}", emp.getC_EMP_ID(), orgCode);
            return -1;
        }

        String userCode = "U" + emp.getC_EMP_ID();
        String userId = userManager.getUserIdByCode(userCode);
        if (!StringUtils.isEmpty(userId)) {
            log.debug("syncOneEmp 用户已存在，跳过创建, C_EMP_ID={}, userCode={}, userId={}",
                    emp.getC_EMP_ID(), userCode, userId);
            return 0;
        }

        String newUserId = UUID.randomUUID().toString();
        User user = buildUser(emp, sysOrg, userCode, newUserId);
        userManager.addUserWithPwd(user, "Dg123456@.");
        log.info("syncOneEmp 新增用户成功, C_EMP_ID={}, userCode={}, userId={}, orgCode={}, orgId={}",
                emp.getC_EMP_ID(), userCode, newUserId, sysOrg.getCode(), sysOrg.getId());
        return 1;
    }

    /**
     * 提取组织编码（格式如 G50272569_氢能子公司，返回 G50272569）。
     */
    private String extractOrgCode(String rawOrgId) {
        if (StringUtils.isEmpty(rawOrgId)) {
            return "";
        }
        String orgCode = rawOrgId.contains("_") ? rawOrgId.split("_")[0] : rawOrgId;
        return orgCode == null ? "" : orgCode.trim();
    }

    /**
     * 生成下一级组织的 TREEINFO_PATH：父级路径 + 4 位递增序号（0001,0002...）。
     */
    private String buildNextTreeInfoPath(Connection conn, String parentCode, String orgCode) {
        String parentSql = "SELECT TREEINFO_PATH FROM BFADMINORGANIZATION WHERE CODE = ? OR ID = ?";
        TreePathRecord parentRecord = JDBCUtils.getInstance(conn, TreePathRecord.class, parentSql, parentCode, parentCode);
        if (parentRecord == null || StringUtils.isEmpty(parentRecord.getTREEINFO_PATH())) {
            log.warn("buildNextTreeInfoPath 未找到父级TREEINFO_PATH: parentCode={}, orgCode={}", parentCode, orgCode);
            return "";
        }

        String parentPath = parentRecord.getTREEINFO_PATH().trim();
        String maxChildSql = "SELECT MAX(TREEINFO_PATH) AS TREEINFO_PATH " +
                "FROM BFADMINORGANIZATION WHERE TREEINFO_PATH LIKE ?";
        // 每级层级码固定 4 位，直接子级长度 = 父级长度 + 4
        TreePathRecord maxChildRecord = JDBCUtils.getInstance(conn, TreePathRecord.class, maxChildSql, parentPath + "____");
        String maxChildPath = maxChildRecord == null ? null : maxChildRecord.getTREEINFO_PATH();
        if (StringUtils.isEmpty(maxChildPath)) {
            return parentPath + "0001";
        }

        String suffix = maxChildPath.substring(parentPath.length());
        int serial;
        try {
            serial = Integer.parseInt(suffix) + 1;
        } catch (Exception e) {
            log.warn("buildNextTreeInfoPath 子级路径后缀异常，回退为0001: parentPath={}, maxChildPath={}", parentPath, maxChildPath);
            serial = 1;
        }
        return parentPath + String.format("%04d", serial);
    }

    /**
     * 判断行政组织是否已存在，用于区分新增/编辑场景。
     */
    private boolean existsAdminOrgByCode(Connection conn, String orgCode) {
        if (StringUtils.isEmpty(orgCode)) {
            return false;
        }
        String existedCode = JDBCUtils.getValue(
                conn,
                "SELECT CODE FROM BFADMINORGANIZATION WHERE CODE = ?",
                orgCode
        );
        return !StringUtils.isEmpty(existedCode);
    }

    /**
     * 直接查询 BFMASTERORGANIZATION 匹配员工组织。
     */
    private GSPSysOrg findSysOrgByEmpOrgCode(Connection conn, String orgCode) {

        String sql = "SELECT ID, CODE, NAME_CHS FROM BFMASTERORGANIZATION " +
                "WHERE CODE = ? OR ID = ?";
        MasterOrgRecord orgRecord = JDBCUtils.getInstance(conn, MasterOrgRecord.class, sql,orgCode, orgCode);
        if (orgRecord == null || StringUtils.isEmpty(orgRecord.getID())) {
            return null;
        }
        GSPSysOrg sysOrg = new GSPSysOrg();
        sysOrg.setId(orgRecord.getID());
        sysOrg.setCode(orgRecord.getCODE());
        sysOrg.setName(orgRecord.getNAME_CHS());
        return sysOrg;
    }

    public static class MasterOrgRecord {
        private String ID;
        private String CODE;
        private String NAME_CHS;

        public String getID() {
            return ID;
        }

        public void setID(String ID) {
            this.ID = ID;
        }

        public String getCODE() {
            return CODE;
        }

        public void setCODE(String CODE) {
            this.CODE = CODE;
        }

        public String getNAME_CHS() {
            return NAME_CHS;
        }

        public void setNAME_CHS(String NAME_CHS) {
            this.NAME_CHS = NAME_CHS;
        }
    }

    public static class TreePathRecord {
        private String TREEINFO_PATH;

        public String getTREEINFO_PATH() {
            return TREEINFO_PATH;
        }

        public void setTREEINFO_PATH(String TREEINFO_PATH) {
            this.TREEINFO_PATH = TREEINFO_PATH;
        }
    }

    /**
     * 构建CAF用户对象
     */
    private User buildUser(TEmp emp, GSPSysOrg sysOrg, String userCode, String userId) {
        User user = new User();
        user.setId(userId);
        user.setTenantId(921184);
        user.setCode(userCode);
        user.setName(emp.getC_EMP_NAME());
        user.setSysOrgId(sysOrg.getId());
        user.setSysOrgCode(sysOrg.getCode());
        user.setSysOrgName(sysOrg.getName());
        user.setSecLevel("PUBLIC");
        user.setUserType(UserType.inner);
        user.setNote("接口自动同步");
        user.setSex(emp.getC_EMP_SEX().equals("男") ? "1" : "2");
        UserExtend userExtend = new UserExtend();
        userExtend.setUserId(userId);
        userExtend.setEmail(emp.getC_EMAIL());
        userExtend.setPhone(emp.getC_EMP_OFFICENUMBER());
        userExtend.setMobilePhone(emp.getC_EMP_MOBILENUMBER());
        userExtend.setIdCard(emp.getC_EMP_CARDENO());
        user.setUserExtend(userExtend);
        List<GroupEntity> assGroup = this.buildAssGroup();
        user.setAssGroup(assGroup);
        return user;
    }


    //用户分组
    private List<GroupEntity> buildAssGroup() {
        GroupEntity groupEntity = new GroupEntity();
        //groupEntity.setId("960c96fa-6485-de83-cf96-aa5817276c29");
        groupEntity.setId("ce955e25-f85e-4821-d49b-a00682259480");
        groupEntity.setCode("DD000001");
        groupEntity.setName("中国东方电气集团有限公司");
        groupEntity.setPath("0018");
        List<GroupEntity> assGroup = new ArrayList();
        assGroup.add(groupEntity);
        return assGroup;
    }











}
