package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.util;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.manager.RpcClientManager;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.Bfmasterorganization;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.OrganizationDTO;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.SQLQuery;
import org.hibernate.transform.Transformers;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * @author: liuzhengjian
 * @date: 2020/9/23 1:56 下午
 * @description: 数据校验工具类
 */
public class ValidateUtils {

    /**
     * 常量-REST接口参数-组织机构性质值域字符串
     */
    private  String ORG_CATE_RANGE_STRING = getParamInfo("组织机构性质值域字符串") != "" ? getParamInfo("组织机构性质值域字符串") : "01,02,03,04,05,06,07,08,99," ;

    /**
     * 常量-行政人员基本信息REST接口参数-需要校验的属性数组
     */
    private static final String[] USER_BASE_INFO_NEED_CHECK_FIELD = {"empId", "empName", "orgId", "icTyp", "empCardEno",
            "empMobileNumber", "werks", "werksTxt", "persg", "empGroup", "persk", "empSubGroup", "empExtRankLevel"};

    /**
     * 常量-行政人员基本信息REST接口参数-校验结束后对应的属性名称数组
     */
    private static final String[] USER_BASE_INFO_NEED_CHECK_FIELD_NAME = {"人员代码", "姓名", "所属组织机构代码", "证件类型代码"
            , "证件号码", "移动电话", "人事范围", "人事范围描述", "员工组代码", "员工组", "员工子组代码", "员工子组", "员工职级"};

    /**
     * 常量-行政人员基本信息REST接口参数-校验证件类型代码值域
     */
    private  String USER_BASE_INFO_ICTYPE_RANGE_STRING = getParamInfo("校验证件类型代码值域") != "" ? getParamInfo("校验证件类型代码值域") : "111,112,113,114,115,116,117,118,119,121,123,125" +
            ",127,129,131,133,151,153,154,157,159,161,163,191,211,212,213,214,215,216,217,218,219,221,223,225,227,229" +
            ",231,233,240,241,291,311,313,315,317,319,321,323,325,327,329,331,333,335,336,337,339,341,343,345,347,349" +
            ",350,353,355,357,359,361,363,391,411,412,413,414,415,416,417,418,419,420,421,511,512,513,515,516,517,518" +
            ",552,553,554,555,556,557,558,620,621,631,633,634,635,636,637,638,639,640,641,642,643,644,647,650,711,721" +
            ",722,723,724,725,726,727,728,729,730,731,732,733,734,735,736,737,738,739,740,741,742,743,744,745,746,747" +
            ",748,761,765,771,781,791,792,811,812,813,821,822,990,";

    /**
     * 常量-行政人员基本信息REST接口参数-校验性别代码值域
     */
    private  String USER_BASE_INFO_GESCH_RANGE_STRING = getParamInfo("校验性别代码值域") != "" ? getParamInfo("校验性别代码值域") : "0,1,2,9,";

    /**
     * 常量-行政人员基本信息REST接口参数-校验员工组代码值域
     */
    private  String USER_BASE_INFO_PERSG_RANGE_STRING = getParamInfo("校验员工组代码值域") != "" ? getParamInfo("校验员工组代码值域") : "1,2,3,4,5,6,7,8,9,";

    /**
     * 常量-行政人员基本信息REST接口参数-校验员工子组代码值域
     */
    private  String USER_BASE_INFO_PERSK_RANGE_STRING = getParamInfo("校验员工子组代码值域") != "" ? getParamInfo("校验员工子组代码值域") : "10,14,19,1A,1B,1C,1D,21,22,23,24,25,26,27,28,29," +
            "2A,2B,2C,2D,2E,2F,31,32,33,34,35,39,41,42,43,44,45,51,52,53,54,55,56,57,58,59,61,62,63,64,65,71,81,82,83,85,86,89,";

    /**
     * 常量-行政人员职级信息REST接口参数-校验员工职级代码值域
     */
    private  String USER_LEVEL_INFO_EMPLOYEE_LEVEL_RANGE_STRING = getParamInfo("校验员工职级代码值域") != "" ? getParamInfo("校验员工职级代码值域") : "L1,L2,L3,L4,L5,L6,L7,L8,L98,L9,L10,L97,";

    /**
     * @param orgDisDataStrDTO: REST接口参数对象
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/9/23 2:48 下午
     * @description: 校验REST接口参数对象 这里校验为空的时候增加了空串校验
     * TODO 可能需要确认一下单位是否可以修改成部门，部门是否可以修改成单位
     */
    public String validateOrgDisData(OrgDisDataStrDTO orgDisDataStrDTO) {
        // 因后面连续使用组织机构性质字段 此处将其定义为变量
        String currentOrgCate = orgDisDataStrDTO.getOrgCate();
        // 判断组织机构代码是否为空
        if (orgDisDataStrDTO.getOrgId() == null || orgDisDataStrDTO.getOrgId().length() == 0) {
            return "数据校验失败[组织机构代码为空]";
        }
        // 校验组织机构中文全称是否为空
        else if (orgDisDataStrDTO.getOrgFullCname() == null || orgDisDataStrDTO.getOrgFullCname().length() == 0) {
            return "数据校验失败[组织机构中文全称为空]";
        }
        // 校验组织机构中文简称是否为空
        else if (orgDisDataStrDTO.getOrgSimpleCname() == null || orgDisDataStrDTO.getOrgSimpleCname().length() == 0) {
            return "数据校验失败[组织机构中文简称为空]";
        }
        // 校验上级组织机构代码是否为空
        else if (orgDisDataStrDTO.getOrgParentId() == null || orgDisDataStrDTO.getOrgParentId().length() == 0) {
            return "数据校验失败[上级组织机构代码为空]";
        }
        // 校验组织机构性质是否为空
        else if (currentOrgCate == null || currentOrgCate.length() <= 0) {
            return "数据校验失败[组织机构性质为空]";
        }
        // 校验组织机构性质的数值是否在值域中存在
        else if (ORG_CATE_RANGE_STRING.indexOf(currentOrgCate + ",") < 0) {
            // 这个地方除非是循环体内（必须用StringBuilder） 规范中对于这种直接拼装的规范没有规定
            return "数据校验失败['" + currentOrgCate + "'在组织机构性质的值域中不存在]";
        }
        // 校验组织机构同级排序号是否为空 orgXzseQuence
        else if (orgDisDataStrDTO.getOrgXzseQuence() == null || orgDisDataStrDTO.getOrgXzseQuence().length() == 0) {
            return "数据校验失败[组织机构同级排序号为空]";
        }
        // 校验组织机构全路径是否为空 orgXzfullPath
        else if (orgDisDataStrDTO.getOrgXzfullPath() == null || orgDisDataStrDTO.getOrgXzfullPath().length() == 0) {
            return "数据校验失败[组织机构全路径为空]";
        }
        // 校验组织机构组织全路径是否为空 orgUnitpath
        else if (orgDisDataStrDTO.getOrgUnitpath() == null || orgDisDataStrDTO.getOrgUnitpath().length() == 0) {
            return "数据校验失败[组织机构组织全路径为空]";
        }
        // 校验组织机构部门全路径是否为空 orgDeptpath
        else if (orgDisDataStrDTO.getOrgDeptpath() == null || orgDisDataStrDTO.getOrgDeptpath().length() == 0) {
            return "数据校验失败[组织机构部门全路径为空]";
        }
        // 否则返回null
        else {
            return null;
        }
    }

    /**
     * @param disDataStrDTO: 接到的REST请求参数
     * @param rpcClient:     RPC调用用于校验当前数据是否存在 只有存在才能进行赋值
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/9/28 4:07 下午
     * @description: 校验MDM调用接口传的参数是否满足条件 不满足直接返回错误信息
     */
    public String validateOrgCostCenter(OrgCostCenterDisDataStrDTO disDataStrDTO, RpcClientManager rpcClient) {
        // 判断组织机构代码是否为空
        if (disDataStrDTO.getOrgId() == null || disDataStrDTO.getOrgId().length() == 0) {
            return "数据校验失败[组织机构代码为空]";
        }
        // 校验组织机构中文全称是否为空
        else if (disDataStrDTO.getOrgFullCname() == null || disDataStrDTO.getOrgFullCname().length() == 0) {
            return "数据校验失败[组织机构中文全称为空]";
        }
        // 校验成本中心是否为空
        else if (disDataStrDTO.getOrgErpCc() == null || disDataStrDTO.getOrgErpCc().length() == 0) {
            return "数据校验失败[成本中心为空]";
        }
        // 校验成本中心名称是否为空
        else if (disDataStrDTO.getOrgErpCcName() == null || disDataStrDTO.getOrgErpCcName().length() == 0) {
            return "数据校验失败[成本中心名称为空]";
        }
        // 否则进行数据是否存在判断
        else {
            String code = "";
            // REST-接口参数-组织机构代码判断是否以G开头 如果不以G开头 则增加G前缀
            String orgId = disDataStrDTO.getOrgId();
            // 如果REST接口参数组织机构代码以G为开头
            if (orgId.startsWith("G")) {
                // 直接赋值
                code = orgId;
            } else {
                // 否则增加G前缀
                code = "G" + orgId;
            }
            // 调用查询行政组织的RPC接口
            String checkResult = rpcClient.queryAdminOrgStatus(code);
            // 如果返回的状态以ERROR开头说明出现了错误直接返回错误信息
            if (checkResult.startsWith("ERROR")) {
                return "数据校验失败[" + checkResult.substring(5) + "]";
            }
            // 否则根据返回结果进行返回
            else {
                // 如果是add 说明cloud没有对应的行政组织 返回错误信息
                if ("add".equals(checkResult)) {
                    return "数据校验失败[未查询到行政组织信息]";
                }
                // 否则返回空错误信息 表示没有错误
                else {
                    return null;
                }
            }
        }
    }

    /**
     * @param disDataStrDTO: 接到的REST请求参数
     * @param reflectUtil:   反射工具类 为了简化属性的判空的代码量
     * @param rpcClient:     rpc调用工具类
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/9/29 6:37 下午
     * @description: 校验MDM调用用户基本信息接口传的参数是否满足条件 不满足直接返回错误信息
     */
    public String validateEmpBasicInfo(EmpBasicInfoDisDataStrDTO disDataStrDTO, ReflectUtils reflectUtil, RpcClientManager rpcClient) {
        try {
            // 循环遍历必填属性字符串的集合
            for (int i = 0; i < USER_BASE_INFO_NEED_CHECK_FIELD.length; i++) {
                // 获取必填属性的对应的内容
                String fieldValue = (String) reflectUtil.getGetMethod(disDataStrDTO, USER_BASE_INFO_NEED_CHECK_FIELD[i]);
                // 如果属性对应内容为空
                if (fieldValue == null || fieldValue.length() == 0) {
                    // 返回空错误
                    return "数据校验失败[" + USER_BASE_INFO_NEED_CHECK_FIELD_NAME[i] + "为空]";
                }
            }
            // 校验证件类型代码的数值是否在值域中存在
            if (USER_BASE_INFO_ICTYPE_RANGE_STRING.indexOf(disDataStrDTO.getIcTyp() + ",") < 0) {
                return "数据校验失败['" + disDataStrDTO.getIcTyp() + "'在证件类型代码的值域中不存在]";
            }
            // 校验性别代码的数值是否在值域中存在
            if (USER_BASE_INFO_GESCH_RANGE_STRING.indexOf(disDataStrDTO.getGesch() + ",") < 0) {
                return "数据校验失败['" + disDataStrDTO.getGesch() + "'在性别代码的值域中不存在]";
            }
            // 校验员工组代码的数值是否在值域中存在
            if (USER_BASE_INFO_PERSG_RANGE_STRING.indexOf(disDataStrDTO.getPersg() + ",") < 0) {
                return "数据校验失败['" + disDataStrDTO.getPersg() + "'在员工组代码的值域中不存在]";
            }
            // 校验员工子组代码的数值是否在值域中存在
            if (USER_BASE_INFO_PERSK_RANGE_STRING.indexOf(disDataStrDTO.getPersk() + ",") < 0) {
                return "数据校验失败['" + disDataStrDTO.getPersk() + "'在员工子组代码的值域中不存在]";
            }
            // 校验员工职级的数值是否在值域中存在
            if (USER_LEVEL_INFO_EMPLOYEE_LEVEL_RANGE_STRING.indexOf(disDataStrDTO.getEmpExtRankLevel() + ",") < 0) {
                return "数据校验失败['" + disDataStrDTO.getEmpExtRankLevel() + "'在员工职级的值域中不存在]";
            }
            // 处理empsort如果为空，自动赋值1000
            String empSort = disDataStrDTO.getEmpSort();
            if (empSort == null || empSort.length() == 0) {
                disDataStrDTO.setEmpSort("1000");
            }
            String orgId = disDataStrDTO.getOrgId();
            String code = "";
            // 如果REST接口参数组织机构代码以G为开头
            if (orgId.startsWith("G")) {
                // 直接赋值
                code = orgId;
            } else {
                // 否则增加G前缀
                code = "G" + orgId;
            }
            // 调用查询行政组织RPC接口 查询用户所属行政组织是否存在
            String checkEmpOrgIdStatus = rpcClient.queryAdminOrgStatus(code);
            // 如果返回值以ERROR开头 说明查询过程中出现错误 直接返回错误信息
            if (checkEmpOrgIdStatus.startsWith("ERROR")) {
                return "数据校验失败[" + checkEmpOrgIdStatus.substring(5) + "]";
            }
            // 否则根据是否为新增判断是否赋值默认组织
            else if ("add".equals(checkEmpOrgIdStatus)) {
                return "数据校验失败[员工所属组织机构" + code + "不存在]";
            }
            // 如果上面都校验没有校验住 最后返回校验通过
            return null;
        } catch (Exception e) {
            // 这里捕获的异常为反射时抛出的异常 如果有错误返回
            return "数据校验失败[出现反射异常]";
        }
    }

    /**
     * @param disDataStrDTO: 接到的REST请求参数
     * @param rpcClient:     rpc调用工具类
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/10/8 10:01 上午
     * @description: 校验MDM调用行政人员基本信息接口传的参数是否满足条件 不满足直接返回错误信息
     */
    public String validateEmpLevelInfo(EmpLevelInfoDisDataStrDTO disDataStrDTO, RpcClientManager rpcClient) {
        // 判断组织机构代码是否为空
        if (disDataStrDTO.getEmpId() == null || disDataStrDTO.getEmpId().length() == 0) {
            return "数据校验失败[人员代码为空]";
        }
        // 判断人员姓名是否为空
        if (disDataStrDTO.getEmpName() == null || disDataStrDTO.getEmpName().length() == 0) {
            return "数据校验失败[人员姓名为空]";
        }
        String empId = disDataStrDTO.getEmpId();
        String code = "";
        // 如果REST接口参数组织机构代码以G为开头
        if (empId.startsWith("U")) {
            // 直接赋值
            code = empId;
        } else {
            // 否则增加G前缀
            code = "U" + empId;
        }
        // 调用查询行政人员RPC接口 查询用户所属行政人员是否存在
        String checkEmpBasicInfoStatus = rpcClient.queryEmpBasicInfoStatus(code);
        // 如果返回值以ERROR开头 说明查询过程中出现错误 直接返回错误信息
        if (checkEmpBasicInfoStatus.startsWith("ERROR")) {
            return "数据校验失败[" + checkEmpBasicInfoStatus.substring(5) + "]";
        }
        // 否则根据是否为新增判断是否赋值默认组织
        else if ("add".equals(checkEmpBasicInfoStatus)) {
            return "数据校验失败[人员基本信息不存在]";
        }
        return null;
    }

    /**
     * @param disDataStrDTO: 接到的REST请求参数
     * @param rpcClient:     rpc调用工具类
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/10/8 11:18 上午
     * @description: 校验MDM调用外部人员基本信息接口传的参数是否满足条件 不满足直接返回错误信息
     */
    public String validateEmpOutsideInfo(EmpOutsideInfoDisDataStrDTO disDataStrDTO, RpcClientManager rpcClient, MapUtils mapUtils, ContextUtil contextUtil) {
        // 判断组织机构代码是否为空
        if (disDataStrDTO.getEpId() == null || disDataStrDTO.getEpId().length() == 0) {
            return "数据校验失败[外部人员代码为空]";
        }
        // 判断组织机构代码是否为空
        if (disDataStrDTO.getEpUserName() == null || disDataStrDTO.getEpUserName().length() == 0) {
            return "数据校验失败[外部人员姓名为空]";
        }
        // 判断组织机构代码是否为空
        if (disDataStrDTO.getEpCardType() == null || disDataStrDTO.getEpCardType().length() == 0) {
            return "数据校验失败[外部人员证件类型为空]";
        }
        // 判断组织机构代码是否为空
        if (disDataStrDTO.getEpCardEno() == null || disDataStrDTO.getEpCardEno().length() == 0) {
            return "数据校验失败[外部人员证件号码为空]";
        }
        // 判断组织机构代码是否为空
        if (disDataStrDTO.getEpMobileNumber() == null || disDataStrDTO.getEpMobileNumber().length() == 0) {
            return "数据校验失败[外部人员移动电话为空]";
        }
        // 判断组织机构代码是否为空
        if (disDataStrDTO.getEpPartner() == null || disDataStrDTO.getEpPartner().length() == 0) {
            return "数据校验失败[外部人员所属合作伙伴代码为空]";
        }
        // 校验证件类型代码的数值是否在值域中存在
        if (USER_BASE_INFO_ICTYPE_RANGE_STRING.indexOf(disDataStrDTO.getEpCardType() + ",") < 0) {
            return "数据校验失败['" + disDataStrDTO.getEpCardType() + "'在证件类型代码的值域中不存在]";
        }
        // 校验性别代码的数值是否在值域中存在
        if (USER_BASE_INFO_GESCH_RANGE_STRING.indexOf(disDataStrDTO.getEpSex() + ",") < 0) {
            return "数据校验失败['" + disDataStrDTO.getEpSex() + "'在性别代码的值域中不存在]";
        }
        String orgId = disDataStrDTO.getEpPartner();
        // 如果为新增的时候需要增加默认组织
        String[] orgInfoArr = orgId.split("_");
        // 如果MDM传输过来的所属合作伙伴按照下划线分隔后大于2
        if (orgInfoArr.length >= 2) {
            // 头部第一个作为id
            String orgCode = orgInfoArr[0];
            // 这个地方将rest接口获取到的参数 的所属合作伙伴组织编码赋值为实际的编码
            disDataStrDTO.setEpPartner(orgCode);
            // 调用查询行政组织RPC接口 查询用户所属行政组织是否存在
            String checkEmpOrgIdStatus = rpcClient.queryMasterOrgStatus(orgCode);
            // 如果返回值以ERROR开头 说明查询过程中出现错误 直接返回错误信息
            if (checkEmpOrgIdStatus.startsWith("ERROR")) {
                return "数据校验失败[" + checkEmpOrgIdStatus.substring(5) + "]";
            }
            // 否则根据是否为新增判断是否赋值默认组织
            else if ("add".equals(checkEmpOrgIdStatus)) {
                // 后面的所有数据作为名称传输
                StringBuffer orgNameBuffer = new StringBuffer("");
                for (int i = 1; i < orgInfoArr.length; i++) {
                    orgNameBuffer.append("_");
                    orgNameBuffer.append(orgInfoArr[i]);
                }
                String orgName = orgNameBuffer.toString();
                if (orgName.length() > 1) {
                    orgName = orgName.substring(1);
                }
                // 新增逻辑：根据查看组织 G92000020 下级组织（分组）最后一个组织的下级组织的个数，如果为9999，创建新的分组
                if (orgchecknum()) {
                    // 当前最新的分组的下级组织的个数小于9999
                    OrganizationDTO organizationDTO = new OrganizationDTO();
                    organizationDTO.setId(orgCode);
                    organizationDTO.setCode(orgCode);
                    organizationDTO.setNameChs(orgName);
                    organizationDTO.setName(orgName);
                    organizationDTO.setParentId(orggroupentity().getId());
                    organizationDTO.setIsLegalPerson("1");
                    organizationDTO.setOrgType("Department");
                    // 调用rpc接口返回错误信息
                    return rpcClient.syncOrgBasicInfo(checkEmpOrgIdStatus, mapUtils.beanToMapFromJson(organizationDTO), contextUtil);
                } else {
                    // 创建分组
                    OrganizationDTO orgDTO = new OrganizationDTO();
                    String groupid = "G" + (Integer.parseInt(orggroupentity().getCode().substring(1)) + 1);
                    String groupname = "合作伙伴分组" + (Integer.parseInt(orggroupentity().getNameChs().substring(6)) + 1);
                    orgDTO.setId(groupid);
                    orgDTO.setCode(groupid);
                    orgDTO.setNameChs(groupname);
                    orgDTO.setName(groupname);
                    orgDTO.setParentId("G92000020");
                    orgDTO.setIsLegalPerson("1");
                    orgDTO.setOrgType("Department");
                    // 调用rpc接口返回错误信息
                    String validErrorMsg = rpcClient.syncOrgBasicInfo(checkEmpOrgIdStatus, mapUtils.beanToMapFromJson(orgDTO), contextUtil);

                    if (validErrorMsg == null) {
                        // 创建组织
                        OrganizationDTO organizationDTO = new OrganizationDTO();
                        organizationDTO.setId(orgCode);
                        organizationDTO.setCode(orgCode);
                        organizationDTO.setNameChs(orgName);
                        organizationDTO.setName(orgName);
                        organizationDTO.setParentId(orggroupentity().getId());
                        organizationDTO.setIsLegalPerson("1");
                        organizationDTO.setOrgType("Department");
                        // 调用rpc接口返回错误信息
                        return rpcClient.syncOrgBasicInfo(checkEmpOrgIdStatus, mapUtils.beanToMapFromJson(organizationDTO), contextUtil);
                    } else {
                        return "数据校验失败[创建合作伙伴分组失败：" + validErrorMsg + "]";
                    }

                }

            }
        } else {
            return "数据校验失败[所属合作伙伴代码不规范，通过下划线无法区分编码的名称]";
        }
        // 如果上面都校验没有校验住 最后返回校验通过
        return null;
    }

    /**
     * @param partnerDisDataStrDTO: REST接口参数对象
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/9/23 2:48 下午
     * @description: 校验MDM调用往来单位接口传的参数是否满足条件 不满足直接返回错误信息
     */
    public String validatePartnerDisData(PartnerDisDataStrDTO partnerDisDataStrDTO) {
        // 判断组织机构代码是否为空
        if (partnerDisDataStrDTO.getC_PAR_ID() == null || partnerDisDataStrDTO.getC_PAR_ID().length() == 0) {
            return "数据校验失败[往来单位代码为空]";
        }
        // 校验往来单位中文全称是否为空
        else if (partnerDisDataStrDTO.getC_PAR_FULLCNAME() == null || partnerDisDataStrDTO.getC_PAR_FULLCNAME().length() == 0) {
            return "数据校验失败[组织机构中文全称为空]";
        }
//        else if (StringUtils.equals("0", partnerDisDataStrDTO.getC_PAR_SN())) {
//            return "暂不支持客户数据[往来单位类型为客户的信息暂不支持]";
//        }
        // 否则返回null
        else {
            return null;
        }
    }

    public String validateEmpWorkInfo(EmpWorkInfoDisDataStrDTO partnerDisDataStrDTO) {
        // 当前人员代码是否为空
        if (partnerDisDataStrDTO.getEMP_ID() == null || partnerDisDataStrDTO.getEMP_ID().length() == 0) {
            return "数据校验失败[当前人员代码代码为空]";
        }
        // 兼岗单位是否为空
        if (partnerDisDataStrDTO.getJG_ORG() == null || partnerDisDataStrDTO.getJG_ORG().length() == 0) {
            return "数据校验失败[兼岗单位为空]";
        }
        //
        if (partnerDisDataStrDTO.getF_DATE().isEmpty()) {
            if (Long.valueOf(partnerDisDataStrDTO.getF_DATE()) < new Date().getTime()) {
                return "数据校验失败[兼岗结束时间已到期]";
            }
        }
        return null;
    }

    /**
     * @Description: 检查合作伙伴下级分组组织个数是否小于999
     * @Param: [code]
     * @return: java.lang.String
     * @Author: LiuXu
     * @Date: 2022/8/19
     */
    private Boolean orgchecknum() {
        String sql = String.format("SELECT ID, CODE, NAME_CHS, TREEINFO_PATH FROM BFMASTERORGANIZATION WHERE PNTHRINFO_PARENTELEMENT = (SELECT ID FROM (SELECT ID FROM BFMASTERORGANIZATION WHERE PNTHRINFO_PARENTELEMENT = 'G92000020' ORDER BY TREEINFO_PATH DESC ) WHERE ROWNUM = 1) ORDER BY TREEINFO_PATH DESC");
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return true;
        }
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'

        if(resultList.size() >= 9999 || "9999".equals(resultList.get(0).get("TREEINFO_PATH").toString().substring(resultList.get(0).get("TREEINFO_PATH").toString().length() - 4))){
            return false;
        }
        return true;
    }

    private Bfmasterorganization orggroupentity() {
        Bfmasterorganization bfmasterorg = new Bfmasterorganization();
        String sql = String.format("SELECT ID, CODE, NAME_CHS FROM (SELECT * FROM BFMASTERORGANIZATION WHERE PNTHRINFO_PARENTELEMENT = 'G92000020' ORDER BY TREEINFO_PATH DESC ) WHERE ROWNUM = 1");
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return bfmasterorg;
        }
        bfmasterorg.setId(resultList.get(0).get("ID")+"");
        bfmasterorg.setCode(resultList.get(0).get("CODE")+"");
        bfmasterorg.setNameChs(resultList.get(0).get("NAME_CHS")+"");
        //SELECT ID AS "result" FROM bfaccountingorganization WHERE code = '%s'
        return bfmasterorg;
    }

    private static String getParamInfo(String data){
        String str = "";
        String sql = String.format("SELECT TXT1 FROM DECPARAMEXTEND WHERE TYPE = ?1");
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        nativeQuery.setParameter(1, data);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return str;
        } else {
            str = resultList.get(0).get("TXT1").toString();
        }
        return str;
    }

}
