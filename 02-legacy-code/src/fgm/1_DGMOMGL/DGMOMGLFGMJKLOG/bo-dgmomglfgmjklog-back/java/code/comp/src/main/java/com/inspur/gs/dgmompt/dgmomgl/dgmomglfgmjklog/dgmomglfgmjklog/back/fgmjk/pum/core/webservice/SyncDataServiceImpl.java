package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.webservice;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.JDBCUtils;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import com.alibaba.fastjson.JSON;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.PartnerBankAccountsDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.webservice.SyncDataService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.convert.EmpConvert;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.convert.OrgConvert;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.convert.PartnerConvert;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.manager.RpcClientManager;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.util.*;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.rpc.client.RpcClassHolder;
import io.iec.edp.caf.sysmanager.api.common.AuditEntity;
import io.iec.edp.caf.sysmanager.api.common.UserPosOrgPackage;
import io.iec.edp.caf.sysmanager.api.data.user.UserPosOrg;
import io.iec.edp.caf.sysmanager.api.manager.user.UserPosOrgManager;
import io.iec.edp.caf.sysmanager.api.manager.user.UserPositionManager;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.hibernate.SQLQuery;
import org.hibernate.transform.Transformers;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.sql.Connection;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @author: liuzhengjian
 * @date: 2020/9/22 11:12 上午
 * @description: 数据同步接口实现类
 */
@SuppressWarnings("ReassignedVariable")
@Slf4j
public class SyncDataServiceImpl implements SyncDataService {

    /**
     * 注入 组织-参数对象转换
     */
    private OrgConvert orgConvert;

    /**
     * 注入 行政人员-参数对象转换
     */
    private EmpConvert empConvert;

    /**
     * 注入 数据校验工具类
     */
    private ValidateUtils validateUtil;

    /**
     * 注入 MAP工具类 主要实现实体对象到MAP集合的转换
     */
    private MapUtils mapUtil;

    /**
     * 注入 反射工具类 主要用户校验时根据属性名称调用get方法获取属性值
     */
    private ReflectUtils reflectUtil;

    /**
     * 注入 RPC调用管理
     */
    private RpcClientManager rpcClientManager;

    /**
     * 注入 请求上下文工具类
     */
    private ContextUtil contextUtil;

    /**
     * 注入 公用工具类
     */
    private CommonUtils commonUtils;

    /**
     * 注入 错误信息表仓库接口
     */
    private ErrorInfoRepository errorInfoRepository;

    //
    private DecUserTypeToPostRepository decUserTypeToPostRepository;


    private RpcClassHolder rpcClassHolder = SpringBeanUtils.getBean(RpcClassHolder.class);

    private DecBfEmployeeSysUserRepository dbsRepository;

    private DecWorkConnectionRepository decWorkConnectionRepository;

    /**
     * 无参构造：兼容 FgmAutoConfiguration 中直接 new SyncDataServiceImpl() 的用法。
     */
    public SyncDataServiceImpl() {
        this(
                SpringBeanUtils.getBean(OrgConvert.class),
                SpringBeanUtils.getBean(EmpConvert.class),
                SpringBeanUtils.getBean(ValidateUtils.class),
                SpringBeanUtils.getBean(MapUtils.class),
                SpringBeanUtils.getBean(RpcClientManager.class),
                SpringBeanUtils.getBean(ContextUtil.class),
                SpringBeanUtils.getBean(ReflectUtils.class),
                SpringBeanUtils.getBean(CommonUtils.class),
                SpringBeanUtils.getBean(ErrorInfoRepository.class),
                SpringBeanUtils.getBean(DecUserTypeToPostRepository.class),
                SpringBeanUtils.getBean(DecBfEmployeeSysUserRepository.class),
                SpringBeanUtils.getBean(DecWorkConnectionRepository.class)
        );
    }

    /**
     * @param orgConvert: 组织-参数对象转换
     * @return: null
     * @author: liuzhengjian
     * @date: 2020/9/22 5:34 下午
     * @description: 重写构造方法，方便config中注入
     */
    public SyncDataServiceImpl(OrgConvert orgConvert,
                               EmpConvert empConvert,
                               ValidateUtils validateUtil,
                               MapUtils mapUtil,
                               RpcClientManager rpcClientManager,
                               ContextUtil contextUtil,
                               ReflectUtils reflectUtil,
                               CommonUtils commonUtils,
                               ErrorInfoRepository errorInfoRepository,
                               DecUserTypeToPostRepository decUserTypeToPostRepository,
                               DecBfEmployeeSysUserRepository dbsRepository,
                               DecWorkConnectionRepository decWorkConnectionRepository) {
        this.orgConvert = orgConvert;
        this.empConvert = empConvert;
        this.validateUtil = validateUtil;
        this.mapUtil = mapUtil;
        this.rpcClientManager = rpcClientManager;
        this.contextUtil = contextUtil;
        this.reflectUtil = reflectUtil;
        this.commonUtils = commonUtils;
        this.errorInfoRepository = errorInfoRepository;
        this.decUserTypeToPostRepository = decUserTypeToPostRepository;
        this.dbsRepository = dbsRepository;
        this.decWorkConnectionRepository = decWorkConnectionRepository;
    }


    /**
     * @param disDataStr: 同步组织接口中传入的参数对象
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO
     * @author: liuzhengjian
     * @date: 2020/9/22 11:20 上午
     * @description: 同步组织到财务共享Cloud服务的接口实现方法
     */
    @Override
    public ResultDTO syncOrgBasicInfo(DisDataStrsDTO<OrgDisDataStrDTO> disDataStr) {
        long startMs = System.currentTimeMillis();
        List<OrgDisDataStrDTO> orgDisDataStrDTOs = Optional.ofNullable(disDataStr)
                .map(DisDataStrsDTO::getParameters)
                .orElse(Collections.emptyList());
        int batchSize = orgDisDataStrDTOs.size();
        log.info("syncOrgBasicInfo 开始, 待同步组织条数={}", batchSize);
        if (batchSize == 0) {
            log.warn("syncOrgBasicInfo 入参 parameters 为空，直接返回");
        } else if (log.isDebugEnabled()) {
            log.debug("syncOrgBasicInfo 入参全量 JSON: {}", JSON.toJSONString(orgDisDataStrDTOs));
        } else {
            log.info("syncOrgBasicInfo 入参摘要: 首条 defaultFieldId={}, orgId={}",
                    orgDisDataStrDTOs.get(0).getDefaultFieldId(),
                    orgDisDataStrDTOs.get(0).getOrgId());
        }

        Map<String, String> errorInfo = new HashMap<>(batchSize);
        List<ErrorInfoEntity> errorDBList = new ArrayList<>();

        for (OrgDisDataStrDTO currentOrgDisData : orgDisDataStrDTOs) {
            String defaultFieldId = currentOrgDisData.getDefaultFieldId();

            // ① 参数校验
            String validErrorMsg = validateUtil.validateOrgDisData(currentOrgDisData);
            if (validErrorMsg != null) {
                String msg = "数据校验失败[" + validErrorMsg + "]";
                errorInfo.put(defaultFieldId, msg);
                log.error("syncOrgBasicInfo 校验失败: defaultFieldId={}, orgId={}, msg={}", defaultFieldId, currentOrgDisData.getOrgId(), msg);
                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentOrgDisData.toString(), "", msg, new Timestamp(System.currentTimeMillis())));
                continue;
            }

            OrganizationDTO organizationDTO = orgConvert.restParamConvertRpcParam(currentOrgDisData);
            String orgCode = organizationDTO.getCode();

            // ② 查询主组织当前状态
            String operation = rpcClientManager.queryMasterOrgStatus(orgCode);
            if (operation.startsWith("ERROR")) {
                String msg = "数据查询失败[" + operation.substring(5) + "]";
                errorInfo.put(defaultFieldId, msg);
                log.error("syncOrgBasicInfo 状态查询失败: defaultFieldId={}, orgCode={}, msg={}", defaultFieldId, orgCode, msg);
                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentOrgDisData.toString(), organizationDTO.toString(), msg, new Timestamp(System.currentTimeMillis())));
                continue;
            }

            // ③ modifymaster 操作跳过（主数据端已是最新，无需同步）
            if (operation.startsWith("modifymaster")) {
                // 把&符号前面的内容赋值到同步操作上
                operation = operation.split("&")[0];
                organizationDTO.setId(getSingleResult(organizationDTO.getCode()));
//                continue;
            }

            // ④ 解析父组织 ID
            String parentCodeParam = organizationDTO.getParentId();
            String resolvedParentId = "root".equalsIgnoreCase(parentCodeParam)
                    ? parentCodeParam
                    : getSingleResult(parentCodeParam);
            if (!"root".equalsIgnoreCase(parentCodeParam) && !StringUtils.hasText(resolvedParentId)) {
                String msg = "数据同步失败[父ID不存在，Cloud未解析到父组织ID，parentCode=" + parentCodeParam + "]";
                errorInfo.put(defaultFieldId, msg);
                log.error("syncOrgBasicInfo 父ID解析失败: defaultFieldId={}, orgCode={}, msg={}", defaultFieldId, orgCode, msg);
                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentOrgDisData.toString(), organizationDTO.toString(), msg, new Timestamp(System.currentTimeMillis())));
                continue;
            }
            organizationDTO.setParentId(resolvedParentId);

            // ⑤ 检查主组织（BFMASTERORGANIZATION）中是否存在父级记录
            String pidMaster = getSingleResult222(parentCodeParam);
            if (!StringUtils.hasText(pidMaster)) {
                log.warn("syncOrgBasicInfo 主组织无父级记录，跳过本条: defaultFieldId={}, orgCode={}, parentCode={}", defaultFieldId, orgCode, parentCodeParam);
                continue;
            }

            // ⑥ 调用主同步 RPC
            log.info("syncOrgBasicInfo 调用主同步 RPC: defaultFieldId={}, orgCode={}, operation={}, parentId={}", defaultFieldId, orgCode, operation, organizationDTO.getParentId());
            String syncErrorMsg = rpcClientManager.syncOrgBasicInfo(operation, mapUtil.beanToMapFromJson(organizationDTO), contextUtil);
            log.info("syncOrgBasicInfo 主同步 RPC 返回: defaultFieldId={}, orgCode={}, syncErrorMsg={}", defaultFieldId, orgCode, syncErrorMsg);
            if (syncErrorMsg != null) {
                String msg = "数据同步失败[" + syncErrorMsg + "]";
                errorInfo.put(defaultFieldId, msg);
                log.error("syncOrgBasicInfo 主同步失败: defaultFieldId={}, orgCode={}, msg={}", defaultFieldId, orgCode, msg);
                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentOrgDisData.toString(), organizationDTO.toString(), msg, new Timestamp(System.currentTimeMillis())));
                continue;
            }

            // ⑦ 主同步成功后，单独同步行政组织扩展属性
            String errorInfoXZZZ = rpcClientManager.syncOrgBasicInfo("modify", mapUtil.beanToMapFromJson(organizationDTO), contextUtil);

            // ⑧ 处理启停用状态
            String changeStatus = null;
            String defaultFieldStatus = currentOrgDisData.getDefaultFieldStatus();
            String statusOperation = "";
            if ("add".equals(operation) && "0".equals(defaultFieldStatus)) {
                changeStatus = rpcClientManager.disableOrEnableMasterOrg("disablemaster", organizationDTO.getId(), contextUtil);
            }
            if ("enablemaster".equals(statusOperation) && "0".equals(defaultFieldStatus)) {
                changeStatus = rpcClientManager.disableOrEnableMasterOrg("disablemaster", organizationDTO.getId(), contextUtil);
            }
            if ("disablemaster".equals(statusOperation) && "1".equals(defaultFieldStatus)) {
                changeStatus = rpcClientManager.disableOrEnableMasterOrg("enablemaster", organizationDTO.getId(), contextUtil);
            }
            if (changeStatus != null || errorInfoXZZZ != null) {
                String msg = "数据启停用失败或者扩展属性同步失败[" + changeStatus + ";" + errorInfoXZZZ + "]";
                errorInfo.put(defaultFieldId, msg);
                log.error("syncOrgBasicInfo 启停用/扩展属性失败: defaultFieldId={}, orgCode={}, msg={}", defaultFieldId, orgCode, msg);
                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentOrgDisData.toString(), organizationDTO.toString(), msg, new Timestamp(System.currentTimeMillis())));
                continue;
            }

            // ⑨ 调整组织排序（父级下第一个组织返回"0"时无需调整）
            String mbId = rpcClientManager.queryShortCode(orgCode, organizationDTO.getParentId());
            if (!"0".equals(mbId)) {
                String sortStatus = rpcClientManager.syncOrgSort(orgCode, mbId.split("#")[1], mbId.split("#")[0]).getResult();
                if (!"T".equals(sortStatus)) {
                    String msg = "数据调整排序失败[" + sortStatus + "]";
                    errorInfo.put(defaultFieldId, msg);
                    log.error("syncOrgBasicInfo 排序调整失败: defaultFieldId={}, orgCode={}, msg={}", defaultFieldId, orgCode, msg);
                    errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentOrgDisData.toString(), organizationDTO.toString(), msg, new Timestamp(System.currentTimeMillis())));
                }
            }





        }

        ResultDTO result = new ResultDTO();
        long costMs = System.currentTimeMillis() - startMs;
        if (errorInfo.isEmpty()) {
            result.setResult(RestServiceResultEnum.S.toString());
            log.info("syncOrgBasicInfo 结束, 结果=S, 总耗时={}ms, 处理条数={}", costMs, batchSize);
        } else {
            result.setResult(RestServiceResultEnum.F.toString());
            result.setParameters(errorInfo);
            errorInfoRepository.saveAll(errorDBList);
            log.warn("syncOrgBasicInfo 结束, 结果=F, 总耗时={}ms, 处理条数={}, 失败条数={}, 失败 defaultFieldId 列表={}",
                    costMs, batchSize, errorInfo.size(), errorInfo.keySet());
        }
        return result;
    }

    /**
     * @param disDataStr: 传入的数据参数
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO
     * @author: liuzhengjian
     * @date: 2020/9/28 3:38 下午
     * @description: 同步行政组织的成本中心和成本中心名称两个字段接口实现方法
     */
    @Override
    public ResultDTO syncOrgCostCenterInfo(DisDataStrsDTO<OrgCostCenterDisDataStrDTO> disDataStr) {
        // 新建REST参数组织信息集合 获取参数中的Parameters
        List<OrgCostCenterDisDataStrDTO> orgCostCenterDisDataStrDTOs = disDataStr.getParameters();
        log.error("2.MDM-IGIX-组织机构（成本中心）:" + JSON.toJSONString(orgCostCenterDisDataStrDTOs));
        // 新建错误信息MAP集合
        Map<String, String> errorInfo = new HashMap<>(orgCostCenterDisDataStrDTOs.size());
        // 定义异常信息数据表集合
        List<ErrorInfoEntity> errorDBList = new ArrayList<>();
        // for循环校验REST接口参数 同时转换为RPC调用参数
        for (int i = 0; i < orgCostCenterDisDataStrDTOs.size(); i++) {
            // 这里因为后面频繁使用当前对象 所以此处引入变量
            OrgCostCenterDisDataStrDTO currentDisData = orgCostCenterDisDataStrDTOs.get(i);
            // 调用REST参数校验方法 检验MDM传过来的参数是否正确 同时返回错误信息，如无错误错误信息为null
            String validErrorMsg = validateUtil.validateOrgCostCenter(currentDisData, rpcClientManager);
            // 如果错误信息为空则说明MDM传过来的参数无问题 直接调用RPC同步接口同步数据
            if (validErrorMsg == null) {
                // 调用对象转换方法将REST对象转换为RPC参数对象
                AdminOrganizationDTO organizationDTO = orgConvert.restParamConvertRpcParamForCc(currentDisData);
                // 实现数据同步 并获取错误信息 如果没有返回null
                String syncErrorMsg = rpcClientManager.syncOrgCostCenterInfo(mapUtil.beanToMapFromJson(organizationDTO), contextUtil);
                // 如果错误信息不为null 说明存在错误 将错误信息放大错误信息返回中
                if (syncErrorMsg != null) {
                    errorInfo.put(currentDisData.getDefaultFieldId(), "数据同步失败[" + syncErrorMsg + "]");
                    log.error("MDM数据ID：{}，Cloud组织机构代码：{}，错误信息：{}。", currentDisData.getDefaultFieldId(), organizationDTO.getCode(), "数据同步失败[" + syncErrorMsg + "]");
                    errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), organizationDTO.toString(), "数据同步失败[" + syncErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
                }
            }
            // 否则就是存在问题，按照MDM要求组装错误信息MAP键值对
            else {
                errorInfo.put(currentDisData.getDefaultFieldId(), validErrorMsg);
                log.error("MDM数据ID：{}，Cloud组织机构代码：{}，错误信息：{}。", currentDisData.getDefaultFieldId(), currentDisData.getOrgId(), "数据校验失败[" + validErrorMsg + "]");
                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), "", "数据校验失败[" + validErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
            }
        }
        // 声明返回值JSON数据对象
        ResultDTO result = new ResultDTO();
        // 判断Map集合是否为空
        if (errorInfo.isEmpty()) {
            // 赋值结果标志位位S
            result.setResult(RestServiceResultEnum.S.toString());
        } else {
            // 赋值结果标志位位F
            result.setResult(RestServiceResultEnum.F.toString());
            // 赋值错误信息Map信息集合
            result.setParameters(errorInfo);
            // 错误信息存到数据库表中
            errorInfoRepository.saveAll(errorDBList);
        }
        return result;
    }

    /**
     * @param disDataStr: 同步行政人员接口中传入的参数对象
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO
     * @author: liuzhengjian
     * @date: 2020/9/29 3:23 下午
     * @description: 同步行政人员基本信息到Cloud服务的实现方法
     */
    @Override
    public ResultDTO syncEmpBasicInfo(DisDataStrsDTO<EmpBasicInfoDisDataStrDTO> disDataStr) {
        // 新建REST参数组织信息集合 获取参数中的Parameters
        List<EmpBasicInfoDisDataStrDTO> empBasicInfoDisDataStrDTOs = disDataStr.getParameters();
        log.error("3.MDM-IGIX-内部人员（劳动关系）:" + JSON.toJSONString(empBasicInfoDisDataStrDTOs));
        // 新建错误信息MAP集合
        Map<String, String> errorInfo = new HashMap<>(empBasicInfoDisDataStrDTOs.size());
        // 定义异常信息数据表集合
        List<ErrorInfoEntity> errorDBList = new ArrayList<>();
        // for循环校验REST接口参数 同时转换为RPC调用参数
        for (int i = 0; i < empBasicInfoDisDataStrDTOs.size(); i++) {
            // 这里因为后面频繁使用当前对象 所以此处引入变量
            EmpBasicInfoDisDataStrDTO currentDisData = empBasicInfoDisDataStrDTOs.get(i);
            String validErrorMsg = validateUtil.validateEmpBasicInfo(currentDisData, reflectUtil, rpcClientManager);
            // 新增逻辑：因为组织ID和CODE有不一致现象，需根据CODE去查ID
            // 查询组织，判断用户所在的组织是否存在
            RpcResultDTO orgData = rpcClientManager.queryOrgDate(currentDisData.getOrgId());
            if ("T".equals(orgData.getResult()) && orgData.getParameters().size() > 0) {
                currentDisData.setOrgId(((LinkedHashMap) orgData.getParameters().get(0)).get("ID").toString());
                // 如果错误信息为空则说明MDM传过来的参数无问题 直接调用RPC同步接口同步数据
                if (validErrorMsg == null) {
                    // 调用对象转换方法将REST对象转换为RPC参数对象
                    EmpBasicInfoDTO empBasicInfoDTO = empConvert.basicInfoConvert(currentDisData);
                    // 获取当前用户信息的状态 是不是存在 是新增还是修改
                    String operation = rpcClientManager.queryEmpBasicInfoStatus(empBasicInfoDTO.getCode());
                    // 如果返回的状态以ERROR开头说明出现了错误直接返回错误信息
                    if (operation.startsWith("ERROR")) {
                        errorInfo.put(currentDisData.getDefaultFieldId(), "数据查询失败[" + operation.substring(5) + "]");
                        log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentDisData.getDefaultFieldId(), empBasicInfoDTO.getCode(), "数据查询失败[" + operation.substring(5) + "]");
                        errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), empBasicInfoDTO.toString(), "数据查询失败[" + operation.substring(5) + "]", new Timestamp(System.currentTimeMillis())));
                    }
                    // 否则实现数据同步接口
                    else {
                        // 声明启用停用操作名称为空
                        String statusOperation = "";
                        // 如果操作是以修改开头
                        if (operation.startsWith("modify")) {
                            //continue;
                            // 把&符号后面的内容赋值到状态操作名称上
                            statusOperation = operation.split("&")[1];
                            // 把&符号前面的内容赋值到同步操作上
                            operation = operation.split("&")[0];

                            String empSql = "SELECT BFEMPLOYEE.ID AS \"result\" " +
                                    "FROM BFEMPLOYEE " +
                                    "LEFT JOIN BFNATIONALANDREGIONALDICT BFNATIONALANDREGIONALDICT ON BFEMPLOYEE.COUNTRYORAERA = BFNATIONALANDREGIONALDICT.ID " +
                                    "LEFT JOIN GSPUSER GSPUSER ON BFEMPLOYEE.SYSUSER = GSPUSER.ID " +
                                    "LEFT JOIN BFADMINDIVISION BFADMINDIVISION ON BFEMPLOYEE.LOCATION = BFADMINDIVISION.ID " +
                                    "LEFT JOIN BFCODEITEMS BFCODEITEMS1 ON BFEMPLOYEE.IDENTITYTYPE = BFCODEITEMS1.ID " +
                                    "LEFT JOIN BFCODEITEMS BFCODEITEMS ON BFEMPLOYEE.GENDER = BFCODEITEMS.ID " +
                                    "LEFT JOIN GSPSECURITYLEVEL GSPSECURITYLEVEL ON BFEMPLOYEE.SECURITYLEVEL = GSPSECURITYLEVEL.ID " +
                                    "LEFT JOIN BFEMPLOYEELEVEL BFEMPLOYEELEVEL ON BFEMPLOYEE.EMPLOYEELEVEL = BFEMPLOYEELEVEL.ID " +
                                    "LEFT JOIN BFADMINORGANIZATION BFADMINORGANIZATION ON BFEMPLOYEE.ORGANIZATION = BFADMINORGANIZATION.ID " +
                                    "LEFT JOIN BFMASTERORGANIZATIONTYPE BFMASTERORGANIZATIONTYPE ON BFADMINORGANIZATION.ORGTYPE = BFMASTERORGANIZATIONTYPE.ID " +
                                    "LEFT JOIN BFADMINORGANIZATION BFADMINORGANIZATION2 ON BFADMINORGANIZATION.OWNERID = BFADMINORGANIZATION2.ID " +
                                    "LEFT JOIN BFEMPLOYEECATEGORY BFEMPLOYEECATEGORY ON BFEMPLOYEE.EMPLOYEECATEGORY = BFEMPLOYEECATEGORY.ID " +
                                    "WHERE 1 = 1 AND BFEMPLOYEE.CODE = :code";
                            EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
                            Query empNativeQuery = entityManager.createNativeQuery(empSql);
                            empNativeQuery.setParameter("code", empBasicInfoDTO.getCode());
                            empNativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
                            List<Map<String, Object>> empResultList = empNativeQuery.getResultList();
                            if (empResultList.size() > 1) {
                                log.error("人员数据重复，Cloud人员编号：{}，查询结果数量：{}。", empBasicInfoDTO.getCode(), empResultList.size());
                                continue;
                            }
                            if (empResultList.size() == 1) {
                                Object empId = empResultList.get(0).get("result");
                                if (empId != null) {
                                    empBasicInfoDTO.setId(empId.toString());
                                }
                            }



                            // 判断该人员是否处于兼岗状态
                            List<DecWorkConnectionEntity> workdatalist = decWorkConnectionRepository.queryByUserId(empBasicInfoDTO.getId());
                            for (int a = 0; a < workdatalist.size(); a++) {
                                if (Long.valueOf(workdatalist.get(a).getEndTime()) > System.currentTimeMillis()) {
                                    // 更新中间表
                                    decWorkConnectionRepository.updataByUserIdOrgId(empBasicInfoDTO.getOrganization(), empBasicInfoDTO.getCode());
                                    List data = rpcClientManager.queryOrgDate(workdatalist.get(a).getJgOrgId()).getParameters();
                                    empBasicInfoDTO.setOrganization(((LinkedHashMap) data.get(0)).get("ID").toString());
                                }
                            }
                            // 删除排序字段
                            empBasicInfoDTO.setDisplayOrder("");
                        }
                        // 实现数据同步 并获取错误信息 如果没有返回null
                        String syncErrorMsg = rpcClientManager.syncEmpBasicInfo(operation, mapUtil.beanToMapFromJson(empBasicInfoDTO), contextUtil);
                        // 如果错误信息不为null 说明存在错误 将错误信息放大错误信息返回中
                        if (syncErrorMsg != null) {
                            errorInfo.put(currentDisData.getDefaultFieldId(), "数据同步失败[" + syncErrorMsg + "]");
                            log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentDisData.getDefaultFieldId(), empBasicInfoDTO.getCode(), "数据同步失败[" + syncErrorMsg + "]");
                            errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), empBasicInfoDTO.toString(), "数据同步失败[" + syncErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
                        } else {
                            // 声明修改状态后的错误信息为空
                            String changeStatus = null;
                            String checkEmpGroupStatus = commonUtils.checkEmpEnableOrDisable(empBasicInfoDTO.getPersg(), empBasicInfoDTO.getPersk());
                            // 如果同步操作是新增 传过来的状态是停用 那需要单独调用一下停用接口
                            if ("add".equals(operation) && "0".equals(checkEmpGroupStatus)) {
                                changeStatus = rpcClientManager.disableOrEnableEmp("disable", empBasicInfoDTO.getId(), contextUtil);
                            }
                            // 如果当前数据状态是启用并且传输过来数据是停用 调用停用接口
                            if ("enable".equals(statusOperation) && "0".equals(checkEmpGroupStatus)) {
                                changeStatus = rpcClientManager.disableOrEnableEmp("disable", empBasicInfoDTO.getId(), contextUtil);
                            }
                            // 如果当前数据状态是停用并且传输过来数据是启用 调用启用接口
                            if ("disable".equals(statusOperation) && "1".equals(checkEmpGroupStatus)) {
                                changeStatus = rpcClientManager.disableOrEnableEmp("enable", empBasicInfoDTO.getId(), contextUtil);
                            }
                            // 如果错误信息为空 赋值错误信息并返回
                            if (changeStatus != null) {
                                errorInfo.put(currentDisData.getDefaultFieldId(), "数据启停用失败[" + changeStatus + "]");
                                log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentDisData.getDefaultFieldId(), empBasicInfoDTO.getCode(), "数据启停用失败[" + changeStatus + "]");
                                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), empBasicInfoDTO.toString(), "数据启停用失败[" + changeStatus + "]", new Timestamp(System.currentTimeMillis())));
                            }
                        }
                    }
                }
                // 否则就是存在问题，按照MDM要求组装错误信息MAP键值对
                else {
                    errorInfo.put(currentDisData.getDefaultFieldId(), validErrorMsg);
                    log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentDisData.getDefaultFieldId(), currentDisData.getEmpId(), "数据校验失败[" + validErrorMsg + "]");
                    errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), "", "数据校验失败[" + validErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
                }
            } else {
                errorInfo.put(currentDisData.getDefaultFieldId(), "数据校验失败[人员组织获取失败！ " + orgData.getResult() + "]");
                log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentDisData.getDefaultFieldId(), currentDisData.getEmpId(), "数据校验失败[人员组织获取失败！ " + orgData.getResult() + "]");
                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), "", "数据校验失败[人员组织获取失败！ " + orgData.getResult() + "]", new Timestamp(System.currentTimeMillis())));
                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), "", "数据校验失败[" + validErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
            }
        }
        // 声明返回值JSON数据对象
        ResultDTO result = new ResultDTO();
        // 判断Map集合是否为空
        if (errorInfo.isEmpty()) {
            // 赋值结果标志位位S
            result.setResult(RestServiceResultEnum.S.toString());
        } else {
            // 赋值结果标志位位F
            result.setResult(RestServiceResultEnum.F.toString());
            // 赋值错误信息Map信息集合
            result.setParameters(errorInfo);
            // 错误信息存到数据库表中
            errorInfoRepository.saveAll(errorDBList);
        }
        return result;
    }

    /**
     * @param disDataStr: 同步行政人员职级接口中传入的参数对象
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO
     * @author: liuzhengjian
     * @date: 2020/10/8 11:11 上午
     * @description: 同步行政人员职级信息到Cloud服务的实现方法
     */
    @Override
    public ResultDTO syncEmpLevelInfo(DisDataStrsDTO<EmpLevelInfoDisDataStrDTO> disDataStr) {
        // 新建REST参数组织信息集合 获取参数中的Parameters
        List<EmpLevelInfoDisDataStrDTO> empLevelInfoDisDataStrDTOs = disDataStr.getParameters();
        log.error("4.MDM-IGIX-内部人员（扩展信息）:" + JSON.toJSONString(empLevelInfoDisDataStrDTOs));
        // 新建错误信息MAP集合
        Map<String, String> errorInfo = new HashMap<>(empLevelInfoDisDataStrDTOs.size());
        // 定义异常信息数据表集合
        List<ErrorInfoEntity> errorDBList = new ArrayList<>();
        // for循环校验REST接口参数 同时转换为RPC调用参数
        for (int i = 0; i < empLevelInfoDisDataStrDTOs.size(); i++) {
            // 这里因为后面频繁使用当前对象 所以此处引入变量
            EmpLevelInfoDisDataStrDTO currentDisData = empLevelInfoDisDataStrDTOs.get(i);
            // 调用REST参数校验方法 检验MDM传过来的参数是否正确 同时返回错误信息，如无错误错误信息为null
            String validErrorMsg = validateUtil.validateEmpLevelInfo(currentDisData, rpcClientManager);
            // 如果错误信息为空则说明MDM传过来的参数无问题 直接调用RPC同步接口同步数据
            if (validErrorMsg == null) {
                // 调用对象转换方法将REST对象转换为RPC参数对象
                EmpLevelInfoDTO empLevelInfoDTO = empConvert.levelInfoConvert(currentDisData);
                // 实现数据同步 并获取错误信息 如果没有返回null
                String syncErrorMsg = rpcClientManager.syncEmpBasicInfo("modify", mapUtil.beanToMapFromJson(empLevelInfoDTO), contextUtil);
                // 如果错误信息不为null 说明存在错误 将错误信息放大错误信息返回中
                if (syncErrorMsg != null) {
                    errorInfo.put(currentDisData.getDefaultFieldId(), "数据同步失败[" + syncErrorMsg + "]");
                    log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentDisData.getDefaultFieldId(), empLevelInfoDTO.getCode(), "数据同步失败[" + syncErrorMsg + "]");
                    errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), empLevelInfoDTO.toString(), "数据同步失败[" + syncErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
                }
            }
            // 否则就是存在问题，按照MDM要求组装错误信息MAP键值对
            else {
                errorInfo.put(currentDisData.getDefaultFieldId(), validErrorMsg);
                log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentDisData.getDefaultFieldId(), currentDisData.getEmpId(), "数据校验失败[" + validErrorMsg + "]");
                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), "", "数据校验失败[" + validErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
            }
        }
        // 声明返回值JSON数据对象
        ResultDTO result = new ResultDTO();
        // 判断Map集合是否为空
        if (errorInfo.isEmpty()) {
            // 赋值结果标志位位S
            result.setResult(RestServiceResultEnum.S.toString());
        } else {
            // 赋值结果标志位位F
            result.setResult(RestServiceResultEnum.F.toString());
            // 赋值错误信息Map信息集合
            result.setParameters(errorInfo);
            // 错误信息存到数据库表中
            errorInfoRepository.saveAll(errorDBList);
        }
        return result;
    }

    /**
     * @param disDataStr: rest接口接收到的数据
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO
     * @author: liuzhengjian
     * @date: 2020/10/10 2:30 下午
     * @description: 实现外部人员的信息同步
     */
    @Override
    public ResultDTO syncEmpOutsideInfo(DisDataStrsDTO<EmpOutsideInfoDisDataStrDTO> disDataStr) {
        // 新建REST参数组织信息集合 获取参数中的Parameters
        List<EmpOutsideInfoDisDataStrDTO> empOutsideInfoDisDataStrDTOs = disDataStr.getParameters();
        log.error("5.MDM-IGIX-外部人员:" + JSON.toJSONString(empOutsideInfoDisDataStrDTOs));
        // 新建错误信息MAP集合
        Map<String, String> errorInfo = new HashMap<>(empOutsideInfoDisDataStrDTOs.size());
        // 定义异常信息数据表集合
        List<ErrorInfoEntity> errorDBList = new ArrayList<>();
        // for循环校验REST接口参数 同时转换为RPC调用参数
        for (int i = 0; i < empOutsideInfoDisDataStrDTOs.size(); i++) {
            // 这里因为后面频繁使用当前对象 所以此处引入变量
            EmpOutsideInfoDisDataStrDTO currentDisData = empOutsideInfoDisDataStrDTOs.get(i);
            String validErrorMsg = validateUtil.validateEmpOutsideInfo(currentDisData, rpcClientManager, mapUtil, contextUtil);
            // 如果错误信息为空则说明MDM传过来的参数无问题 直接调用RPC同步接口同步数据
            if (validErrorMsg == null) {
                // 调用对象转换方法将REST对象转换为RPC参数对象
                EmpBasicInfoDTO empBasicInfoDTO = empConvert.outsideInfoConvert(currentDisData);
                // 获取当前组织信息的状态 是不是存在 是新增还是修改
                String operation = rpcClientManager.queryEmpBasicInfoStatus(empBasicInfoDTO.getCode());
                // 如果返回的状态以ERROR开头说明出现了错误直接返回错误信息
                if (operation.startsWith("ERROR")) {
                    errorInfo.put(currentDisData.getDefaultFieldId(), "数据查询失败[" + operation.substring(5) + "]");
                    log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentDisData.getDefaultFieldId(), empBasicInfoDTO.getCode(), "数据查询失败[" + operation.substring(5) + "]");
                    errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), empBasicInfoDTO.toString(), "数据查询失败[" + operation.substring(5) + "]", new Timestamp(System.currentTimeMillis())));
                }
                // 否则实现数据同步接口
                else {
                    // 声明启用停用操作名称为空
                    String statusOperation = "";
                    // 如果操作是以修改开头
                    if (operation.startsWith("modify")) {
                        // 把&符号后面的内容赋值到状态操作名称上
                        statusOperation = operation.split("&")[1];
                        // 把&符号前面的内容赋值到同步操作上
                        operation = operation.split("&")[0];
                    }
                    // 实现数据同步 并获取错误信息 如果没有返回null
                    String syncErrorMsg = rpcClientManager.syncEmpBasicInfo(operation, mapUtil.beanToMapFromJson(empBasicInfoDTO), contextUtil);
                    // 如果错误信息不为null 说明存在错误 将错误信息放大错误信息返回中
                    if (syncErrorMsg != null) {
                        errorInfo.put(currentDisData.getDefaultFieldId(), "数据同步失败[" + syncErrorMsg + "]");
                        log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentDisData.getDefaultFieldId(), empBasicInfoDTO.getCode(), "数据同步失败[" + syncErrorMsg + "]");
                        errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), empBasicInfoDTO.toString(), "数据同步失败[" + syncErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
                    } else {
                        // 声明修改状态后的错误信息为空
                        String changeStatus = null;
                        String defaultFieldStatus = currentDisData.getDefaultFieldStatus();
                        // 如果同步操作是新增 传过来的状态是停用 那需要单独调用一下停用接口
                        log.error("更新逻辑开始");
                        // 不需要，更新外部人员的岗位（从采购模块同步过来）
//                        UserPosOrgManager manager1 = this.rpcClassHolder.getRpcClass(UserPosOrgManager.class);
//                        UserPositionManager manager2 = this.rpcClassHolder.getRpcClass(UserPositionManager.class);
//                        //Optional<DecUserTypeToPostEntity> type = this.decUserTypeToPostRepository.findById(currentDisData.getCepUserType().split("0")[1]);
//                        log.error("更新岗位：获取" + currentDisData.getEpId() + "的系统用户ID");
//                        Bfemployeesysuser sysuserdata = this.dbsRepository.queryByBfId(currentDisData.getEpId());
//                        log.error("更新岗位" + sysuserdata.getSysuser());
//                        manager1.deleteUserAllPosAndOrg(sysuserdata.getSysuser());
//                        log.error("删除通用岗位完成");
//                        manager2.deleteByUserId(sysuserdata.getSysuser());
//                        log.error("删除组织岗位完成");
//                        // 判断是否为外部人员
//                        if (empBasicInfoDTO.getCode().startsWith("L")) {
//                            List<DecUserTypeToPostEntity> userpostinfo = rpcClientManager.queryUserPost(empBasicInfoDTO.getCode());
//                            if (userpostinfo.size() > 0) {
//                                for (int x = 0; x < userpostinfo.size(); x++) {
//                                    UserPosOrgPackage userPosOrgPackage = new UserPosOrgPackage();
//                                    List<UserPosOrg> userPosOrgs = new ArrayList<>();
//                                    UserPosOrg userPosOrg = new UserPosOrg();
//                                    userPosOrg.setUserId(sysuserdata.getSysuser());
//                                    userPosOrg.setPositionId(userpostinfo.get(x).getPositionId());
//                                    userPosOrg.setPositionCode(userpostinfo.get(x).getPositionCode());
//                                    userPosOrg.setPositionName(userpostinfo.get(x).getPositionName());
//                                    userPosOrgs.add(userPosOrg);
//                                    log.error("通用岗位赋值" + userPosOrgs);
//                                    AuditEntity auditEntity = new AuditEntity();
//                                    auditEntity.setCode(sysuserdata.getSysuser());
//                                    auditEntity.setId(sysuserdata.getSysuser());
//                                    auditEntity.setName(currentDisData.getEpUserName());
//                                    userPosOrgPackage.setOwnerEntity(auditEntity);
//                                    userPosOrgPackage.setAdding(userPosOrgs);
//                                    log.error("组织岗位赋值" + userPosOrgPackage);
//                                    manager1.modifyUserPosOrg(userPosOrgPackage);
//                                }
//                            }
//                        }
                        // 如果同步操作是新增
                        if ("add".equals(operation) && "0".equals(defaultFieldStatus)) {
                            changeStatus = rpcClientManager.disableOrEnableEmp("disable", empBasicInfoDTO.getId(), contextUtil);
                        }
                        // 如果当前数据状态是启用并且传输过来数据是停用 调用停用接口
                        if ("enable".equals(statusOperation) && "0".equals(defaultFieldStatus)) {
                            changeStatus = rpcClientManager.disableOrEnableEmp("disable", empBasicInfoDTO.getId(), contextUtil);
                        }
                        // 如果当前数据状态是停用并且传输过来数据是启用 调用启用接口
                        if ("disable".equals(statusOperation) && "1".equals(defaultFieldStatus)) {
                            changeStatus = rpcClientManager.disableOrEnableEmp("enable", empBasicInfoDTO.getId(), contextUtil);
                        }
                        // 如果错误信息为空 赋值错误信息并返回
                        if (changeStatus != null) {
                            errorInfo.put(currentDisData.getDefaultFieldId(), "数据启停用失败[" + changeStatus + "]");
                            log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentDisData.getDefaultFieldId(), empBasicInfoDTO.getCode(), "数据启停用失败[" + changeStatus + "]");
                            errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), empBasicInfoDTO.toString(), "数据启停用失败[" + changeStatus + "]", new Timestamp(System.currentTimeMillis())));
                        }
                    }
                }
            }
            // 否则就是存在问题，按照MDM要求组装错误信息MAP键值对
            else {
                errorInfo.put(currentDisData.getDefaultFieldId(), validErrorMsg);
                log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentDisData.getDefaultFieldId(), currentDisData.getEpId(), "数据校验失败[" + validErrorMsg + "]");
                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentDisData.toString(), "", "数据校验失败[" + validErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
            }
        }
        // 声明返回值JSON数据对象
        ResultDTO result = new ResultDTO();
        // 判断Map集合是否为空
        if (errorInfo.isEmpty()) {
            // 赋值结果标志位位S
            result.setResult(RestServiceResultEnum.S.toString());
        } else {
            // 赋值结果标志位位F
            result.setResult(RestServiceResultEnum.F.toString());
            // 赋值错误信息Map信息集合
            result.setParameters(errorInfo);
            // 错误信息存到数据库表中
            errorInfoRepository.saveAll(errorDBList);
        }
        return result;
    }

    private String getSingleResult(String code) {
        String sql = String.format("SELECT ID AS \"result\" FROM BFADMINORGANIZATION WHERE code = '%s'", code);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse(code);
        return o.toString();
    }


    private String getSingleResult222(String code) {
        String sql = String.format("SELECT ID AS \"result\" FROM BFMASTERORGANIZATION WHERE id = '%s'", code);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse(code);
        return o.toString();
    }

    /**
     * 独立事务：向 BFMASTERORGANIZATION 临时插入父占位数据（ID = 父级编码），供主数据同步解析父级使用。
     *
     * @param parentCodeParam 父组织编码，写入列 ID
     * @return true 表示已提交
     */
    private boolean commitTempInsertBfMasterOrganization(String parentCodeParam) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            int rows = JDBCUtils.update(conn, "INSERT INTO BFMASTERORGANIZATION (ID) VALUES (?)", parentCodeParam);
            if (rows != 1) {
                conn.rollback();
                return false;
            }
            conn.commit();
            return true;
        } catch (Exception e) {
            log.error("commitTempInsertBfMasterOrganization 失败, parentCodeParam={}", parentCodeParam, e);
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (Exception ex) {
                    log.warn("rollback 异常", ex);
                }
            }
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (Exception ex) {
                    log.warn("关闭 JDBC 连接异常", ex);
                }
            }
        }
    }

    /**
     * 独立事务：按 ID 删除 BFMASTERORGANIZATION 临时占位行。
     */
    private void commitDeleteBfMasterOrganizationById(String id) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            JDBCUtils.update(conn, "DELETE FROM BFMASTERORGANIZATION WHERE ID = ?", id);
            conn.commit();
        } catch (Exception e) {
            log.error("commitDeleteBfMasterOrganizationById 失败, id={}", id, e);
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (Exception ex) {
                    log.warn("rollback 异常", ex);
                }
            }
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (Exception ex) {
                    log.warn("关闭 JDBC 连接异常", ex);
                }
            }
        }
    }

    /**
     * @param disDataStr: rest接口接收到的数据
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO
     * @author: luodonglong  供应商 K 客户 D
     * @date:2022/01/12
     * @description: 实现往来单位的信息同步
     */
    @Override
    public ResultDTO syncPartnerInfo(DisDataStrsDTO<PartnerDisDataStrDTO> disDataStr) {
        // 新建REST参数组织信息集合 获取参数中的Parameters
        List<PartnerDisDataStrDTO> partnerDisDataStrDTOs = disDataStr.getParameters();
        log.error("1.MDM-IGIX-往来单位:" + JSON.toJSONString(partnerDisDataStrDTOs));
        // 新建错误信息MAP集合
        Map<String, String> errorInfo = new HashMap<>(partnerDisDataStrDTOs.size());
        // 定义异常信息数据表集合
        List<ErrorInfoEntity> errorDBList = new ArrayList<>();

        // for循环校验REST接口参数 同时转换为RPC调用参数
        for (int i = 0; i < partnerDisDataStrDTOs.size(); i++) {
            // 这里因为后面频繁使用当前对象 所以此处引入变量8
            PartnerDisDataStrDTO currentPartnerDisData = partnerDisDataStrDTOs.get(i);
            // 调用REST参数校验方法 检验MDM传过来的参数是否正确 同时返回错误信息，如无错误错误信息为null
            String validErrorMsg = validateUtil.validatePartnerDisData(currentPartnerDisData);
            // 如果错误信息为空则说明MDM传过来的参数无问题 直接调用RPC同步接口同步数据
            log.error("validErrorMsg 为= " + validErrorMsg);
            if (null == validErrorMsg) {
                //供应商流程
                if (org.apache.commons.lang3.StringUtils.equals("0", currentPartnerDisData.getC_PAR_CN())) {
                    //供应商流程
                    PartnerDTO partnerDTO = PartnerConvert.restParamConvertRpcParam(currentPartnerDisData);
                    //地址子表
                    PartnerAddressDTO partnerAddressDTO = PartnerConvert.restParamConvertPartnerAddressDTO(currentPartnerDisData);
                    //银行账号子表
                    //PartnerBankAccountsDTO partnerBankAccountsDTO = PartnerConvert.restParamConvertPartnerBankAccountsDTO(currentPartnerDisData);
                    // 获取当前往来单位的状态 是不是存在 是新增还是修改   C_PAR_ERPSUPCODE
                    String code = org.apache.commons.lang3.StringUtils.EMPTY;
                    // 供应商
                    String gys = currentPartnerDisData.getC_PAR_ERPSUPCODE();
                    // 判断是 供应商：KOO 开始
                    code = PartnerConvert.codeCover(gys, currentPartnerDisData.getC_PAR_CN(), "K");
                    String partnerid = rpcClientManager.queryPartnerID(code);
                    if (org.apache.commons.lang3.StringUtils.isBlank(partnerid)) {
                        code = currentPartnerDisData.getC_PAR_ID();
                        partnerid = rpcClientManager.queryPartnerID(code);
                    }
                    // 如果返回的状态以ERROR开头说明出现了错误直接返回错误信息
                    if (partnerid.startsWith("ERROR")) {
                        errorInfo.put(currentPartnerDisData.getDefaultFieldId(), "数据查询失败[" + partnerid.substring(5) + "]");
                        log.error("2.MDM数据ID：{}，Cloud组织机构代码：{}，错误信息：{}。", currentPartnerDisData.getDefaultFieldId(), partnerDTO.getCode(), "数据查询失败[" + partnerid.substring(5) + "]");
                        errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentPartnerDisData.toString(), partnerDTO.toString(), "数据查询失败[" + partnerid.substring(5) + "]", new Timestamp(System.currentTimeMillis())));
                    } else {
                        // 否则实现数据同步接口
                        String operation = "add";
                        // 如果操作是以修改开头 空组织范围修正
                        if (partnerid != "") {
                            //PartnerConvert.checkDomain(partnerDTO);
                            operation = "modify";
                            // 往来单位id
                            partnerDTO.setId(partnerid);
                            partnerAddressDTO.setPartnerid(partnerid);
                        }
                        // 实现数据同步 并获取错误信息 如果没有返回null
                        String syncErrorMsg = rpcClientManager.syncPartnerInfo(operation, mapUtil.beanToMapFromJson(partnerDTO), partnerAddressDTO, contextUtil);
                        // 如果错误信息不为null 说明存在错误 将错误信息放大错误信息返回中
                        if (syncErrorMsg != null) {
                            errorInfo.put(currentPartnerDisData.getDefaultFieldId(), "数据同步失败[" + syncErrorMsg + "]");
                            log.error("3.MDM数据ID：{}，Cloud往来单位供应商代码：{}，错误信息：{}。", currentPartnerDisData.getDefaultFieldId(), partnerDTO.getCode(), "数据同步失败[" + syncErrorMsg + "]");
                            errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentPartnerDisData.toString(), partnerDTO.toString(), "数据同步失败[" + syncErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
                        }
                        // 删除空组织范围
                        if (partnerid != "") {
                            delNullDomain(partnerid, errorDBList, errorInfo, currentPartnerDisData, partnerDTO);
                        }

                        //启用，停用逻辑追加
                        String enableStateOperation = null;
                        if(partnerDTO.getStateIsenable()!= null &&
                                !partnerDTO.getStateIsenable().equals("0")){
                            enableStateOperation = "enable";
                        }else {
                            enableStateOperation = "disable";
                        }
                        String syncEnableStateErrorMsg = rpcClientManager.syncPartnerInfo(enableStateOperation, mapUtil.beanToMapFromJson(partnerDTO), partnerAddressDTO, contextUtil);
                        log.error("供应商流程--启用，停用逻辑结果-->" + syncEnableStateErrorMsg);
                    }
                }
                //客户流程
                if (org.apache.commons.lang3.StringUtils.equals("0", currentPartnerDisData.getC_PAR_SN())) {
                    // 客户
                    String kh = currentPartnerDisData.getC_PAR_ERPCUSCODE();
                    if (org.apache.commons.lang3.StringUtils.isBlank(kh) ||
                            org.apache.commons.lang3.StringUtils.equals("", kh)) {
                        // 暂不处理没有erp编码的客户数据
                    } else {
                        //客户
                        PartnerDTO partnerDTO = PartnerConvert.restParamConvertRpcParamKh(currentPartnerDisData);
                        //地址子表
                        PartnerAddressDTO partnerAddressDTO = PartnerConvert.restParamConvertPartnerAddressDTO(currentPartnerDisData);
                        //银行账号子表
                        //PartnerBankAccountsDTO partnerBankAccountsDTO = PartnerConvert.restParamConvertPartnerBankAccountsDTO(currentPartnerDisData);
                        // 获取当前往来单位的状态 是不是存在 是新增还是修改   C_PAR_ERPSUPCODE
                        String code = org.apache.commons.lang3.StringUtils.EMPTY;
                        // 判断是 供应商：KOO 开始
                        code = PartnerConvert.codeCover(kh, currentPartnerDisData.getC_PAR_SN(), "D"); // D001231231
                        String partnerid = rpcClientManager.queryPartnerID(code); // ""
                        // 如果没有找到D码，则新增 不适用P码数据的更新
//                        if (org.apache.commons.lang3.StringUtils.isBlank(partnerid)) {
//                            code = currentPartnerDisData.getC_PAR_ID();
//                            partnerid = rpcClientManager.queryPartnerID(code);
//                        }
                        // 如果返回的状态以ERROR开头说明出现了错误直接返回错误信息
                        if (partnerid.startsWith("ERROR")) {
                            errorInfo.put(currentPartnerDisData.getDefaultFieldId(), "数据查询失败[" + partnerid.substring(5) + "]");
                            log.error("2.MDM数据ID：{}，Cloud组织机构代码：{}，错误信息：{}。", currentPartnerDisData.getDefaultFieldId(), partnerDTO.getCode(), "数据查询失败[" + partnerid.substring(5) + "]");
                            errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentPartnerDisData.toString(), partnerDTO.toString(), "数据查询失败[" + partnerid.substring(5) + "]", new Timestamp(System.currentTimeMillis())));
                        } else {
                            // 否则实现数据同步接口
                            String operation = "add";
                            // 如果操作是以修改开头
                            if (partnerid != "") {
                                operation = "modify";
                                // 往来单位id
                                partnerDTO.setId(partnerid);
                                partnerAddressDTO.setPartnerid(partnerid);
                                //partnerBankAccountsDTO.setPartnerid(partnerid);
                            }
                            // 实现数据同步 并获取错误信息 如果没有返回null
                            String syncErrorMsg = rpcClientManager.syncPartnerInfo(operation, mapUtil.beanToMapFromJson(partnerDTO), partnerAddressDTO, contextUtil);
                            // 如果错误信息不为null 说明存在错误 将错误信息放大错误信息返回中
                            if (syncErrorMsg != null) {
                                errorInfo.put(currentPartnerDisData.getDefaultFieldId(), "数据同步失败[" + syncErrorMsg + "]");
                                log.error("3.MDM数据ID：{}，Cloud往来单位客户代码：{}，错误信息：{}。", currentPartnerDisData.getDefaultFieldId(), partnerDTO.getCode(), "数据同步失败[" + syncErrorMsg + "]");
                                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentPartnerDisData.toString(), partnerDTO.toString(), "数据同步失败[" + syncErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
                            }
                            // 删除空组织范围
                            if (partnerid != "") {
                                delNullDomain(partnerid, errorDBList, errorInfo, currentPartnerDisData, partnerDTO);
                            }

                            //启用，停用逻辑追加
                            String enableStateOperation = null;
                            if(partnerDTO.getStateIsenable()!= null &&
                                    !partnerDTO.getStateIsenable().equals("0")){
                                enableStateOperation = "enable";
                            }else {
                                enableStateOperation = "disable";
                            }
                            String syncEnableStateErrorMsg = rpcClientManager.syncPartnerInfo(enableStateOperation, mapUtil.beanToMapFromJson(partnerDTO), partnerAddressDTO, contextUtil);
                            log.error("客户流程--启用，停用逻辑结果-->" + syncEnableStateErrorMsg);
                        }
                    }
                }

            } else {
                // 否则就是存在问题，按照MDM要求组装错误信息MAP键值对
                errorInfo.put(currentPartnerDisData.getDefaultFieldId(), validErrorMsg);
                log.error("4.MDM数据ID：{}，往来单位代码：{}，错误信息：{}。", currentPartnerDisData.getDefaultFieldId(), currentPartnerDisData.getC_PAR_ID(), "数据校验失败[" + validErrorMsg + "]");
                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentPartnerDisData.toString(), "", "数据校验失败[" + validErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
            }
        }
        // 声明返回值JSON数据对象
        ResultDTO result = new ResultDTO();
        // 判断Map集合是否为空
        if (errorInfo.isEmpty()) {
            // 赋值结果标志位位S
            result.setResult(RestServiceResultEnum.S.toString());
        } else {
            // 赋值结果标志位位F
            result.setResult(RestServiceResultEnum.F.toString());
            // 赋值错误信息Map信息集合
            result.setParameters(errorInfo);
            // 错误信息存到数据库表中
            //errorInfoRepository.saveAll(errorDBList);
        }
        return result;
    }

    public void delNullDomain(String partnerid, List<ErrorInfoEntity> errorDBList, Map<String, String> errorInfo,
                              PartnerDisDataStrDTO currentPartnerDisData, PartnerDTO partnerDTO) {
        // 查询已有domain
        List<Map<String, Object>> allDomains = rpcClientManager.queryPartnerdomainlinks(partnerid);
        String nullDomainId = PartnerConvert.queryNullDomain();
        // 判断往来单位的组织机构内容
        if (!"".equals(nullDomainId)) {
            if (!org.apache.cxf.common.util.CollectionUtils.isEmpty(allDomains) && allDomains.size() > 1) {
                for (int x = 0; x < allDomains.size(); x++) {
                    Object o = Optional.ofNullable(allDomains.get(x).get("result")).orElse("");
                    String domainId = "" + o.toString();
                    if (nullDomainId.equals(domainId)) {
                        List<HashMap> delList = new ArrayList<HashMap>();
                        String operation = "modify";
                        HashMap nullDomainMap = new HashMap();
                        nullDomainMap.put("DOMAINID", nullDomainId);
                        delList.add(nullDomainMap);
                        Map<String, Object> syncMapData = new HashMap<>();
                        syncMapData.put("ID", partnerid);
                        syncMapData.put("DELETEDOMAINLINK", delList);
                        String syncErrorMsg = rpcClientManager.delPartnerDomain(operation, syncMapData, contextUtil);
                        if (syncErrorMsg != null) {
                            errorInfo.put(partnerDTO.getCode(), "空组织范围删除失败，" + syncErrorMsg);
                            log.error(partnerDTO.getCode(), "空组织范围删除失败，" + syncErrorMsg);
                            errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentPartnerDisData.toString(), partnerDTO.toString(), "空组织范围停用失败[" + syncErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
                            // errorDBList.add(errorInfo);
                        }
                    }

                }
            }
        }
    }

    public void delNullDomain(String partnerid, List<Map> errorDBList, Map<String, String> errorInfo) {
        // 查询已有domain
        List<Map<String, Object>> allDomains = rpcClientManager.queryPartnerdomainlinks(partnerid);
        String nullDomainId = PartnerConvert.queryNullDomain();
        // 判断往来单位的组织机构内容
        if (!"".equals(nullDomainId)) {
            if (!org.apache.cxf.common.util.CollectionUtils.isEmpty(allDomains) && allDomains.size() > 1) {
                for (int x = 0; x < allDomains.size(); x++) {
                    Object o = Optional.ofNullable(allDomains.get(x).get("result")).orElse("");
                    String domainId = "" + o.toString();
                    if (nullDomainId.equals(domainId)) {
                        List<HashMap> delList = new ArrayList<HashMap>();
                        String operation = "modify";
                        HashMap nullDomainMap = new HashMap();
                        nullDomainMap.put("DOMAINID", nullDomainId);
                        delList.add(nullDomainMap);
                        Map<String, Object> syncMapData = new HashMap<>();
                        syncMapData.put("ID", partnerid);
                        syncMapData.put("DELETEDOMAINLINK", delList);
                        String syncErrorMsg = rpcClientManager.delPartnerDomain(operation, syncMapData, contextUtil);
                        if (syncErrorMsg != null) {
                            errorInfo.put(partnerid, "空组织范围删除失败，" + syncErrorMsg);
                            log.error(partnerid, "空组织范围删除失败，" + syncErrorMsg);
                            errorDBList.add(errorInfo);
                            // errorDBList.add(errorInfo);
                        }
                    }

                }
            }
        }
    }

    @Override
    public ResultDTO syncBankAccountsInfo(DisDataStrsDTO<Map<String, Object>> mapList) {
        // 声明返回值JSON数据对象
        ResultDTO result = new ResultDTO();
        Map<String, String> errorInfo = new HashMap<>(mapList.getParameters().size());
        RpcClientManager rpcClientManager = new RpcClientManager();
        for (Map<String, Object> p : mapList.getParameters()) {
            String c_par_id = p.get("C_PAR_ID").toString();
            // 判断对应来源
            //  if(!p.containsKey("FROMSOURCE")) {
            //      errorInfo.put(c_par_id, "未找到此往来单位银行账户对应来源");
            //  } else {
            // 判断是否有对应来源信息
//                String sourceFrom = p.get("FROMSOURCE").toString();
//                if(sourceFrom.equals("CRM") || sourceFrom.equals("SRM")) {
            List<PartnerBankAccountsDTO> partnerBankAccountsDTOList = PartnerConvert.restParamConvertPartnerBankAccountsDTO(p);
            if (partnerBankAccountsDTOList != null) {
                partnerBankAccountsDTOList.forEach(partnerBankAccountsDTO -> {
                    if (null == partnerBankAccountsDTO) {
                        errorInfo.put(c_par_id, "未找到此往来单位");
                    } else {
                        String partnerBankAccountID = rpcClientManager.queryPartnerBankAccountsID(partnerBankAccountsDTO.getPartnerid(), partnerBankAccountsDTO.getAccountcode());
                        String partnerBankAccountOpration = "add";
                        if (partnerBankAccountID != "") {
                            partnerBankAccountOpration = "modify";
                            partnerBankAccountsDTO.setId(partnerBankAccountID);
                        }
                        String info = rpcClientManager.syncPartnerChildInfo("partnerbankaccounts", partnerBankAccountOpration, mapUtil.beanToMapFromJson(partnerBankAccountsDTO), contextUtil);
                        if (null != info) {
                            errorInfo.put(p.get("_ID").toString(), info);
                        }
                    }
                });
            } else {
                errorInfo.put(c_par_id, "未找到此往来单位");
            }
//                } else {
//                    // sourcefrom非srm或crm
//                    errorInfo.put(c_par_id, "此往来单位银行账户对应来源非CRM或SRM");
//                }
//            }
            // 客户逻辑
        }

        // 判断Map集合是否为空
        if (errorInfo.isEmpty()) {
            // 赋值结果标志位位S
            result.setResult(RestServiceResultEnum.S.toString());
        } else {
            // 赋值结果标志位位F
            result.setResult(RestServiceResultEnum.F.toString());
            // 赋值错误信息Map信息集合
            result.setParameters(errorInfo);
            // 错误信息存到数据库表中
            //errorInfoRepository.saveAll(errorDBList);
        }
        return result;
    }

    /**
     * @Description: 实现工作关系信息同步
     * @Param: [disDataStr]
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.ResultDTO
     * @Author: LiuXu
     * @Date: 2022/4/8
     */
    @Override
    public ResultDTO syncEmpWorkInfo(DisDataStrsDTO<EmpWorkInfoDisDataStrDTO> disDataStr) {
        // 新建REST参数组织信息集合 获取参数中的Parameters
        List<EmpWorkInfoDisDataStrDTO> empWorkInfoDisDataStrDTOS = disDataStr.getParameters();
        log.error("6.MDM-IGIX-内部人员（工作关系）:" + JSON.toJSONString(empWorkInfoDisDataStrDTOS));
        // 新建错误信息MAP集合
        Map<String, String> errorInfo = new HashMap<>(empWorkInfoDisDataStrDTOS.size());

        // for循环校验REST接口参数 同时转换为RPC调用参数
        for (int i = 0; i < empWorkInfoDisDataStrDTOS.size(); i++) {
            // 这里因为后面频繁使用当前对象 所以此处引入变量
            EmpWorkInfoDisDataStrDTO currentPartnerDisData = empWorkInfoDisDataStrDTOS.get(i);
            // 调用REST参数校验方法 检验MDM传过来的参数是否正确 同时返回错误信息，如无错误错误信息为null
            String validErrorMsg = validateUtil.validateEmpWorkInfo(currentPartnerDisData);
            // 如果错误信息为空则说明MDM传过来的参数无问题 直接调用RPC同步接口同步数据
            if (validErrorMsg == null) {
                // 调用对象转换方法将REST对象转换为RPC参数对象
                EmpBasicInfoDTO empBasicInfoDTO = new EmpBasicInfoDTO();
                empBasicInfoDTO.setId(currentPartnerDisData.getEMP_ID());
                empBasicInfoDTO.setCode(currentPartnerDisData.getEMP_ID());
                empBasicInfoDTO.setOrganization(currentPartnerDisData.getJG_ORG());
                // 获取当前组织信息的状态 是不是存在 是新增还是修改
                String operation = rpcClientManager.queryEmpBasicInfoStatus(empBasicInfoDTO.getId());

                // 如果返回的状态以ERROR开头说明出现了错误直接返回错误信息
                if (operation.startsWith("ERROR")) {
                    errorInfo.put(currentPartnerDisData.getEMP_ID(), "数据查询失败[" + operation.substring(5) + "]");
                    log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentPartnerDisData.getEMP_ID(), empBasicInfoDTO.getCode(), "数据查询失败[" + operation.substring(5) + "]");
                }
                // 否则实现数据同步接口
                else {
                    if ("add".equals(operation)) {
                        errorInfo.put(currentPartnerDisData.getEMP_ID(), "数据同步失败[" + currentPartnerDisData.getEMP_ID() + "劳动关系未同步]");
                        log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentPartnerDisData.getEMP_ID(), empBasicInfoDTO.getCode(), "数据查询失败[" + currentPartnerDisData.getEMP_ID() + "劳动关系未同步]");

                    } else {
                        String syncErrorMsg = "";
                        /**
                         * 1 启用 2 停用
                         */
                        if (!currentPartnerDisData.getSTATUS().isEmpty() && "1".equals(currentPartnerDisData.getSTATUS())) {
                            // 是否已经同步工作关系
                            List<DecWorkConnectionEntity> workdatalist = decWorkConnectionRepository.queryByUserId(empBasicInfoDTO.getId());

                            // 实现数据同步 并获取错误信息 如果没有返回null
                            syncErrorMsg = rpcClientManager.syncEmpBasicInfo("modify", mapUtil.beanToMapFromJson(empBasicInfoDTO), contextUtil);
                            // 如果错误信息不为null 说明存在错误 将错误信息放大错误信息返回中
                            if (syncErrorMsg != null) {
                                errorInfo.put(currentPartnerDisData.getEMP_ID(), "数据同步失败[" + syncErrorMsg + "]");
                                log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentPartnerDisData.getEMP_ID(), empBasicInfoDTO.getCode(), "数据同步失败[" + syncErrorMsg + "]");
                            } else {
                                // 添加跨组织报账
//                                RpcResultDTO queryState = rpcClientManager.getfsrocrossorg(empBasicInfoDTO.getOrganization(), empBasicInfoDTO.getCode());
//
//                                if ("T".equals(queryState.getResult())) {
//                                    RpcResultDTO queryList = rpcClientManager.queryOrgDate(currentPartnerDisData.getORG_ID());
//                                    List data = queryList.getParameters();
//                                    if ("T".equals(queryList.getResult())) {
//                                        ReimburseDTO reimburseDTO = new ReimburseDTO();
//                                        reimburseDTO.setMasterorganizationid(currentPartnerDisData.getORG_ID());
//                                        reimburseDTO.setAdminorganizationid(((LinkedHashMap) data.get(0)).get("OWNERID").toString());
//                                        reimburseDTO.setDepartmentid(((LinkedHashMap) data.get(0)).get("PNTHRINFOPARENTELEMENT").toString());
//                                        reimburseDTO.setEmployeeid(currentPartnerDisData.getEMP_ID());
//                                        reimburseDTO.setIfallonmasterorganization(0);
//                                        reimburseDTO.setIfallonorganization(0);
//                                        reimburseDTO.setIfallondepartment(0);
//                                        reimburseDTO.setOrgsetapplytoall(0);
//                                        reimburseDTO.setEffectivedate(Timestamp.valueOf(currentPartnerDisData.getAC_DATE()));
//                                        reimburseDTO.setExpirationdate(Timestamp.valueOf(currentPartnerDisData.getF_DATE()));
//                                        rpcClientManager.saveFSROCrossOrg(reimburseDTO);
//                                    } else {
//                                        errorInfo.put(currentPartnerDisData.getEMP_ID(), "数据同步失败[" + queryList + "]");
//                                        log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentPartnerDisData.getEMP_ID(), empBasicInfoDTO.getCode(), "数据同步失败[" + queryList + "]");
//                                        errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentPartnerDisData.toString(), empBasicInfoDTO.toString(), "数据同步失败[" + queryList + "]", new Timestamp(System.currentTimeMillis())));
//                                    }
//
//                                } else {
//                                    errorInfo.put(currentPartnerDisData.getEMP_ID(), "数据同步失败[" + queryState.getResult() + "]");
//                                    log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentPartnerDisData.getEMP_ID(), empBasicInfoDTO.getCode(), "数据同步失败[" + queryState.getResult() + "]");
//                                    errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentPartnerDisData.toString(), empBasicInfoDTO.toString(), "数据同步失败[" + queryState.getResult() + "]", new Timestamp(System.currentTimeMillis())));
//                                }


                                //将数据存到表内
                                DecWorkConnectionEntity data = new DecWorkConnectionEntity();
                                data.setId(UUID.randomUUID().toString());
                                data.setOrgId(currentPartnerDisData.getORG_ID());
                                data.setJgOrgId(currentPartnerDisData.getJG_ORG());
                                data.setUserId(currentPartnerDisData.getEMP_ID());
                                data.setUserName(currentPartnerDisData.getEMP_NAME());
                                data.setType(currentPartnerDisData.getTYPE());
                                data.setStartTime(currentPartnerDisData.getAC_DATE());
                                data.setEndTime(currentPartnerDisData.getF_DATE());
                                data.setpPost(currentPartnerDisData.getP_POST());
                                Date date = new Date();
                                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                                data.setCreatTime(formatter.format(date));
                                data.setLastChangeTime(formatter.format(date));
                                data.setState("1");
                                if (workdatalist.size() > 0) {
                                    decWorkConnectionRepository.updataByUserId(currentPartnerDisData.getTYPE(),
                                            empBasicInfoDTO.getId(),
                                            currentPartnerDisData.getORG_ID(),
                                            currentPartnerDisData.getJG_ORG(),
                                            currentPartnerDisData.getAC_DATE(),
                                            currentPartnerDisData.getF_DATE(),
                                            formatter.format(date),
                                            "1");
                                } else {
                                    decWorkConnectionRepository.save(data);
                                }
                            }

                        } else {
                            //停用时，需从中间表中获取人员部门ID
                            List<DecWorkConnectionEntity> workdatalist = decWorkConnectionRepository.queryByUserId(empBasicInfoDTO.getId());
                            if (workdatalist.size() > 0) {
                                empBasicInfoDTO.setOrganization(workdatalist.get(0).getOrgId());

                                // 实现数据同步 并获取错误信息 如果没有返回null
                                syncErrorMsg = rpcClientManager.syncEmpBasicInfo("modify", mapUtil.beanToMapFromJson(empBasicInfoDTO), contextUtil);

                                // 如果错误信息不为null 说明存在错误 将错误信息放大错误信息返回中
                                if (syncErrorMsg != null) {
                                    errorInfo.put(currentPartnerDisData.getEMP_ID(), "数据同步失败[" + syncErrorMsg + "]");
                                    log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentPartnerDisData.getEMP_ID(), empBasicInfoDTO.getCode(), "数据同步失败[" + syncErrorMsg + "]");
                                } else {
                                    //将数据存到表内
                                    Date date = new Date();
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                                    decWorkConnectionRepository.updataByUserIdOrgIdJgid(currentPartnerDisData.getTYPE(),
                                            currentPartnerDisData.getEMP_ID(),
                                            currentPartnerDisData.getORG_ID(),
                                            currentPartnerDisData.getJG_ORG(),
                                            currentPartnerDisData.getAC_DATE(),
                                            currentPartnerDisData.getF_DATE(),
                                            formatter.format(date),
                                            "2");
                                }
                            } else {
                                errorInfo.put(currentPartnerDisData.getEMP_ID(), "数据同步失败[工作关系未同步，" + syncErrorMsg + "]");
                                log.error("MDM数据ID：{}，Cloud人员编号：{}，错误信息：{}。", currentPartnerDisData.getEMP_ID(), empBasicInfoDTO.getCode(), "数据同步失败[工作关系未同步，" + syncErrorMsg + "]");
                            }
                        }
                    }
                }
            }
        }
        // 声明返回值JSON数据对象
        ResultDTO result = new ResultDTO();
        // 判断Map集合是否为空
        if (errorInfo.isEmpty()) {
            // 赋值结果标志位位S
            result.setResult(RestServiceResultEnum.S.toString());
        } else {
            // 赋值结果标志位位F
            result.setResult(RestServiceResultEnum.F.toString());
            // 赋值错误信息Map信息集合
            result.setParameters(errorInfo);
        }
        return result;
    }

    @Override
    // TODO 供应商客户补充机制 待补充
    public ResultDTO syncPartnerExtendInfo(DisDataStrsDTO<Map<String, Object>> jsonData) {
        ResultDTO resultDto = new ResultDTO();
        // 新建错误信息MAP集合
        Map<String, String> errorInfo = new HashMap();
        // 定义异常信息数据表集合
        List<Map> errorDBList = new ArrayList<>();
        if (jsonData.getParameters().size() <= 0) {
            resultDto.setResult("F");
            log.error("Parameters为空");
            return resultDto;
        }
        PartnerDisDataStrRepository repository = SpringBeanUtils.getBean(PartnerDisDataStrRepository.class);
        for (Map<String, Object> map : jsonData.getParameters()) {
            if (map.get("C_KSBS") != null) {
                String C_KSBS = map.get("C_KSBS").toString();
                String _id = map.get("_ID").toString();
                String partnerCode = map.get("C_PAR_ID").toString();
                String orgCode = map.get("C_ERP_ID").toString();
                if (org.apache.commons.lang3.StringUtils.isBlank(C_KSBS)) {
                    errorInfo.put(_id, "warning请传入客户供应商扩展标识");
                    log.error(_id, "warning请传入客户供应商扩展标识");
                    errorDBList.add(errorInfo);
                } else {
                    if ("1".equals(C_KSBS)) //供应商
                    {   // 获取当前往来单位的状态 是不是存在 是新增还是修改
                        List<String> list = repository.queryKByPartnerId(partnerCode);
                        if (null != list && list.size() > 0) {
                            String partnerid = list.get(0);
                            // 如果操作是以修改开头
                            if (!"".equals(partnerid)) {
                                String domainType = rpcClientManager.queryParnterDomainTypeById(partnerid);
                                if (!"2".equals(domainType)) {
                                    errorInfo.put(_id, partnerCode + "该往来单位在Cloud系统中不存在组织范围");
                                    log.error(_id, partnerCode + "该往来单位在Cloud系统中不存在组织范围");
                                    errorDBList.add(errorInfo);
                                    continue;
                                }
                                String domainId = rpcClientManager.queryAdminOrgId(orgCode);
                                if (!"".equals(domainId)) {
                                    String isSync = rpcClientManager.queryPartnerdomainlinksById(partnerid, domainId);
                                    if ("".equals(isSync)) {
                                        Map<String, Object> syncMapData = new HashMap<>();
                                        syncMapData.put("PARTNERID", partnerid);
                                        syncMapData.put("ID", "");
                                        syncMapData.put("ISMAIN", "0");
                                        syncMapData.put("DOMAINID", domainId);
                                        String errorMsg = rpcClientManager.syncPartnerChildInfo("partnerdomainlinks", "add", syncMapData, contextUtil);
                                        if (errorMsg != null) {
                                            errorInfo.put(_id, partnerCode + errorMsg);
                                            log.error(_id, partnerCode + errorMsg);
                                            errorDBList.add(errorInfo);
                                        }
                                    }
                                } else {
                                    errorInfo.put(_id, orgCode + " : 未找到企业代码为" + orgCode + "的组织范围");
                                    log.error(_id, orgCode + " : 未找到企业代码为" + orgCode + "的组织范围");
                                    errorDBList.add(errorInfo);
                                }
                                delNullDomain(partnerid, errorDBList, errorInfo);
                            }
                        } else {
                            errorInfo.put(_id, partnerCode + "在Cloud系统中未找到对应往来单位信息");
                            log.error(_id, partnerCode + " : 在Cloud系统中未找到对应往来单位信息");
                            errorDBList.add(errorInfo);
                        }
                    } else if ("2".equals(C_KSBS)) // 客户
                    {
                        List<String> list = repository.queryDByPartnerId(partnerCode);
                        if (null != list && list.size() > 0) {
                            String partnerid = list.get(0);//
                            // 如果操作是以修改开头
                            if (!"".equals(partnerid)) {
                                String domainType = rpcClientManager.queryParnterDomainTypeById(partnerid);
                                if (!"2".equals(domainType)) {
                                    errorInfo.put(_id, partnerCode + "该往来单位在Cloud系统中不存在组织范围");
                                    log.error(_id, partnerCode + "该往来单位在Cloud系统中不存在组织范围");
                                    errorDBList.add(errorInfo);
                                    continue;
                                }
                                String domainId = rpcClientManager.queryAdminOrgId(orgCode);
                                if (!"".equals(domainId)) {
                                    String isSync = rpcClientManager.queryPartnerdomainlinksById(partnerid, domainId);
                                    if ("".equals(isSync)) {
                                        Map<String, Object> syncMapData = new HashMap<>();
                                        syncMapData.put("PARTNERID", partnerid);
                                        syncMapData.put("ID", "");
                                        syncMapData.put("ISMAIN", "0");
                                        syncMapData.put("DOMAINID", domainId);
                                        String errorMsg = rpcClientManager.syncPartnerChildInfo("partnerdomainlinks", "add", syncMapData, contextUtil);
                                        if (errorMsg != null) {
                                            errorInfo.put(_id, partnerCode + errorMsg);
                                            log.error(_id, partnerCode + errorMsg);
                                            errorDBList.add(errorInfo);
                                        }
                                    }
                                } else {
                                    errorInfo.put(_id, orgCode + " : 未找到企业代码为" + orgCode + "的组织范围");
                                    log.error(_id, orgCode + " : 未找到企业代码为" + orgCode + "的组织范围");
                                    errorDBList.add(errorInfo);
                                }
                            }
                            delNullDomain(partnerid, errorDBList, errorInfo);
                        } else {
                            errorInfo.put(_id, partnerCode + "在Cloud系统中未找到对应往来单位信息");
                            log.error(_id, partnerCode + " : 在Cloud系统中未找到对应往来单位信息");
                            errorDBList.add(errorInfo);
                        }
                    } else {
                        errorInfo.put(_id, "传入的客户供应商扩展标识无效");
                        log.error(_id, "传入的客户供应商扩展标识无效");
                        errorDBList.add(errorInfo);
                    }
                }
            } else {
                errorInfo.put("warning", "请传入客户供应商扩展标识");
                log.error("warning", "请传入客户供应商扩展标识");
                errorDBList.add(errorInfo);
            }
        }
        // 判断Map集合是否为空
        if (errorInfo.isEmpty()) {
            // 赋值结果标志位位S
            resultDto.setResult(RestServiceResultEnum.S.toString());
        } else {
            // 赋值结果标志位位F
            resultDto.setResult(RestServiceResultEnum.F.toString());
            // 赋值错误信息Map信息集合
            resultDto.setParameters(errorInfo);
        }
        return resultDto;
    }

    @Override
    public ResultDTO syncBanksInfo(DisDataStrsDTO<Map<String, Object>> jsonData) {
        ResultDTO resultDto = new ResultDTO();
        // 新建错误信息MAP集合
        Map<String, String> errorInfo = new HashMap(jsonData.getParameters().size());
        // 定义异常信息数据表集合
        List<Map> errorDBList = new ArrayList<>();
        if (jsonData.getParameters().size() <= 0) {
            resultDto.setResult("F");
            log.error("Parameters为空");
            return resultDto;
        }

        for (Map<String, Object> map : jsonData.getParameters()) {
            String operation = "";
            //联行号
            String bankIdentifier = map.get("C_B_CODE").toString();
            String bankId = rpcClientManager.queryBankidByCode(bankIdentifier);
            //银行名称
            String bankName = map.get("C_B_NAME").toString();
            //银行国家
            String bankCountry = map.get("C_B_COUNTRY").toString();
            //银行省份
            String bankProvince = StringUtils.isEmpty(map.get("C_B_PROVINCE")) ? "" : map.get("C_B_PROVINCE").toString();
            String countryid = rpcClientManager.queryCountryIdByCode(bankCountry);
            //银行城市
            String bankCity = StringUtils.isEmpty(map.get("C_B_CITY")) ? "" : map.get("C_B_CITY").toString();
            //银行地址
            String bankAdress = StringUtils.isEmpty(map.get("C_C_ADRESS")) ? "" : map.get("C_C_ADRESS").toString();
            if ("".equals(bankId)) {
                operation = "add";
                Map<String, Object> bankMap = new HashMap<>();
                bankMap.put("CODE", bankIdentifier);
                bankMap.put("NAME_CHS", bankName);
                bankMap.put("BANKTYPE", "82dd6e09-e6f1-5a21-f62f-0192cf26b49f");
                bankMap.put("BANKIDENTIFIER", bankIdentifier);
                bankMap.put("COUNTRYORREGION", countryid);
                bankMap.put("PROVINCE", bankProvince);
                bankMap.put("CITY", bankCity);
                String errorMsg = rpcClientManager.syncBank("bank", operation, bankMap, contextUtil);
                if (null != errorMsg) {
                    errorInfo.put(map.get("_ID").toString(), errorMsg);
                }
            } else {
                operation = "modify";
                Map<String, Object> bankMap = new HashMap<>();
                bankMap.put("ID", bankId);
                bankMap.put("CODE", bankIdentifier);
                bankMap.put("NAME_CHS", bankName);
                bankMap.put("BANKTYPE", "82dd6e09-e6f1-5a21-f62f-0192cf26b49f");
                bankMap.put("BANKIDENTIFIER", bankIdentifier);
                bankMap.put("COUNTRYORREGION", countryid);
                bankMap.put("PROVINCE", bankProvince);
                bankMap.put("CITY", bankCity);
                String errorMsg = rpcClientManager.syncBank("bank", operation, bankMap, contextUtil);
                if (null != errorMsg) {
                    errorInfo.put(map.get("_ID").toString(), errorMsg);
                }
            }
        }
        // 判断Map集合是否为空
        if (errorInfo.isEmpty()) {
            // 赋值结果标志位位S
            resultDto.setResult(RestServiceResultEnum.S.toString());
        } else {
            // 赋值结果标志位位F
            resultDto.setResult(RestServiceResultEnum.F.toString());
            // 赋值错误信息Map信息集合
            resultDto.setParameters(errorInfo);
        }
        return resultDto;
    }

    @Override
    public ResultDTO syncCustomTaxInfo(DisDataStrsDTO<CustomTaxInfoStrDTO> disDataStr) {
        // 新建REST参数组织信息集合 获取参数中的Parameters
        List<CustomTaxInfoStrDTO> taxDisDataStrDTOs = disDataStr.getParameters();
        log.error("1.MDM-IGIX-客户发票:" + JSON.toJSONString(taxDisDataStrDTOs));
        // 新建错误信息MAP集合
        Map<String, String> errorInfo = new HashMap<>(taxDisDataStrDTOs.size());
        // 定义异常信息数据表集合
        List<ErrorInfoEntity> errorDBList = new ArrayList<>();
        // for循环校验REST接口参数 同时转换为RPC调用参数
        for (int i = 0; i < taxDisDataStrDTOs.size(); i++) {
            // 这里因为后面频繁使用当前对象 所以此处引入变量8
            CustomTaxInfoStrDTO currentCustomTaxInfo = taxDisDataStrDTOs.get(i);
            if (currentCustomTaxInfo.getC_PAR_ID() == null || "".equals(currentCustomTaxInfo.getC_PAR_ID())) {
                errorInfo.put(currentCustomTaxInfo.getDefaultFieldId(), "P码为空[" + currentCustomTaxInfo.getC_PAR_ID() + "]");
                log.error("2.MDM数据ID：{}，P码：{}，错误信息：{}。", currentCustomTaxInfo.getDefaultFieldId(), currentCustomTaxInfo.getC_PAR_ID(), "P码为空[未找到P码]");
                errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentCustomTaxInfo.toString(), "未找到客户，P码为空", "P码为空[" + currentCustomTaxInfo.getC_PAR_ID() + "]", new Timestamp(System.currentTimeMillis())));
            } else {
                PartnerDTO partnerDTO = PartnerConvert.restTaxConvertParam(currentCustomTaxInfo);
                // 调用REST参数校验方法 检验MDM传过来的参数是否正确 同时返回错误信息，如无错误错误信息为null
                if (partnerDTO != null) {
                    // 保存 modify
                    String operation = "modify";
                    String syncErrorMsg = rpcClientManager.syncPartnerTaxInfo(operation, mapUtil.beanToMapFromJson(partnerDTO), contextUtil);
                    // 如果错误信息不为null 说明存在错误 将错误信息放大错误信息返回中
                    if (syncErrorMsg != null) {
                        errorInfo.put(currentCustomTaxInfo.getDefaultFieldId(), "数据同步失败[" + syncErrorMsg + "]");
                        log.error("3.MDM数据ID：{}，Cloud往来单位供应商代码：{}，错误信息：{}。", currentCustomTaxInfo.getDefaultFieldId(), partnerDTO.getCode(), "数据同步失败[" + syncErrorMsg + "]");
                        errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentCustomTaxInfo.toString(), partnerDTO != null ? partnerDTO.toString() : "未找到客户", "数据同步失败[" + syncErrorMsg + "]", new Timestamp(System.currentTimeMillis())));
                    }
                } else {
                    errorInfo.put(currentCustomTaxInfo.getDefaultFieldId(), "客户数据不存在[" + currentCustomTaxInfo.getC_PAR_ID() + "]");
                    log.error("2.MDM数据ID：{}，P码：{}，错误信息：{}。", currentCustomTaxInfo.getDefaultFieldId(), currentCustomTaxInfo.getC_PAR_ID(), "客户数据不存在[未找到P码对应客户]");
                    errorDBList.add(new ErrorInfoEntity(UUID.randomUUID().toString(), currentCustomTaxInfo.toString(), "未找到客户", "客户数据不存在[" + currentCustomTaxInfo.getC_PAR_ID() + "]", new Timestamp(System.currentTimeMillis())));
                }
            }
        }
        // 声明返回值JSON数据对象
        ResultDTO result = new ResultDTO();
        // 判断Map集合是否为空
        if (errorInfo.isEmpty()) {
            // 赋值结果标志位位S
            result.setResult(RestServiceResultEnum.S.toString());
        } else {
            // 赋值结果标志位位F
            result.setResult(RestServiceResultEnum.F.toString());
            // 赋值错误信息Map信息集合
            result.setParameters(errorInfo);
            // 错误信息存到数据库表中
            //errorInfoRepository.saveAll(errorDBList);
        }
        return result;
    }

    public ResultDTO syncMetailInfo(DisDataStrsDTO<CustomTaxInfoStrDTO> disDataStr) {
        ResultDTO result = new ResultDTO();

        return result;
    }
    public ResultDTO getUserCode(){
        CafSession session = CAFContext.current.getCurrentSession();
        ResultDTO result = new ResultDTO();
        result.setResult("S");
        Map<String, String> userInfo = new HashMap();
        CAFContext.current.getUserId();
        userInfo.put("userId", session.getUserId());
        userInfo.put("userName", session.getUserName());
        userInfo.put("userCode", session.getUserCode());
        result.setParameters(userInfo);
        return result;
    }
}