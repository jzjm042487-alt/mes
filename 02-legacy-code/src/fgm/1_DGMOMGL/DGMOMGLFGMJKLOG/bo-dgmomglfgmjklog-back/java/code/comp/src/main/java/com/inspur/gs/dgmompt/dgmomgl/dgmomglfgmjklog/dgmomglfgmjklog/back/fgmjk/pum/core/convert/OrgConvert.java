package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.convert;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.OrgCostCenterDisDataStrDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo.OrgDisDataStrDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.manager.RpcClientManager;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.AdminOrganizationDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.OrganizationDTO;

import java.util.List;

/**
 * @author: liuzhengjian
 * @date: 2020/9/22 11:29 上午
 * @description: 组织信息-发布Restful接口参数对象转换RPC调用参数对象
 */
public class OrgConvert {

    /**
     * 常量-组织信息判断是否存在法人的校验字符串 如果匹配到则证明当前存在法人
     */
    private static final String ORG_IS_LEGAL_PERSON_CHECK_STR = "01";

    /**
     * 常量-根组织对应的组织编号
     */
    private static final String ORG_ROOT_CODE = "G10000001";

    RpcClientManager rpcClientManager=new RpcClientManager();

    /**
     * @param restParam: rest接口参数对象
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.OrganizationDTO
     * @author: liuzhengjian
     * @date: 2020/9/22 2:23 下午
     * @description: 将rest接口参数对象转换为RPC接口参数对象 适用于组织基本信息进行转换
     */
    public OrganizationDTO restParamConvertRpcParam(OrgDisDataStrDTO restParam) {
        // 声明RPC调用参数对象
        OrganizationDTO organizationDTO = new OrganizationDTO();
        // 参数映射 这个地方除非有特殊逻辑否则不再赘述
        // REST-接口参数-组织机构代码判断是否以G开头 如果不以G开头 则增加G前缀
        String restParamOrgId = restParam.getOrgId();
        // 如果REST接口参数组织机构代码以G为开头
        if (restParamOrgId.startsWith("G")) {
            // 直接赋值
            organizationDTO.setCode(restParam.getOrgId());
            organizationDTO.setId(restParam.getOrgId());
        } else {
            // 否则增加G前缀
            organizationDTO.setCode("G" + restParam.getOrgId());
            organizationDTO.setId("G" + restParam.getOrgId());
        }
        //organizationDTO.setName(restParam.getOrgFullCname());
        //organizationDTO.setNameChs(restParam.getOrgFullCname());
        // 同步 部门全路径 至 名称
        organizationDTO.setName(restParam.getOrgDeptpath());
        organizationDTO.setNameChs(restParam.getOrgDeptpath());
        organizationDTO.setAbbreviation(restParam.getOrgSimpleCname());
        organizationDTO.setAbbreviationChs(restParam.getOrgSimpleCname());
        organizationDTO.setNameEn(restParam.getOrgFullEname());
        organizationDTO.setAbbreviationEn(restParam.getOrgSimpleEname());
        String restParamParentId = restParam.getOrgParentId();
        // 如果REST接口参数父节点ID以G开头
        if (restParamParentId.startsWith("G")) {
            // 直接赋值
            organizationDTO.setParentId(restParam.getOrgParentId());
        } else {
            // 否则增加G前缀
            organizationDTO.setParentId("G" + restParam.getOrgParentId());
        }

        // 如果当前组织code等于根组织常量的话
        if (ORG_ROOT_CODE.equals(organizationDTO.getCode())) {
            // 父节点的ID赋值为root
            organizationDTO.setParentId("root");
        }
        // 获取ERP公司代码 用于判断当前组织属于单位还是部门
        String restParamOrgErpCode = restParam.getOrgErpCode();
         //如果ERP公司代码为空的时候
        if (restParamOrgErpCode == null || restParamOrgErpCode.length() == 0) {
            // 赋值部门对应的字典值
            organizationDTO.setOrgType("Department");
        } else {
//            // 否则赋值单位对应的字典值
            organizationDTO.setOrgType("Company");
        }
        // REST接口参数-组织机构性质逻辑处理 对应 RPC接口参数中 是否法人
        String restParamOrgCate = restParam.getOrgCate();
        // 如果当前组织机构性质属于企业法人字符串中
        if (ORG_IS_LEGAL_PERSON_CHECK_STR.indexOf(restParamOrgCate) > -1) {
            // 赋值为0是
            organizationDTO.setIsLegalPerson("0");
        } else {
            // 否则赋值为1否
            organizationDTO.setIsLegalPerson("1");
        }
        // 组织机构性质
        organizationDTO.setReferId1(restParam.getOrgCate());

        // 全路径，产品扩展字段太小，后续需要使用，使用表单参数配置，扩展一个字段
        // organizationDTO.setReferId2(restParam.getOrgXzfullPath());

        // 同级排序号
        organizationDTO.setReferId3(restParam.getOrgXzseQuence());

        // 备注（带末级单位的部门全路径）
        organizationDTO.setRemark(restParam.getOrgUnitpath());

        // 返回RPC接口参数对象
        return organizationDTO;
    }

    /**
     * @param restParam: rest接口参数对象
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo.AdminOrganizationDTO
     * @author: liuzhengjian
     * @date: 2020/9/28 4:59 下午
     * @description: 将rest接口参数对象转换为RPC接口参数对象 适用于行政组织成本中心信息进行转换
     */
    public AdminOrganizationDTO restParamConvertRpcParamForCc(OrgCostCenterDisDataStrDTO restParam) {
        // 声明RPC调用参数对象
        AdminOrganizationDTO organizationDTO = new AdminOrganizationDTO();
        // 参数映射 这个地方除非有特殊逻辑否则不再赘述
        // REST-接口参数-组织机构代码判断是否以G开头 如果不以G开头 则增加G前缀
        String restParamOrgId = restParam.getOrgId();
        // 如果REST接口参数组织机构代码以G为开头
        if (restParamOrgId.startsWith("G")) {
            // 直接赋值
            organizationDTO.setCode(restParam.getOrgId());
            organizationDTO.setId(restParam.getOrgId());
        } else {
            // 否则增加G前缀
            organizationDTO.setCode("G" + restParam.getOrgId());
            organizationDTO.setId("G" + restParam.getOrgId());
        }
        organizationDTO.setName(restParam.getOrgFullCname());
        organizationDTO.setNameChs(restParam.getOrgFullCname());
        organizationDTO.setSapCc(restParam.getOrgErpCc());
        organizationDTO.setSapCcMc(restParam.getOrgErpCcName());
        // 返回RPC接口参数对象
        return organizationDTO;
    }
}
