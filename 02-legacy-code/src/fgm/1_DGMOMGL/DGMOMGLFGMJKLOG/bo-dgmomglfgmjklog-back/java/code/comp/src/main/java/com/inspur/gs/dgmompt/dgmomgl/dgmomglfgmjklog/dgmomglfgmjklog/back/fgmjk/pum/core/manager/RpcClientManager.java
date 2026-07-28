package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.manager;

import com.alibaba.fastjson.JSON;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.RpcResultDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository.BfpartneraddressRepository;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository.PartnerRepository;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.util.ContextUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.util.MapUtils;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.rpc.api.service.RpcClient;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.cxf.common.util.CollectionUtils;
import org.hibernate.SQLQuery;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.request.RequestContextHolder;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.swing.*;
import java.util.*;

/**
 * @author: liuzhengjian
 * @date: 2020/9/24 12:08 下午
 * @description: RPC调用管理类
 */
@Slf4j
public class RpcClientManager {

    /**
     * 参数-APP-行政组织
     */
    private static final String APP_ADMIN_ORGAN = "organization";

    /**
     * 参数-APP-组织机构
     */
    private static final String APP_ORGAN = "masterorganization";

    /**
     * 参数-APP-行政人员
     */
    private static final String APP_EMPLOYEE = "employee";

    /**
     * 参数-APP-往来单位
     */
    private static final String APP_PARTNER = "partner";

    /**
     * RPC客户端-SU-DF基础数据
     */
    private static final String RPC_CLIENT_SU_DF = "df";

    /**
     * RPC客户端-SU-跨组织报账功能
     */
    private static final String RPC_CLIENT_SU_RS = "RS";

    /**
     * RPC客户端-服务ID-组织位置同步功能
     */
    private static final String RPC_CLIENT_ORG_SORT_SYNC_SERVICE_ID = "com.inspur.gs.bf.df.commonservice.api.IOrganizationService.adjustMasterOrganization";


    /**
     * RPC客户端-服务ID-跨组织报账查询功能
     */
    private static final String RPC_CLIENT_REIMBURSEMENT_QUERY_SERVICE_ID = "com.inspur.gs.fssp.ro.external.api.extersecdev.FSROCrossOrganizationApi.getFSROCrossOrganization";

    /**
     * RPC客户端-服务ID-跨组织报账保存功能
     */
    private static final String RPC_CLIENT_REIMBURSEMENT_SAVE_SERVICE_ID = "com.inspur.gs.fssp.ro.external.api.extersecdev.FSROCrossOrganizationApi.saveFSROCrossOrganization";

    /**
     * RPC客户端-服务ID-数据查询功能
     */
    private static final String RPC_CLIENT_DATA_QUERY_SERVICE_ID = "com.inspur.gs.bf.df.commonservice.api.IDFDataQueryService.dataQuery";

    /**
     * RPC客户端-服务ID-组织同步功能
     */
    private static final String RPC_CLIENT_ORG_SYNC_SERVICE_ID = "com.inspur.gs.bf.df.commonservice.api.IOrganizationService.synchronous";

    /**
     * RPC客户端-服务ID-行政人员同步功能
     */
    private static final String RPC_CLIENT_EMP_SYNC_SERVICE_ID = "com.inspur.gs.bf.df.commonservice.api.IEmployeeService.synchronous";

    /**
     * RPC客户端-服务ID-往来单位同步功能
     */
    private static final String RPC_CLIENT_PARTNER_SYNC_SERVICE_ID = "com.inspur.gs.bf.df.commonservice.api.IPartnerService.synchronous";

    /**
     * RPC客户端-服务ID-往来单位子表同步功能
     */
    private static final String RPC_CLIENT_PARTNERCHILD_SYNC_SERVICE_ID = "com.inspur.gs.bf.df.commonservice.api.IPartnerService.childSynchronous";

    /**
     * RPC客户端-服务ID-银行字典同步功能
     */
    private static final String RPC_CLIENT_BANKID_SYNC_SERVICE_ID = "com.inspur.gs.bf.df.commonservice.api.IBankService.synchronous";

    private EntityManager getEntityManager() {
        EntityManager em = (EntityManager) SpringBeanUtils.getBean(EntityManager.class);
        return em;
    }

    /**
     * 自动装载RPC客户端
     */
    @Autowired
    private RpcClient client;

    /**
     * @param code: 组织编码
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/9/24 7:02 下午
     * @description: 调用查询接口 根据组织编码查询组织机构信息 根据组织信息长度返回当前组织是新增还是修改状态
     */
    public String queryMasterOrgStatus(String code) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("app", APP_ORGAN);
        realityParam.put("fieldKey", "CODE");
        realityParam.put("fieldValue", code);
        param.put("param", realityParam);
        try {
            // 调用RPC接口获取查询结果
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_DATA_QUERY_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 判断当前结果是否正确 如果错误
            if ("fail".equals(result.get("status"))) {
                // 如果错误信息是空 返回未知错误信息
                if (result.get("message") == null) {
                    return "ERROR组织状态查询失败未知错误信息";
                }
                // 否则返回正常错误信息
                else {
                    return "ERROR组织状态查询失败" + result.get("message").toString();
                }
            }
            // 如果结果正确则进入正常判断
            else {
                // 获取结果中的data属性集合 实际为查询结果数据集合
                List dataList = (List) result.get("data");
                // 判断结果数据集合长度 如果如果长度大于0 则证明当前数据是修改状态
                if (dataList.size() > 0) {
                    // 获取数据的详情
                    Map<String, Object> data = (Map) dataList.get(0);
                    // 判断当前状态字段是不是启用状态
                    if ((Boolean) data.get("ISENABLED")) {
                        // 返回修改状态且启用状态
                        return "modifymaster&enablemaster";
                    } else {
                        // 否则返回修改状态且停用状态
                        return "modifymaster&disablemaster";
                    }
                }
                // 否则就是新增状态
                else {
                    return "add";
                }
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息 组织查询的异常前加ERROR方便实现类中做处理
        catch (CAFRuntimeException e) {
            log.error("ERROR组织状态查询失败", e);
            return "ERROR组织状态查询失败" + e.getMessage();
        }
    }

    /**
     * @param code: 组织编码
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/9/28 5:17 下午
     * @description: 调用查询接口 根据组织编码查询行政机构信息 主要用于同步成本中心时的校验
     */
    public String queryAdminOrgStatus(String code) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("app", APP_ADMIN_ORGAN);
        realityParam.put("fieldKey", "CODE");
        realityParam.put("fieldValue", code);
        param.put("param", realityParam);
        try {
            // 调用RPC接口获取查询结果
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_DATA_QUERY_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 判断当前结果是否正确 如果错误
            if ("fail".equals(result.get("status"))) {
                // 如果错误信息是空 返回未知错误信息
                if (result.get("message") == null) {
                    return "ERROR组织状态查询失败未知错误信息";
                }
                // 否则返回正常错误信息
                else {
                    return "ERROR组织状态查询失败" + result.get("message").toString();
                }
            }
            // 如果结果正确则进入正常判断
            else {
                // 获取结果中的data属性集合 实际为查询结果数据集合
                List dataList = (List) result.get("data");
                // 判断结果数据集合长度 如果如果长度大于0 则证明当前数据是修改状态
                if (dataList.size() > 0) {
                    return "modify";
                }
                // 否则就是新增状态
                else {
                    return "add";
                }
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息 组织查询的异常前加ERROR方便实现类中做处理
        catch (CAFRuntimeException e) {
            log.error("ERROR组织状态查询失败", e);
            return "ERROR组织状态查询失败" + e.getMessage();
        }
    }

    /**
     * @param operation:   当前操作是新增还是修改
     * @param organMap:    实际组织数据
     * @param contextUtil: 通用上下文工具类 RPC调用需赋值上下文属性
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/9/28 5:11 下午
     * @description: 调用RPC接口实现数据同步
     */
    public String syncOrgBasicInfo(String operation, Map<String, Object> organMap, ContextUtil contextUtil) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 如果当前状态是修改
        if ("modifymaster".equals(operation)) {
            // 在传参中去掉组织层级的字段
            organMap.remove("ORGTYPE");
        }
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("operation", operation);
        realityParam.put("data", organMap);
        param.put("param", realityParam);
        // 调用RPC接口实现数据同步
        try {
            RequestContextHolder.setRequestAttributes(contextUtil.getRequestAttributes());
            // TODO 这块调用会报错 涉及到差旅云 数据会正常插入
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_ORG_SYNC_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 根据结果中的状态字段判断是不是同步错误 如果错误返回错误信息
            if ("fail".equals(result.get("status"))) {
                // 如果message字段为null 返回未知错误细腻
                if (result.get("message") == null) {
                    return "未知错误信息";
                } else {
                    // 否则返回提示错误信息
                    return result.get("message").toString();
                }
            }
            // 否则返回空
            else {
                return null;
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息
        catch (CAFRuntimeException e) {
            log.error("ERROR组织数据同步失败", e);
            return "组织数据同步失败" + e.getMessage();
        } finally {
            RequestContextHolder.resetRequestAttributes();
        }
    }

    /**
     * @param adminOrganMap: 实际行政组织数据
     * @param contextUtil:   通用上下文工具类 RPC调用需赋值上下文属性
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/9/28 5:49 下午
     * @description: 调用RPC接口实现行政数据同步 为了实现成本中心赋值 这块实现方式为调用行政组织修改方法赋值
     */
    public String syncOrgCostCenterInfo(Map<String, Object> adminOrganMap, ContextUtil contextUtil) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("operation", "modify");
        realityParam.put("data", adminOrganMap);
        param.put("param", realityParam);
        // 调用RPC接口实现数据同步
        try {
            RequestContextHolder.setRequestAttributes(contextUtil.getRequestAttributes());
            // TODO 这块调用会报错 涉及到差旅云 数据会正常插入
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_ORG_SYNC_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 根据结果中的状态字段判断是不是同步错误 如果错误返回错误信息
            if ("fail".equals(result.get("status"))) {
                // 如果message字段为null 返回未知错误细腻
                if (result.get("message") == null) {
                    return "未知错误信息";
                } else {
                    // 否则返回提示错误信息
                    return result.get("message").toString();
                }
            }
            // 否则返回空
            else {
                return null;
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息
        catch (CAFRuntimeException e) {
            log.error("ERROR组织数据同步失败", e);
            return "组织数据同步失败" + e.getMessage();
        } finally {
            RequestContextHolder.resetRequestAttributes();
        }
    }

    /**
     * @param operation:   启用停用操作的状态标识
     * @param id:          数据ID
     * @param contextUtil: 上下文工具类
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/10/10 8:51 下午
     * @description:
     */
    public String disableOrEnableMasterOrg(String operation, String id, ContextUtil contextUtil) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 数据参数 是在data下层的属性中
        HashMap<String, Object> dataParam = new HashMap<>(3);
        dataParam.put("ID", id);
        // 参数赋值 下面不再赘述
        realityParam.put("operation", operation);
        realityParam.put("data", dataParam);
        param.put("param", realityParam);
        try {
            RequestContextHolder.setRequestAttributes(contextUtil.getRequestAttributes());
            // TODO 这块调用会报错 涉及到差旅云 数据会正常插入
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_ORG_SYNC_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 根据结果中的状态字段判断是不是同步错误 如果错误返回错误信息
            if ("fail".equals(result.get("status"))) {
                // 如果message字段为null 返回未知错误细腻
                if (result.get("message") == null) {
                    return "未知错误信息";
                } else {
                    // 否则返回提示错误信息
                    return result.get("message").toString();
                }
            }
            // 否则返回空
            else {
                return null;
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息
        catch (CAFRuntimeException e) {
            log.error("ERROR组织数据同步失败", e);
            return "组织数据同步失败" + e.getMessage();
        } finally {
            RequestContextHolder.resetRequestAttributes();
        }
    }

    /**
     * @param code: 行政人员编码
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/10/10 8:58 下午
     * @description: 调用查询接口 根据行政人员编码查询行政人员信息 根据行政人员信息长度返回当前组织是新增还是修改状态 这里是为了外部人员使用的方法为了启用停用
     */
    public String queryEmpBasicInfoStatus(String code) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("app", APP_EMPLOYEE);
        realityParam.put("fieldKey", "CODE");
        realityParam.put("fieldValue", code);
        param.put("param", realityParam);
        try {
            // 调用RPC接口获取查询结果
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_DATA_QUERY_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 判断当前结果是否正确 如果错误
            if ("fail".equals(result.get("status"))) {
                // 如果错误信息是空 返回未知错误信息
                if (result.get("message") == null) {
                    return "ERROR行政人员状态查询失败未知错误信息";
                }
                // 否则返回正常错误信息
                else {
                    return "ERROR行政人员状态查询失败" + result.get("message").toString();
                }
            }
            // 如果结果正确则进入正常判断
            else {
                // 获取结果中的data属性集合 实际为查询结果数据集合
                List dataList = (List) result.get("data");
                // 判断结果数据集合长度 如果如果长度大于0 则证明当前数据是修改状态
                if (dataList.size() > 0) {
                    // 获取数据的详情
                    Map<String, Object> data = (Map) dataList.get(0);
                    // 判断当前状态字段是不是启用状态
                    if ((Boolean) data.get("ISENABLED")) {
                        // 返回修改状态且启用状态
                        return "modify&enable";
                    } else {
                        // 否则返回修改状态且停用状态
                        return "modify&disable";
                    }
                }
                // 否则就是新增状态
                else {
                    return "add";
                }
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息 组织查询的异常前加ERROR方便实现类中做处理
        catch (CAFRuntimeException e) {
            log.error("ERROR行政人员状态查询失败", e);
            return "ERROR行政人员状态查询失败" + e.getMessage();
        }
    }

    /**
     * @param operation:   操作名称
     * @param empBasicMap: 行政人员基本信息
     * @param contextUtil: 上下文工具对象
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/10/10 2:29 下午
     * @description: 实现行政人员信息同步的RPC调用
     */
    public String syncEmpBasicInfo(String operation, Map<String, Object> empBasicMap, ContextUtil contextUtil) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("operation", operation);
        realityParam.put("data", empBasicMap);
        param.put("param", realityParam);
        // 调用RPC接口实现数据同步
        try {
            RequestContextHolder.setRequestAttributes(contextUtil.getRequestAttributes());
            // TODO 这块调用会报错 涉及到差旅云 数据会正常插入
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_EMP_SYNC_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 根据结果中的状态字段判断是不是同步错误 如果错误返回错误信息
            if ("fail".equals(result.get("status"))) {
                // 如果message字段为null 返回未知错误细腻
                if (result.get("message") == null) {
                    return "未知错误信息";
                } else {
                    // 否则返回提示错误信息
                    return result.get("message").toString();
                }
            }
            // 否则返回空
            else {
                return null;
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息
        catch (CAFRuntimeException e) {
            log.error("组织数据同步失败", e);
            return "组织数据同步失败" + e.getMessage();
        } finally {
            RequestContextHolder.resetRequestAttributes();
        }
    }

    public String disableOrEnableEmp(String operation, String id, ContextUtil contextUtil) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 数据参数 是在data下层的属性中
        HashMap<String, Object> dataParam = new HashMap<>(3);
        dataParam.put("ID", id);
        // 参数赋值 下面不再赘述
        realityParam.put("operation", operation);
        realityParam.put("data", dataParam);
        param.put("param", realityParam);
        try {
            RequestContextHolder.setRequestAttributes(contextUtil.getRequestAttributes());
            // TODO 这块调用会报错 涉及到差旅云 数据会正常插入
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_EMP_SYNC_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 根据结果中的状态字段判断是不是同步错误 如果错误返回错误信息
            if ("fail".equals(result.get("status"))) {
                // 如果message字段为null 返回未知错误细腻
                if (result.get("message") == null) {
                    return "未知错误信息";
                } else {
                    // 否则返回提示错误信息
                    return result.get("message").toString();
                }
            }
            // 否则返回空
            else {
                return null;
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息
        catch (CAFRuntimeException e) {
            log.error("组织数据同步失败", e);
            return "组织数据同步失败" + e.getMessage();
        } finally {
            RequestContextHolder.resetRequestAttributes();
        }
    }

    /**
     * @param code: 往来单位编码
     * @return: java.lang.String
     * @author: luodonglong
     * @date: 2022/01/12 7:02 下午
     * @description: 调用查询接口 根据往来单位编码查询往来单位ID信息 判断是新增还是修改状态
     */
    public String queryPartnerID(String code) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("app", APP_PARTNER);
        realityParam.put("fieldKey", "CODE");
        realityParam.put("fieldValue", code);
        param.put("param", realityParam);
        try {
            // 调用RPC接口获取查询结果
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_DATA_QUERY_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 判断当前结果是否正确 如果错误
            if ("fail".equals(result.get("status"))) {
                // 如果错误信息是空 返回未知错误信息
                if (result.get("message") == null) {
                    return "ERROR往来单位查询失败未知错误信息";
                }
                // 否则返回正常错误信息
                else {
                    return "ERROR往来单位查询失败" + result.get("message").toString();
                }
            }
            // 如果结果正确则进入正常判断
            else {
                // 获取结果中的data属性集合 实际为查询结果数据集合
                List dataList = (List) result.get("data");
                // 判断结果数据集合长度 如果如果长度大于0 则证明当前数据是修改状态
                if (dataList.size() > 0) {
                    Map<String, Object> data = (Map) dataList.get(0);
                    return data.get("ID").toString();
                }
                // 否则就是新增状态
                else {
                    return "";
                }
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息 组织查询的异常前加ERROR方便实现类中做处理
        catch (CAFRuntimeException e) {
            log.error("往来单位查询失败", e);
            return "ERROR往来单位查询失败" + e.getMessage();
        }
    }

    /**
     * @param code: 往来单位分类编码
     * @return: java.lang.String
     * @author: luodonglong
     * @date: 2022/01/12 7:02 下午
     * @description: 调用查询接口(接口不好用 ， 直接从数据库查) 根据往来单位分类编码查询往来单位分类ID
     */
    public String queryPartnerTypeID(String code) {
        String sql = String.format("SELECT ID AS \"result\" FROM bfpartnertype WHERE code = '%s'", code);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse("");
        return o.toString();
    }

    /**
     * @param partnerid: 往来单位id
     * @return: java.lang.String
     * @author: luodonglong
     * @date: 2022/01/12 7:02 下午
     * @description: 根据往来单位id、查询往来单位地址ID，查询地址编码为001的
     */
    public String queryPartnerAddressID(String partnerid) {
        String sql = String.format("SELECT ID AS \"result\" FROM bfpartneraddress WHERE code = '001' and PARTNERID = '%s' ", partnerid);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse("");
        return o.toString();
    }

    /**
     * @param partnerid: 往来单位id
     * @return: java.lang.String
     * @author: luodonglong
     * @date: 2022/01/12 7:02 下午
     * @description: 根据往来单位id、账号查询银行账号子表id
     */
    public String queryPartnerBankAccountsID(String partnerid, String accountcode) {
        String sql = String.format("SELECT ID AS \"result\" FROM BFPARTNERBANKACCOUNTS WHERE PARTNERID = '%s' and  ACCOUNTCODE= '%s' ", partnerid, accountcode);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse("");
        return o.toString();
    }

    public String syncPartnerTaxInfo(String operation,
                                     Map<String, Object> partnerMap,
                                     ContextUtil contextUtil) {
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        // 扩展表单增加实字段并生成BE后，此处可以指定扩展表单ID，用来更新扩展的实字段，不需要可以为空
        realityParam.put("partnerStyleID", "36c9d2b1-3920-b69b-b66b-82e07d03330f");
        realityParam.put("operation", operation);
        realityParam.put("data", partnerMap);
        param.put("param", realityParam);
        // 调用RPC接口实现数据同步
        try {
            //RequestContextHolder.setRequestAttributes(contextUtil.getRequestAttributes());
            // TODO 这块调用会报错 涉及到差旅云 数据会正常插入
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_PARTNER_SYNC_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 根据结果中的状态字段判断是不是同步错误 如果错误返回错误信息
            if ("fail".equals(result.get("status"))) {
                // 如果message字段为null 返回未知错误细腻
                if (result.get("message") == null) {
                    return "未知错误信息";
                } else {
                    // 否则返回提示错误信息
                    return result.get("message").toString();
                }
            } else {
                //同步自定义字段
//                PartnerRepository partnerRepository = SpringBeanUtils.getBean(PartnerRepository.class);
//                PartnerCustomFiledEntity partnerCustomFiledEntity =
//                        partnerRepository.findById(result.get("inspur_id").toString()).orElse(null);
//                //partnerCustomFiledEntity.setPlaintext1(partnerMap.get("PLAINTEXT1").toString());
//                //partnerCustomFiledEntity.setPlaintext2(partnerMap.get("PLAINTEXT2").toString());
//                partnerRepository.save(partnerCustomFiledEntity);
                return null;
            }
        } catch (CAFRuntimeException e) {
            log.error("往来单位发票数据同步失败" + e.getMessage());
            return "往来单位发票数据同步失败" + e.getMessage();
        } finally {
            RequestContextHolder.resetRequestAttributes();
        }
    }

    /**
     * @param operation:   当前操作是新增还是修改
     * @param partnerMap:  往来单位数据
     * @param contextUtil: 通用上下文工具类 RPC调用需赋值上下文属性
     * @partnerAddressDTO: 地址子表数据
     * @partnerBankAccountsDTO: 银行账号子表数据
     * @return: java.lang.String
     * @author: luodonglong
     * @date: 2021/12/28 5:11 下午
     * @description: 调用RPC接口实现往来单位数据同步
     */
    public String syncPartnerInfo(String operation,
                                  Map<String, Object> partnerMap,
                                  PartnerAddressDTO partnerAddressDTO,
                                  ContextUtil contextUtil) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        // 扩展表单增加实字段并生成BE后，此处可以指定扩展表单ID，用来更新扩展的实字段，不需要可以为空
//        realityParam.put("partnerStyleID", "36c9d2b1-3920-b69b-b66b-82e07d03330f");
        realityParam.put("operation", operation);
        realityParam.put("data", partnerMap);
        param.put("param", realityParam);
        // 调用RPC接口实现数据同步
        try {
            //RequestContextHolder.setRequestAttributes(contextUtil.getRequestAttributes());
            // TODO 这块调用会报错 涉及到差旅云 数据会正常插入
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_PARTNER_SYNC_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 根据结果中的状态字段判断是不是同步错误 如果错误返回错误信息
            if ("fail".equals(result.get("status"))) {
                // 如果message字段为null 返回未知错误细腻
                if (result.get("message") == null) {
                    return "未知错误信息";
                } else {
                    // 否则返回提示错误信息
                    return result.get("message").toString();
                }
            }
            // 否则返回空
            else {

                //同步自定义字段
                PartnerRepository partnerRepository = SpringBeanUtils.getBean(PartnerRepository.class);
                ;
                PartnerCustomFiledEntity partnerCustomFiledEntity = partnerRepository.findById(result.get("inspur_id").toString()).orElse(null);
                //partnerCustomFiledEntity.setPlaintext1(partnerMap.get("PLAINTEXT1").toString());
                //partnerCustomFiledEntity.setPlaintext2(partnerMap.get("PLAINTEXT2").toString());
                partnerCustomFiledEntity.setPlaintext3(partnerMap.get("PLAINTEXT3").toString());
                partnerCustomFiledEntity.setPlaintext4(partnerMap.get("PLAINTEXT4").toString());
                partnerCustomFiledEntity.setPlaintext5(partnerMap.get("PLAINTEXT5").toString());
                partnerCustomFiledEntity.setReferid1(partnerMap.get("REFERID1").toString());

                partnerRepository.save(partnerCustomFiledEntity);

                //电子签章默认为1
                int updateENABLEESIGNRet = partnerRepository.updateENABLEESIGNById(result.get("inspur_id").toString(),"1");
                log.error("updateENABLEESIGNRet-->" + updateENABLEESIGNRet);

                MapUtils mapUtil = new MapUtils();
                //同步地址子表
                partnerAddressDTO.setPartnerid(result.get("inspur_id").toString());
                //根据往来单位id查询地址id
                String partnerAddressID = queryPartnerAddressID(result.get("inspur_id").toString());
                String partnerAddressOpration = "add";
                if (partnerAddressID != "") {
                    partnerAddressOpration = "modify";
                    partnerAddressDTO.setId(partnerAddressID);
                }

                syncPartnerChildInfo("partneraddress", partnerAddressOpration, mapUtil.beanToMapFromJson(partnerAddressDTO), contextUtil);


                //同步银行行号子表
                //partnerBankAccountsDTO.setPartnerid(result.get("inspur_id").toString());
                //String partnerBankAccountID = queryPartnerBankAccountsID(result.get("inspur_id").toString(), partnerBankAccountsDTO.getAccountcode());
                //String partnerBankAccountOpration = "add";
                //if (partnerBankAccountID != "") {
                //    partnerBankAccountOpration = "modify";
                //    partnerBankAccountsDTO.setId(partnerBankAccountID);
                //}
                //syncPartnerChildInfo("partnerbankaccounts", partnerBankAccountOpration, mapUtil.beanToMapFromJson(partnerBankAccountsDTO), contextUtil);

                return null;
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息
        catch (CAFRuntimeException e) {
            log.error("RPC调用异常" + e.getMessage());
            return "往来单位数据同步失败" + e.getMessage();
        } finally {
            RequestContextHolder.resetRequestAttributes();
        }
    }

    public String delPartnerDomain(String operation,
                                   Map<String, Object> partnerMap,
                                   ContextUtil contextUtil) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        // 扩展表单增加实字段并生成BE后，此处可以指定扩展表单ID，用来更新扩展的实字段，不需要可以为空
        realityParam.put("partnerStyleID", "36c9d2b1-3920-b69b-b66b-82e07d03330f");
        realityParam.put("operation", operation);
        realityParam.put("data", partnerMap);
        param.put("param", realityParam);
        // 调用RPC接口实现数据同步
        try {
            //RequestContextHolder.setRequestAttributes(contextUtil.getRequestAttributes());
            // TODO 这块调用会报错 涉及到差旅云 数据会正常插入
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_PARTNER_SYNC_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 根据结果中的状态字段判断是不是同步错误 如果错误返回错误信息
            if ("fail".equals(result.get("status"))) {
                // 如果message字段为null 返回未知错误细腻
                if (result.get("message") == null) {
                    return "未知错误信息";
                } else {
                    // 否则返回提示错误信息
                    return result.get("message").toString();
                }
            }
            // 否则返回空
            else {
                return null;
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息
        catch (CAFRuntimeException e) {
            log.error("RPC调用异常" + e.getMessage());
            return "往来单位数据同步失败" + e.getMessage();
        } finally {
            RequestContextHolder.resetRequestAttributes();
        }
    }

    /**
     * @param app:             当前操作的子表partneraddress/partnercontact/partnerdomainlinks/partnerbankaccounts
     * @param operation:       当前操作是新增还是修改
     * @param partnerChildMap: 往来单位子表数据
     * @param contextUtil:     通用上下文工具类 RPC调用需赋值上下文属性
     * @return: java.lang.String
     * @author: luodonglong
     * @date: 2021/12/28 5:11 下午
     * @description: 调用RPC接口实现往来单位地址数据同步
     */
    public String syncPartnerChildInfo(String app, String operation, Map<String, Object> partnerChildMap, ContextUtil contextUtil) {

        RpcClient rpcClient = SpringBeanUtils.getBean(RpcClient.class);

        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("app", app);
        realityParam.put("operation", operation);
        realityParam.put("data", partnerChildMap);
        param.put("param", realityParam);
        // 调用RPC接口实现数据同步
        try {
            RequestContextHolder.setRequestAttributes(contextUtil.getRequestAttributes());
            HashMap<String, Object> result = rpcClient.invoke(HashMap.class, RPC_CLIENT_PARTNERCHILD_SYNC_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            //更新地址子表中ADDRSTRUCT字段
            BfpartneraddressRepository bfpartneraddressRepository = SpringBeanUtils.getBean(BfpartneraddressRepository.class);
            log.error("partnerChildMap-->" + JSON.toJSONString(partnerChildMap));
            int updateResult = bfpartneraddressRepository.updateAddrstructByPartnerid((String)partnerChildMap.get("ADDRSTRUCT"),
                    (String)partnerChildMap.get("PARTNERID"));
            log.error("updateResult-->" + updateResult);
            PartnerRepository PartnerRepository = SpringBeanUtils.getBean(PartnerRepository.class);
            int udpateCount =  PartnerRepository.updateTIMESTAMP_LASTCHANGEDONById((String)partnerChildMap.get("PARTNERID"),new Date());
            log.error("udpateCount-->" + udpateCount);
            // 根据结果中的状态字段判断是不是同步错误 如果错误返回错误信息
            if ("fail".equals(result.get("status"))) {
                // 如果message字段为null 返回未知错误细腻
                if (result.get("message") == null) {
                    return "未知错误信息";
                } else {
                    // 否则返回提示错误信息
                    return result.get("message").toString();
                }
            } else {
                return null;
            }
        } catch (CAFRuntimeException e) {
            // 捕获RPC调用异常 控制台打印并返回异常信息
            log.error("RPC调用异常" + e.getMessage());
            return "往来单位子表数据同步失败" + e.getMessage();
        }
    }

    /**
     * @param code: 行政组织code
     * @return: java.lang.String
     * @author: zhangke
     * @date: 2022/06/25 13:02
     * @description: 根据行政组织code、查询组织id
     */
    public String queryOrgIdByCode(String code) {
        String sql = String.format("SELECT ID AS \"result\" FROM bfadminorganization WHERE orgtype = '9edf25d1-b991-4dde-90b9-30145422d24d' and code = '%s' ", code);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse("");
        return o.toString();
    }

    /**
     * @author: yuguanglu
     * @date: 2022/06/25 13:02
     */
    public String queryAdminOrgId(String code) {
        String sql = String.format("SELECT q.adminorgid AS \"result\" FROM BFADMINORGEXTENDEDATTR q where q.valuefordisp_chs = '%s' ", code);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        String doMainId = StringUtils.EMPTY;
        RpcClientManager rpcClientManager = new RpcClientManager();
        if (resultList.size() == 1) {
            Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse("");
            String orgId = o.toString();
            doMainId = rpcClientManager.queryDoMainId(orgId);
            return doMainId;
        } else {
            doMainId = "";
            String tree = "";
            for (Map<String, Object> map : resultList) {
                String adminOrgId = map.get("result").toString(); //  G10040361 G50234510
                String sId = queryDoMainId(adminOrgId);// domainid '' A69E10EF6BF61001E055000000000041
                if (StringUtils.isNotBlank(sId)) {
                    if (StringUtils.isBlank(doMainId)) {
                        doMainId = sId;
                    }
                    String treeInfoPath = queryTreeInfoPath(adminOrgId);
                    if (StringUtils.isNotBlank(treeInfoPath)) {
                        if ("".equals(tree)) {
                            tree = treeInfoPath;
                            doMainId = sId;
                        } else {
                            if (treeInfoPath.length() < tree.length()) {
                                tree = treeInfoPath;
                                doMainId = sId;
                            }
                        }
                    }
                }
            }
            return doMainId;
        }
    }

    /**
     * @author: yuguanglu
     * @date: 2022/06/25 13:02
     */
    public String queryDoMainId(String code) {
        String sql = String.format("select s.domainid AS \"result\" from BFDOMAINORGLINKS s where s.orgid = '%s' ", code);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse("");
        return o.toString();
    }

    public String queryTreeInfoPath(String code) {
        String sql = String.format("select s.TREEINFO_PATH AS \"result\" from BFMASTERORGANIZATION s where s.ID = '%s' ", code);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse("");
        return o.toString();
    }

    /**
     * @param partnerid: partnerid  SBDLCGJ
     * @return: java.lang.String
     * @author: zhangke
     * @date: 2022/06/25 13:02
     * @description: 根据行政组织code、查询组织id
     */
    public String queryParnterDomainTypeById(String partnerid) {
        String sql = String.format("SELECT DOMAINTYPE AS \"result\" FROM BFPARTNER WHERE  ID = '%s' ", partnerid);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse("");
        return o.toString();
    }

    /**
     * @param orgid: 行政组织id
     * @return: java.lang.String
     * @author: zhangke
     * @date: 2022/06/25 13:02
     * @description: 根据行政组织id、查询组织范围id
     */
    public String queryDomainIdByOrgId(String orgid) {
        String sql = String.format("SELECT domainid AS \"result\" FROM BFDOMAINORGLINKS WHERE  orgid = '%s' ", orgid);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse("");
        return o.toString();
    }

    /**
     * @param partnerid: 往来单位id
     * @return: java.lang.String
     * @author: zhangke
     * @date: 2022/06/25 13:02
     * @description: 根据行政组织id、查询组织范围id
     */
    public String queryPartnerdomainlinksById(String partnerid, String domainid) {
        String sql = String.format("SELECT 1 AS \"result\" FROM bfpartnerdomainlinks WHERE PARTNERID = '%s' and  DOMAINID= '%s' ", partnerid, domainid);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse("");
        return o.toString();
    }

    /**
     * @param partnerid: 往来单位id
     * @return: java.lang.String
     * @author: zhangke
     * @date: 2022/06/25 13:02
     * @description: 根据行政组织id、查询组织范围id
     */
    public List<Map<String, Object>> queryPartnerdomainlinks(String partnerid) {
        String sql = String.format("SELECT DOMAINID AS \"result\" ,ID  FROM bfpartnerdomainlinks WHERE PARTNERID = '%s' AND DOMAINISENABLED = '1' ", partnerid);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        return resultList;
    }

    /**
     * @param P_Code: P码
     * @return: java.lang.String
     * @author: zhangke
     * @date: 2022/06/25 13:02
     * @description: 根据行政组织id、查询组织范围id
     */
    public List<Map<String, Object>> queryKhByPCode(String P_Code) {
        String sql = String.format("SELECT ID  FROM bfpartner WHERE REFERID1 = '%s' AND DOMAINISENABLED = '1' ", P_Code);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        return resultList;
    }

    /**
     * @param code: 联行号
     * @return: java.lang.String
     * @author: zhangke
     * @date: 2022/06/25 13:02
     * @description: 根据银行编号查找银行ID
     */
    public String queryBankidByCode(String code) {
        String sql = String.format("SELECT ID AS \"result\" FROM BFBANK WHERE CODE = '%s' ", code);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse("");
        return o.toString();
    }

    /**
     * @param code: 国级编码
     * @return: java.lang.String
     * @author: zhangke
     * @date: 2022/06/25 13:02
     * @description: 根据国家编码查找国级ID
     */
    public String queryCountryIdByCode(String code) {
        String sql = String.format("SELECT ID AS \"result\" FROM BFNATIONALANDREGIONALDICT WHERE TWOCHARCODE = '%s' ", code);
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return "";
        }
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        Object o = Optional.ofNullable(resultList.get(0).get("result")).orElse("");
        return o.toString();
    }

    /**
     * @param app:         bank
     * @param operation:   当前操作是新增还是修改
     * @param bankData:    往来单位子表数据
     * @param contextUtil: 通用上下文工具类 RPC调用需赋值上下文属性
     * @return: java.lang.String
     * @author: zhangke
     * @date: 2022/06/27 10:11
     * @description: 调用RPC接口实现银行字典数据同步
     */
    public String syncBank(String app, String operation, Map<String, Object> bankData, ContextUtil contextUtil) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("app", app);
        realityParam.put("operation", operation);
        realityParam.put("data", bankData);
        param.put("param", realityParam);
        // 调用RPC接口实现数据同步
        try {
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_BANKID_SYNC_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 根据结果中的状态字段判断是不是同步错误 如果错误返回错误信息
            if ("fail".equals(result.get("status"))) {
                // 如果message字段为null 返回未知错误细腻
                if (result.get("message") == null) {
                    return "未知错误信息";
                } else {
                    // 否则返回提示错误信息
                    return result.get("message").toString();
                }
            }
            // 否则返回空
            else {
                return null;
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息
        catch (CAFRuntimeException e) {
            log.error("RPC调用异常", e);
            return "银行字典数据同步失败" + e.getMessage();
        } finally {
            RequestContextHolder.resetRequestAttributes();
        }
    }


    /**
     * @param operation: 当前操作是新增还是修改
     * @param organMap:  实际组织数据
     * @Description: 实现组织排序和父级组织调整
     * @return: java.lang.String
     * @Author: LiuXu
     * @Date: 2022/5/18
     */
    public String syncOrgSirtInfo(String operation, String organMap) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("operation", "ToLowerLevel");
        realityParam.put("data", organMap);
        realityParam.put("target", organMap);
        param.put("param", realityParam);
        // 调用RPC接口实现数据同步
        try {
            // TODO 这块调用会报错 涉及到差旅云 数据会正常插入
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_ORG_SYNC_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 根据结果中的状态字段判断是不是同步错误 如果错误返回错误信息
            if ("fail".equals(result.get("status"))) {
                // 如果message字段为null 返回未知错误细腻
                if (result.get("message") == null) {
                    return "未知错误信息";
                } else {
                    // 否则返回提示错误信息
                    return result.get("message").toString();
                }
            }
            // 否则返回空
            else {
                return null;
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息
        catch (CAFRuntimeException e) {
            log.error("RPC调用异常", e);
            return "组织数据调整失败" + e.getMessage();
        } finally {
            RequestContextHolder.resetRequestAttributes();
        }
    }


    /**
     * @Description: 获取组织信息
     * @Param: [code]
     * @return: java.util.List
     * @Author: LiuXu
     * @Date: 2022/4/13
     */
    public RpcResultDTO queryOrgDate(String code) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("app", APP_ADMIN_ORGAN);
        realityParam.put("fieldKey", "CODE");
        realityParam.put("fieldValue", code);
        param.put("param", realityParam);

        RpcResultDTO resultDTO = new RpcResultDTO();
        MapUtils mapUtil = new MapUtils();

        try {
            // 调用RPC接口获取查询结果
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_DATA_QUERY_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 判断当前结果是否正确 如果错误
            if ("fail".equals(result.get("status"))) {
                // 如果错误信息是空 返回未知错误信息
                if (result.get("message") == null) {
                    resultDTO.setResult("ERROR行政组织获取失败未知错误信息");
                    return resultDTO;
                }
                // 否则返回正常错误信息
                else {
                    resultDTO.setResult("ERROR行政组织获取失败" + result.get("message").toString());
                    return resultDTO;
                }
            }
            // 如果结果正确则进入正常判断
            else {
                // 获取结果中的data属性集合 实际为查询结果数据集合
                resultDTO.setResult("T");
                resultDTO.setParameters((List) result.get("data"));
                return resultDTO;
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息 组织查询的异常前加ERROR方便实现类中做处理
        catch (CAFRuntimeException e) {
            log.error("RPC调用异常", e);
            resultDTO.setResult("ERROR行政组织获取失败" + e.getMessage());
            return resultDTO;
        }
    }

    /**
     * @Description: 调整组织机构层级
     * @Param: [code 需要调整的组织机构ID,
     * operation 调整类型 ("FrontTarget": "目标之前" "BehindTarget": "目标之后" "ToLowerLevel": "目标下级"),
     * id 目标项目ID]
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.RpcResultDTO
     * @Author: LiuXu
     * @Date: 2023/5/11
     */
    public RpcResultDTO syncOrgSort(String code, String operation, String id) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("operation", operation);
        realityParam.put("data", code);
        realityParam.put("target", id);
        param.put("param", realityParam);

        RpcResultDTO resultDTO = new RpcResultDTO();

        try {
            // 调用RPC接口获取查询结果
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_ORG_SORT_SYNC_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 判断当前结果是否正确 如果错误
            if ("fail".equals(result.get("status"))) {
                // 如果错误信息是空 返回未知错误信息
                if (result.get("message") == null) {
                    resultDTO.setResult("ERROR组织机构调整失败！未知错误信息！");
                    return resultDTO;
                }
                // 否则返回正常错误信息
                else {
                    resultDTO.setResult("ERROR组织机构调整失败！" + result.get("message").toString());
                    return resultDTO;
                }
            }
            // 如果结果正确则进入正常判断
            else {
                resultDTO.setResult("T");
                return resultDTO;
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息 组织查询的异常前加ERROR方便实现类中做处理
        catch (CAFRuntimeException e) {
            log.error("RPC调用异常", e);
            resultDTO.setResult("ERROR组织机构调整失败！" + e.getMessage());
            return resultDTO;
        }
    }

    /**
     * @Description: 查询报账组织下是否有相关人员
     * @Param: [bzdwid] 报账组织内码
     * @return: java.util.List
     * @Author: LiuXu
     * @Date: 2022/4/23
     */
    public RpcResultDTO getfsrocrossorg(String bzdwid, String id) {
        MapUtils mapUtil = new MapUtils();
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("bzdwid", bzdwid);
        param.put("map", realityParam);

        RpcResultDTO rpcResultDTO = new RpcResultDTO();
        try {
            // 调用RPC接口获取查询结果
            ResultRet result = client.invoke(ResultRet.class, RPC_CLIENT_REIMBURSEMENT_QUERY_SERVICE_ID, RPC_CLIENT_SU_RS, param, null);
            // 判断当前结果是否正确 如果错误
            Boolean Result = result.result;
            if (!Result) {
                // 如果错误信息是空 返回未知错误信息
                if (result.getMessage() == null) {
                    rpcResultDTO.setResult("ERROR跨组织报账状态查询失败未知错误信息");
                    return rpcResultDTO;

                }
                // 否则返回正常错误信息
                else {
                    rpcResultDTO.setResult("ERROR跨组织报账状态查询失败" + result.getMessage());
                    return rpcResultDTO;
                }
            }
            // 如果结果正确则进入正常判断
            else {
                List<ReimburseDTO> values = mapUtil.castList(result.getValue(), ReimburseDTO.class);
                for (int i = 0; i < values.size(); i++) {
                    if (id.equals(values.get(i).getEmployeeid())) {
                        rpcResultDTO.setResult("T");
                    }
                }
                return rpcResultDTO;
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息 组织查询的异常前加ERROR方便实现类中做处理
        catch (CAFRuntimeException e) {
            log.error("RPC调用异常", e);
            rpcResultDTO.setResult("ERROR跨组织报账状态查询失败" + e.getMessage());
            return rpcResultDTO;
        }
    }

    /**
     * @Description: 保存跨组织报账信息
     * @Param: [reimburseDTO]
     * @return: java.lang.String
     * @Author: LiuXu
     * @Date: 2022/5/10
     */
    public String saveFSROCrossOrg(ReimburseDTO reimburseDTO) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("bzdwid", reimburseDTO.getMasterorganizationid());
        realityParam.put("saveData", reimburseDTO);
        param.put("map", realityParam);

        try {
            // 调用RPC接口获取查询结果
            ResultRet result = client.invoke(ResultRet.class, RPC_CLIENT_REIMBURSEMENT_SAVE_SERVICE_ID, RPC_CLIENT_SU_RS, param, null);
            // 判断当前结果是否正确 如果错误
            Boolean Result = result.result;
            if (!Result) {
                // 如果错误信息是空 返回未知错误信息
                if (result.getMessage() == null) {
                    return "ERROR跨组织报账保存失败未知错误信息";
                }
                // 否则返回正常错误信息
                else {
                    return "ERROR跨组织报账保存失败" + result.getMessage();
                }
            }
            // 如果结果正确则进入正常判断
            else {
                String a = "";
                // 获取结果中的data属性集合 实际为查询结果数据集合
                return "";
            }
        }

        // 捕获RPC调用异常 控制台打印并返回异常信息 组织查询的异常前加ERROR方便实现类中做处理
        catch (CAFRuntimeException e) {
            log.error("RPC调用异常", e);
            return "ERROR跨组织报账保存失败" + e.getMessage();
        }
    }


    /**
     * @Description: 查询行政人员信息
     * @Param: [code]
     * @return: java.lang.String
     * @Author: LiuXu
     * @Date: 2022/5/10
     */
    public RpcResultDTO queryEmpDate(String code) {
        // 根据RPC调用规则声明LinkedHashMap作为参数键值对集合
        LinkedHashMap<String, Object> param = new LinkedHashMap<>(3);
        // 实际传参 是被包在最外层的param属性中
        HashMap<String, Object> realityParam = new HashMap<>(3);
        // 参数赋值 下面不再赘述
        realityParam.put("app", APP_EMPLOYEE);
        realityParam.put("fieldKey", "CODE");
        realityParam.put("fieldValue", code);
        param.put("param", realityParam);

        RpcResultDTO rpcResultDTO = new RpcResultDTO();
        MapUtils mapUtils = new MapUtils();

        try {
            // 调用RPC接口获取查询结果
            HashMap<String, Object> result = client.invoke(HashMap.class, RPC_CLIENT_DATA_QUERY_SERVICE_ID, RPC_CLIENT_SU_DF, param, null);
            // 判断当前结果是否正确 如果错误
            if ("fail".equals(result.get("status"))) {
                // 如果错误信息是空 返回未知错误信息
                if (result.get("message") == null) {
                    rpcResultDTO.setResult("ERROR行政人员获取失败未知错误信息");
                    return rpcResultDTO;
                }
                // 否则返回正常错误信息
                else {
                    rpcResultDTO.setResult("ERROR行政人员获取失败" + result.get("message").toString());
                    return rpcResultDTO;
                }
            }
            // 如果结果正确则进入正常判断
            else {
                // 获取结果中的data属性集合 实际为查询结果数据集合
                rpcResultDTO.setParameters((List) result.get("data"));
                rpcResultDTO.setResult("T");
                return rpcResultDTO;
            }
        }
        // 捕获RPC调用异常 控制台打印并返回异常信息 组织查询的异常前加ERROR方便实现类中做处理
        catch (CAFRuntimeException e) {
            log.error("RPC调用异常", e);
            rpcResultDTO.setResult("ERROR行政人员获取失败" + e.getMessage());
            return rpcResultDTO;
        }
    }


    /**
     * @Description: 跟据组织code和父级code查询当前组织的上一个组织（）
     * @Param: [code 查询组织,
     * id 父级组织]
     * @return: java.lang.String
     * @Author: LiuXu
     * @Date: 2023/5/16
     */
    public String queryShortCode(String code, String id) {
        EntityManager entityManager = this.getEntityManager();
        String SQL = "SELECT short1, id AS CODE  FROM ( " +
                "SELECT ROWNUM AS short1, id FROM " +
                "( SELECT id FROM BFADMINORGANIZATION WHERE BFADMINORGANIZATION.PNTHRINFO_PARENTELEMENT = ( SELECT id FROM BFADMINORGANIZATION WHERE ID = ?2 ) ORDER BY TO_NUMBER(referid3) ) bb ) " +
                "WHERE " +
                "short1 = ( SELECT short FROM ( select * from (" +
                "SELECT ROWNUM AS short, ID FROM " +
                "( SELECT id,code FROM BFADMINORGANIZATION WHERE BFADMINORGANIZATION.PNTHRINFO_PARENTELEMENT = ( SELECT id FROM BFADMINORGANIZATION WHERE ID = ?2 ) ORDER BY TO_NUMBER(referid3) ) aa )" +
                "WHERE " +
                "ID = ?1 ) " +
                ") - 1";

        Query Query = entityManager.createNativeQuery(SQL);
        Query.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        Query.setParameter(1, code)
                .setParameter(2, id);
        List<Map> Result = Query.getResultList();
        if (org.springframework.util.CollectionUtils.isEmpty(Result)) {
            String SQL1 = "SELECT id as CODE FROM BFADMINORGANIZATION WHERE BFADMINORGANIZATION.PNTHRINFO_PARENTELEMENT = ( SELECT id FROM BFADMINORGANIZATION WHERE ID = ?1 ) ORDER BY TO_NUMBER(referid3)";
            Query Query1 = entityManager.createNativeQuery(SQL1);
            Query1.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
            Query1.setParameter(1, id);
            List<Map> Result1 = Query1.getResultList();
            if (Result1.size() > 1) {
                // 查询数据大于1，则用调整到目标之前
                return Result1.get(1).get("CODE").toString() + "#FrontTarget";
            } else if (Result1.size() == 0) {
                // 查询数据等于0，则用调整到目标之后
                return id + "#ToLowerLevel";
            } else {
                //
                return "0";
            }
        } else {
            return Result.get(0).get("CODE").toString() + "#BehindTarget";
        }
    }

    /**
     * @Description: 跟据外部人员人员code查询人员岗位
     * @Param: [code] 外部人员code
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.DecUserTypeToPostEntity
     * @Author: LiuXu
     * @Date: 2023/12/18
     */
    public List<DecUserTypeToPostEntity> queryUserPost(String code) {
        List datas = new LinkedList();

        LinkedHashMap param = new LinkedHashMap<String, Object>();
        List list = new LinkedList();
        list.add(code);
        param.put("contactUserCodes", list);//hashmap内容为所需参数
        String su = "vmsa";
        String serviceID = "com.inspur.gs.vm.manage.api.suppliercontact.rpcservice.SuppliercontactRpc.findByContactUserCode";
        RpcClient rpcClient = SpringBeanUtils.getBean(RpcClient.class);
        try {
            HashMap result = rpcClient.invoke(HashMap.class, serviceID, su, param, null);

            MapUtils mapUtils = new MapUtils();
            ResultSrm resultSrm = mapUtils.mapToObject(result, ResultSrm.class);
            if (resultSrm.success) {
                for (int i = 0; i < resultSrm.result.size(); i++) {
                    DecUserTypeToPostEntity data = new DecUserTypeToPostEntity();
                    data.setPositionCode(resultSrm.result.get(i).get("positionCode") != null ? resultSrm.result.get(i).get("positionCode").toString() : "");
                    data.setPositionId(resultSrm.result.get(i).get("positionId") != null ? resultSrm.result.get(i).get("positionId").toString() : "");
                    data.setPositionName(resultSrm.result.get(i).get("positionName") != null ? resultSrm.result.get(i).get("positionName").toString() : "");
                    datas.add(data);
                }
            }
        } catch (Exception e){
            log.error("查询人员岗位异常", e);
        }
        return datas;
    }
}
