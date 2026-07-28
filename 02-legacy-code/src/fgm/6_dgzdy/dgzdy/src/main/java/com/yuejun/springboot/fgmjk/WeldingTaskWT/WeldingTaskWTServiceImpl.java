package com.yuejun.springboot.fgmjk.WeldingTaskWT;

import com.yuejun.springboot.fgmjk.WeldingTaskWT.vo.WeldingTaskPartOrderInfo;
import com.yuejun.springboot.fgmjk.WeldingTaskWT.vo.WeldingTaskPartOrderQuery;
import com.yuejun.springboot.fgmjk.WeldingTaskWT.vo.WeldingTaskEntrustPushQuery;
import com.yuejun.springboot.fgmjk.WeldingTaskWT.vo.WeldingTaskEntrustPushRow;
import com.yuejun.springboot.fgmjk.WeldingTaskWT.vo.WeldingTaskWeldChildNode;
import com.yuejun.springboot.fgmjk.WeldingTaskWT.vo.WeldingTaskWeldFlatRow;
import com.yuejun.springboot.fgmjk.WeldingTaskWT.vo.WeldingTaskWeldParentNode;
import com.yuejun.springboot.fgmjk.WeldingTaskWT.vo.WeldingTaskWeldTreeQuery;
import com.yuejun.springboot.fgmjk.util.JSONUtils;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.fgmjk.util.BaseRuntimeException;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 焊接探伤任务服务
 */
@Service
public class WeldingTaskWTServiceImpl {
    private static final Logger syslog = LoggerFactory.getLogger(WeldingTaskWTServiceImpl.class);
    private static final String FIXED_WELD_RAY_ENTRUST_URL = "http://10.81.201.80:9292/com.dec.mfg.wqis.api.receiveRayEntrustment";
    private static final String FIXED_WELD_RAY_ENTRUST_AUTH = "Bearer 30a7ba43-2055-66b3-d51b-670fc79b5a78";
    private static final String FIXED_WELD_RAY_ENTRUST_TENANT = "921184";
    private static final String FIXED_WELD_RAY_ENTRUST_UNIT = "自贡管子检查站";

    /**
     * 查询工号、部件号、部件订单ID、项目名称、项目时间（分页）
     *
     * @param query        查询条件（工号、部件号均可为空）
     * @param limitlength  每页条数
     * @param startpage    页码（从 1 开始）
     */
    public AjaxResult queryPartOrderInfo(WeldingTaskPartOrderQuery query, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            if (query == null) {
                query = new WeldingTaskPartOrderQuery();
            }
            if (limitlength == null || limitlength <= 0) {
                limitlength = 20;
            }
            if (startpage == null || startpage <= 0) {
                startpage = 1;
            }
            syslog.info("[WeldingTaskWT.queryPartOrderInfo] 入参: JOBNUMBER={}, PARTDRAWINGNUMBER={}, SEARCHYEAR={}, SEARCHMONTH={}, limitlength={}, startpage={}",
                    query.getJOBNUMBER(), query.getPARTDRAWINGNUMBER(), query.getSEARCHYEAR(), query.getSEARCHMONTH(), limitlength, startpage);
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = WeldingTaskWTSql.queryPartOrderInfo(query);
            String pageSql = StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString();
            syslog.info("[WeldingTaskWT.queryPartOrderInfo] 执行SQL: {}", pageSql);
            List<WeldingTaskPartOrderInfo> list = JDBCUtils.getForList(conn, WeldingTaskPartOrderInfo.class, pageSql);
            StringBuilder countSql = WeldingTaskWTSql.queryPartOrderInfoCount(query);
            syslog.info("[WeldingTaskWT.queryPartOrderInfo] 统计SQL: {}", countSql);
            BigDecimal value = JDBCUtils.getValue(conn, countSql.toString());
            Integer totality = value == null ? 0 : value.intValue();
            conn.commit();
            syslog.info("[WeldingTaskWT.queryPartOrderInfo] 查询完成, 返回条数={}, 总条数={}", list == null ? 0 : list.size(), totality);
            return AjaxResult.success("查询成功！", list, totality);
        } catch (BaseRuntimeException e) {
            syslog.error("[WeldingTaskWT.queryPartOrderInfo] 业务异常: {}", e.getAlterErrMessage(), e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            syslog.error("[WeldingTaskWT.queryPartOrderInfo] 系统异常", e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 按部件ID查询焊缝父子结构（固定焊对接焊缝，按零件图号 + 批次号分组）。
     * <p>使用 buildWeldTree 将平铺结果按 (PDRAWINGNUMBER + MOMBY2) 组装为父子结构。</p>
     */
    public AjaxResult queryWeldTreeByPartId(WeldingTaskWeldTreeQuery query) {
        Connection conn = null;
        try {
            if (query == null || StringUtils.isEmpty(query.getPARTORDERID())) {
                return AjaxResult.error("部件ID不能为空");
            }
            syslog.info("[WeldingTaskWT.queryWeldTreeByPartId] 入参: PARTORDERID={}, PDRAWINGNUMBER={}",
                    query.getPARTORDERID(), query.getPDRAWINGNUMBER());
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = WeldingTaskWTSql.queryWeldTreeByPartId(query.getPARTORDERID(), query.getPDRAWINGNUMBER());
            syslog.info("[WeldingTaskWT.queryWeldTreeByPartId] 执行SQL: {}", sql);
            List<WeldingTaskWeldFlatRow> rows = JDBCUtils.getForList(conn, WeldingTaskWeldFlatRow.class, sql.toString());

            List<WeldingTaskWeldParentNode> result = buildWeldTree(rows);
            conn.commit();
            syslog.info("[WeldingTaskWT.queryWeldTreeByPartId] 查询完成, 平铺条数={}, 父节点条数={}",
                    rows == null ? 0 : rows.size(), result.size());
            return AjaxResult.success(result);
        } catch (BaseRuntimeException e) {
            syslog.error("[WeldingTaskWT.queryWeldTreeByPartId] 业务异常: {}", e.getAlterErrMessage(), e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            syslog.error("[WeldingTaskWT.queryWeldTreeByPartId] 系统异常", e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 按部件ID和指定焊缝类型查询探伤数据明细（分页）。
     * <p>返回平铺列表，不做父子结构组装；SQL 按零件图号和焊缝编号排序，前端可直接展示。</p>
     *
     * @param query        查询条件（部件订单ID、焊缝类型名称必填，零件图号可选）
     * @param limitlength  每页条数（未传或 ≤0 时默认 20）
     * @param startpage    页码（从 1 开始，未传或 ≤0 时默认第 1 页）
     */
    public AjaxResult queryWeldListByWeldTypeName(WeldingTaskWeldTreeQuery query, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            if (query == null || StringUtils.isEmpty(query.getPARTORDERID())) {
                return AjaxResult.error("部件ID不能为空");
            }
            if (StringUtils.isEmpty(query.getWELDTYPENAME())) {
                return AjaxResult.error("焊缝类型名称不能为空");
            }
            if (limitlength == null || limitlength <= 0) {
                limitlength = 20;
            }
            if (startpage == null || startpage <= 0) {
                startpage = 1;
            }
            syslog.info("[WeldingTaskWT.queryWeldListByWeldTypeName] 入参: PARTORDERID={}, PDRAWINGNUMBER={}, WELDTYPENAME={}, limitlength={}, startpage={}",
                    query.getPARTORDERID(), query.getPDRAWINGNUMBER(), query.getWELDTYPENAME(), limitlength, startpage);
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = WeldingTaskWTSql.queryWeldListByWeldTypeName(
                    query.getPARTORDERID(), query.getPDRAWINGNUMBER(), query.getWELDTYPENAME());
            String pageSql = StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString();
            syslog.info("[WeldingTaskWT.queryWeldListByWeldTypeName] 执行SQL: {}", pageSql);
            List<WeldingTaskWeldFlatRow> rows = JDBCUtils.getForList(conn, WeldingTaskWeldFlatRow.class, pageSql);
            StringBuilder countSql = WeldingTaskWTSql.queryWeldListByWeldTypeNameCount(
                    query.getPARTORDERID(), query.getPDRAWINGNUMBER(), query.getWELDTYPENAME());
            syslog.info("[WeldingTaskWT.queryWeldListByWeldTypeName] 统计SQL: {}", countSql);
            BigDecimal value = JDBCUtils.getValue(conn, countSql.toString());
            Integer totality = value == null ? 0 : value.intValue();
            conn.commit();
            syslog.info("[WeldingTaskWT.queryWeldListByWeldTypeName] 查询完成, 返回条数={}, 总条数={}", rows == null ? 0 : rows.size(), totality);
            return AjaxResult.success("查询成功！", rows, totality);
        } catch (BaseRuntimeException e) {
            syslog.error("[WeldingTaskWT.queryWeldListByWeldTypeName] 业务异常: {}", e.getAlterErrMessage(), e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            syslog.error("[WeldingTaskWT.queryWeldListByWeldTypeName] 系统异常", e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 按部件ID查询附件探伤数据明细（分页）。
     * <p>查询逻辑参考 queryWeldListByWeldTypeName，差异是焊缝类型来自 103 车间探伤配置。</p>
     *
     * @param query        查询条件（部件订单ID必填，零件图号可选）
     * @param limitlength  每页条数（未传或 ≤0 时默认 20）
     * @param startpage    页码（从 1 开始，未传或 ≤0 时默认第 1 页）
     */
    public AjaxResult queryAttachmentFlawDetectWeldTreeByPartId(WeldingTaskWeldTreeQuery query, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            if (query == null || StringUtils.isEmpty(query.getPARTORDERID())) {
                return AjaxResult.error("部件ID不能为空");
            }
            if (limitlength == null || limitlength <= 0) {
                limitlength = 20;
            }
            if (startpage == null || startpage <= 0) {
                startpage = 1;
            }
            syslog.info("[WeldingTaskWT.queryAttachmentFlawDetectWeldTreeByPartId] 入参: PARTORDERID={}, PDRAWINGNUMBER={}, limitlength={}, startpage={}",
                    query.getPARTORDERID(), query.getPDRAWINGNUMBER(), limitlength, startpage);
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = WeldingTaskWTSql.queryAttachmentFlawDetectWeldTreeByPartId(
                    query.getPARTORDERID(), query.getPDRAWINGNUMBER());
            String pageSql = StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString();
            syslog.info("[WeldingTaskWT.queryAttachmentFlawDetectWeldTreeByPartId] 执行SQL: {}", pageSql);
            List<WeldingTaskWeldFlatRow> rows = JDBCUtils.getForList(conn, WeldingTaskWeldFlatRow.class, pageSql);
            StringBuilder countSql = WeldingTaskWTSql.queryAttachmentFlawDetectWeldTreeByPartIdCount(
                    query.getPARTORDERID(), query.getPDRAWINGNUMBER());
            syslog.info("[WeldingTaskWT.queryAttachmentFlawDetectWeldTreeByPartId] 统计SQL: {}", countSql);
            BigDecimal value = JDBCUtils.getValue(conn, countSql.toString());
            Integer totality = value == null ? 0 : value.intValue();
            conn.commit();
            syslog.info("[WeldingTaskWT.queryAttachmentFlawDetectWeldTreeByPartId] 查询完成, 返回条数={}, 总条数={}",
                    rows == null ? 0 : rows.size(), totality);
            return AjaxResult.success("查询成功！", rows, totality);
        } catch (BaseRuntimeException e) {
            syslog.error("[WeldingTaskWT.queryAttachmentFlawDetectWeldTreeByPartId] 业务异常: {}", e.getAlterErrMessage(), e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            syslog.error("[WeldingTaskWT.queryAttachmentFlawDetectWeldTreeByPartId] 系统异常", e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 将平铺的焊缝明细行按「零件图号 + 批次号」分组，组装成父子树结构。
     * <p>分组键使用 buildWeldTreeGroupKey 生成，确保同一零件图号不同批次拆分为不同父节点。</p>
     */
    private List<WeldingTaskWeldParentNode> buildWeldTree(List<WeldingTaskWeldFlatRow> rows) {
        Map<String, WeldingTaskWeldParentNode> groupMap = new LinkedHashMap<String, WeldingTaskWeldParentNode>();
        if (rows == null || rows.isEmpty()) {
            return new ArrayList<WeldingTaskWeldParentNode>();
        }
        for (WeldingTaskWeldFlatRow row : rows) {
            String key = buildWeldTreeGroupKey(row.getPDRAWINGNUMBER(), row.getMOMBY2());
            WeldingTaskWeldParentNode parent = groupMap.get(key);
            if (parent == null) {
                parent = new WeldingTaskWeldParentNode();
                parent.setPDRAWINGNUMBER(row.getPDRAWINGNUMBER());
                parent.setMOMBY2(row.getMOMBY2());
                parent.setBASEMETAL(row.getBASEMETAL());
                parent.setBASEMETALDIAMETER(row.getBASEMETALDIAMETER());
                parent.setBASEMETALTHICKNESS(row.getBASEMETALTHICKNESS());
                parent.setSONMETAL(row.getSONMETAL());
                parent.setSONMETALDIAMETER(row.getSONMETALDIAMETER());
                parent.setSONMETALTHICKNESS(row.getSONMETALTHICKNESS());
                parent.setFLAWNODE(row.getFLAWNODE());
                parent.setFLAWTYPE(row.getFLAWTYPE());
                parent.setQCFORMTEMPLATENAME(row.getQCFORMTEMPLATENAME());
                parent.setQCSTANDARDNAME(row.getQCSTANDARDNAME());
                parent.setWELDINGMETHOD(row.getWELDINGMETHOD());
                parent.setPACKAGENO(row.getPACKAGENO());
                parent.setDELEGATEISSUE(row.getDELEGATEISSUE());
                parent.setWELDCOUNT(0);
                groupMap.put(key, parent);
            }

            WeldingTaskWeldChildNode child = new WeldingTaskWeldChildNode();
            child.setWELDQCTASKID(row.getWELDQCTASKID());
            child.setMOMWELDCODE(row.getMOMWELDCODE());
            child.setGROOVE(row.getGROOVE());
            child.setQUALIFIED(row.getQUALIFIED());
            parent.getCHILDREN().add(child);
            parent.setWELDCOUNT(parent.getCHILDREN().size());
        }
        return new ArrayList<WeldingTaskWeldParentNode>(groupMap.values());
    }

    private String buildWeldTreeGroupKey(String pDrawingNumber, String momBy2) {
        String key = (pDrawingNumber == null ? "" : pDrawingNumber) + "|" + (momBy2 == null ? "" : momBy2);
        if (StringUtils.isEmpty(key) || "|".equals(key)) {
            return "UNKNOWN";
        }
        return key;
    }

    /**
     * 固定焊：第三方系统推送射线委托数据。
     */
    public AjaxResult pushRayEntrustmentFixedWeld(WeldingTaskEntrustPushQuery query) {
        Connection conn = null;
        try {
            if (query == null || StringUtils.isEmpty(query.getWELDQCTASKIDS())) {
                return AjaxResult.error("WELDQCTASKID不能为空");
            }
            String weldQcTaskIdsInSql = buildInSqlFromCommaIds(query.getWELDQCTASKIDS());
            if (StringUtils.isEmpty(weldQcTaskIdsInSql)) {
                return AjaxResult.error("WELDQCTASKID格式错误");
            }

            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = WeldingTaskWTSql.queryRayEntrustPushRows(weldQcTaskIdsInSql);
            syslog.info("[WeldingTaskWT.pushRayEntrustmentFixedWeld] 执行SQL: {}", sql);
            List<WeldingTaskEntrustPushRow> rows = JDBCUtils.getForList(conn, WeldingTaskEntrustPushRow.class, sql.toString());
            if (rows == null || rows.isEmpty()) {
                return AjaxResult.error("未查询到可推送的固定焊射线委托数据");
            }

            List<Map<String, Object>> requestList = buildRayEntrustRequestList(rows);

            String requestJson = JSONUtils.listToJson(requestList);
            syslog.info("[WeldingTaskWT.pushRayEntrustmentFixedWeld] 请求URL: {}", FIXED_WELD_RAY_ENTRUST_URL);
            syslog.info("[WeldingTaskWT.pushRayEntrustmentFixedWeld] 请求条数: {}", requestList.size());
            syslog.info("[WeldingTaskWT.pushRayEntrustmentFixedWeld] 请求参数: {}", requestJson);
            String responseBody = postJsonWithHeaders(FIXED_WELD_RAY_ENTRUST_URL, requestJson);
            syslog.info("[WeldingTaskWT.pushRayEntrustmentFixedWeld] 返回: {}", responseBody);

            updateDelegateIssueIssued(conn, rows);

            conn.commit();
            return AjaxResult.success("推送成功", responseBody);
        } catch (BaseRuntimeException e) {
            syslog.error("[WeldingTaskWT.pushRayEntrustmentFixedWeld] 业务异常: {}", e.getAlterErrMessage(), e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            syslog.error("[WeldingTaskWT.pushRayEntrustmentFixedWeld] 系统异常", e);
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 推送成功后，按分组维度（工号/部件图号/零件图号）将 DELEGATEISSUE 更新为 1（已下发）。
     */
    private void updateDelegateIssueIssued(Connection conn, List<WeldingTaskEntrustPushRow> rows) {
        if (rows == null || rows.isEmpty()) {
            return;
        }
        Set<String> processedKeys = new HashSet<String>();
        for (WeldingTaskEntrustPushRow row : rows) {
            String groupKey = buildEntrustGroupKey(row);
            if (processedKeys.contains(groupKey)) {
                continue;
            }
            processedKeys.add(groupKey);
            StringBuilder updateSql = WeldingTaskWTSql.updateDelegateIssueIssued(
                    row.getJOBNUMBER(), row.getPARTDRAWINGNUMBER(), row.getCOMPONENTDRAWINGNUMBER());
            syslog.info("[WeldingTaskWT.pushRayEntrustmentFixedWeld] 更新委托下发状态SQL: {}", updateSql);
            int affected = JDBCUtils.update(conn, updateSql.toString());
            syslog.info("[WeldingTaskWT.pushRayEntrustmentFixedWeld] 更新委托下发状态, groupKey={}, 影响行数={}",
                    groupKey, affected);
        }
    }

    private String buildEntrustGroupKey(WeldingTaskEntrustPushRow row) {
        return (row.getJOBNUMBER() == null ? "" : row.getJOBNUMBER()) + "|"
                + (row.getPARTDRAWINGNUMBER() == null ? "" : row.getPARTDRAWINGNUMBER()) + "|"
                + (row.getCOMPONENTDRAWINGNUMBER() == null ? "" : row.getCOMPONENTDRAWINGNUMBER());
    }

    private String buildInSqlFromCommaIds(String ids) {
        String[] split = ids.split(",");
        List<String> validIds = new ArrayList<String>();
        for (String id : split) {
            if (StringUtils.isNotEmpty(id)) {
                validIds.add("'" + id.trim().replace("'", "''") + "'");
            }
        }
        if (validIds.isEmpty()) {
            return "";
        }
        return String.join(",", validIds);
    }

    /**
     * 将明细行按（工号/部件图号/零件图号 COMPONENTDRAWINGNUMBER）分组，组装为父子结构请求。
     * <p>父级 weldingJoint 为该组下焊口数量（明细条数）。</p>
     */
    private List<Map<String, Object>> buildRayEntrustRequestList(List<WeldingTaskEntrustPushRow> rows) {
        Map<String, List<WeldingTaskEntrustPushRow>> grouped = new LinkedHashMap<String, List<WeldingTaskEntrustPushRow>>();
        for (WeldingTaskEntrustPushRow row : rows) {
            String key = (row.getJOBNUMBER() == null ? "" : row.getJOBNUMBER()) + "|"
                    + (row.getPARTDRAWINGNUMBER() == null ? "" : row.getPARTDRAWINGNUMBER()) + "|"
                    + (row.getCOMPONENTDRAWINGNUMBER() == null ? "" : row.getCOMPONENTDRAWINGNUMBER());
            List<WeldingTaskEntrustPushRow> list = grouped.get(key);
            if (list == null) {
                list = new ArrayList<WeldingTaskEntrustPushRow>();
                grouped.put(key, list);
            }
            list.add(row);
        }

        List<Map<String, Object>> requestList = new ArrayList<Map<String, Object>>();
        for (List<WeldingTaskEntrustPushRow> groupRows : grouped.values()) {
            requestList.add(buildRayEntrustRequestBody(groupRows));
        }
        return requestList;
    }

    private Map<String, Object> buildRayEntrustRequestBody(List<WeldingTaskEntrustPushRow> groupRows) {
        WeldingTaskEntrustPushRow row = groupRows.get(0);
        Map<String, Object> body = new HashMap<String, Object>();
        body.put("jobNo", row.getJOBNUMBER()); // 工号
        body.put(
                "partName",
                StringUtils.isNotEmpty(row.getMOMPARTSDRAWINGNAME())
                        ? row.getMOMPARTSDRAWINGNAME()
                        : row.getPARTDRAWINGNAME()); // 部件名称
        body.put("figureNumber", row.getPARTDRAWINGNUMBER()); // 部件图号
        body.put("entrustingUnit", "103"); // 委托单位（固定值写103车间）
        body.put("componentFigureNumber", ""); // 元件图号（默认为空）
        body.put("pipeLoopId", row.getPIPELOOPID()); // 管圈id（生产订单分批id）
        body.put("grooveType", row.getGROOVE()); // 坡口形式（U）
        body.put("repairStatus", buildRepairStatus(row.getREPAIRSTATUS())); // 返修状态
        body.put("serialNo", ""); // 流程号
        body.put("weldingJoint", String.valueOf(groupRows.size())); // 焊口数
        body.put("remarkText", "固定焊焊口委托"); // 备注信息
        body.put("creatorName", row.getDECLARANTER()); // 创建人
        body.put("detailList", buildDetailList(groupRows));
        return body;
    }

    private List<Map<String, Object>> buildDetailList(List<WeldingTaskEntrustPushRow> groupRows) {
        List<Map<String, Object>> detailList = new ArrayList<Map<String, Object>>();
        if (groupRows == null || groupRows.isEmpty()) {
            return detailList;
        }
        WeldingTaskEntrustPushRow first = groupRows.get(0);
        String surfaceDetectionRatio = buildSamplingRatio(first.getSAMPLINGPROPORTION());

        for (WeldingTaskEntrustPushRow row : groupRows) {
            detailList.add(buildDetail(row, surfaceDetectionRatio));
        }
        return detailList;
    }

    private Map<String, Object> buildDetail(WeldingTaskEntrustPushRow row, String surfaceDetectionRatio) {
        Map<String, Object> detail = new HashMap<String, Object>();
        detail.put("momId", row.getWELDQCTASKID()); // MOM探伤任务唯一ID
        detail.put("partFigureNumber", row.getCOMPONENTDRAWINGNUMBER()); // 零件图号
        detail.put("weldNo", row.getMOMWELDCODE()); // 焊缝编号
        detail.put("material", row.getBASEMETAL()); // 母材材质
        detail.put("specification", buildSpecification(row.getBASEMETALDIAMETER(), row.getBASEMETALTHICKNESS())); // 母材规格
        detail.put("subMaterial", row.getSONMETAL()); // 子材材质
        detail.put("subSpecification", buildSpecification(row.getSONMETALDIAMETER(), row.getSONMETALTHICKNESS())); // 子材规格
        detail.put("detectionStandard", row.getQCSTANDARDNAME()); // 探伤标准/级别
        detail.put("detectionMethod", row.getFLAWTYPE()); // 探伤方式
        detail.put("surfaceDetectionRatio", surfaceDetectionRatio); // 探伤比例
        detail.put("detectionOccasion", row.getFLAWNODE()); // 探伤节点
        return detail;
    }

    private String buildRepairStatus(String repairStatus) {
        if (StringUtils.isEmpty(repairStatus)) {
            return "";
        }
        if ("0".equals(repairStatus)) {
            return "首次检测";
        }
        if ("1".equals(repairStatus)) {
            return "返修";
        }
        return repairStatus;
    }

    private String buildSpecification(String diameter, String thickness) {
        if (StringUtils.isEmpty(diameter) && StringUtils.isEmpty(thickness)) {
            return "";
        }
        if (StringUtils.isEmpty(diameter)) {
            return thickness;
        }
        if (StringUtils.isEmpty(thickness)) {
            return diameter;
        }
        return diameter + "×" + thickness;
    }

    private String buildSamplingRatio(BigDecimal ratio) {
        if (ratio == null) {
            return "";
        }
        return ratio.stripTrailingZeros().toPlainString() + "%";
    }

    private String postJsonWithHeaders(String url, String json) {
        OkHttpClient client = new OkHttpClient.Builder().build();
        RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), json);
        Request request = new Request.Builder()
                .url(url)
                .method("POST", body)
                .addHeader("Content-Type", "application/json")
                .addHeader("Authorization", FIXED_WELD_RAY_ENTRUST_AUTH)
                .addHeader("X-ECC-Current-Tenant", FIXED_WELD_RAY_ENTRUST_TENANT)
                .addHeader("Accept-Language", "zh-CHS")
                .build();
        try (Response response = client.newCall(request).execute()) {
            String responseBody = response.body() == null ? "" : response.body().string();
            if (response.code() != 200) {
                throwBiz("集控系统接口异常, HTTP状态码:" + response.code());
            }
            if (StringUtils.isEmpty(responseBody)) {
                throwBiz("集控系统接口异常: 返回内容为空");
            }
            Map<?, ?> map = JSONUtils.readJson2Object(responseBody, Map.class);
            Object data = map.get("data");
            if (data instanceof Boolean && !((Boolean) data)) {
                Object msg = map.get("mesg");
                throwBiz(StringUtils.isEmpty(msg == null ? "" : String.valueOf(msg)) ? "集控系统接口返回失败" : String.valueOf(msg));
            }
            return responseBody;
        } catch (BaseRuntimeException e) {
            throw e;
        } catch (Exception e) {
            BaseRuntimeException ex = new BaseRuntimeException("集控系统接口异常:" + e.getMessage());
            ex.setAlterErrMessage("集控系统接口异常:" + e.getMessage());
            throw ex;
        }
    }

    private void throwBiz(String message) {
        BaseRuntimeException e = new BaseRuntimeException(message);
        e.setAlterErrMessage(message);
        throw e;
    }
}
