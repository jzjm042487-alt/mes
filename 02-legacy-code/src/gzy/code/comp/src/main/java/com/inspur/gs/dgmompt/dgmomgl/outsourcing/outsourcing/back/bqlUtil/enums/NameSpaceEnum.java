package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.enums;

/**
 * @author guozy
 * @date 2023年10月17日 19:56
 */
public enum NameSpaceEnum {
    QC_POINT_TEMPLATE("com.inspur.gs.dgmompt.dgmomgl.qcpointtemplate.qcpointtemplate.back.QcPointTemplate", "f14083a2-4e2a-4ec6-b32c-7e052c0c1004", "质检点模板"),
    QC_POINT_TEMPLATE_DETAIL("com.inspur.gs.dgmompt.dgmomgl.qcpointtemplate.qcpointtemplate.back.QcTemplateDetail", "2b0c86c1-60a0-432a-80cd-38f798209fa5", "质检点模板详情"),
    DgMomFgmTSmethod("com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjtsfs.dgmomglfgmjcsjtsfs.back.DgMomFgmTSmethod", "c2c8ce88-484e-424f-9c18-f48e47f1529f", "探伤方式BE"),
    WeldModelingConfig("com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.WeldModelingConfig", "ecca938e-cf90-4aad-b32b-63524be6c742", "焊缝建模配置104"),
    FPIS("com.inspur.gs.dgmompt.dgmomgl.fpis.fpis.back.Fpis", "c9a4cb1a-ac37-4817-a0f7-4dd66d1a00a8", "制造标准关联"),
    FPIS_DETAIL("com.inspur.gs.dgmompt.dgmomgl.fpis.fpis.back.FpisDetail", "3319c089-1059-497e-95d8-36969a674965", "制造标准-工序-检验标准明细"),
    DGMOMGLLJBZGXMB("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.DGMOMGLLJBZGXMB", "9717922d-aec3-403d-a899-f395728bb066", "标准工序模板"),
    QcProjectModel("com.inspur.gs.dgmompt.dgmomgl.qcprojectmodel.qcprojectmodel.back.QcProjectModel", "a9272a5f-751a-4e03-a993-e120dd4af951", "部件质检建模关联"),
    QpmDoQt("com.inspur.gs.dgmompt.dgmomgl.qcprojectmodel.qcprojectmodel.back.QpmDoQt", "2cf348fa-983a-4c98-9a27-c5ec9504d4fe", "部件质检建模关联派工单质检模板"),
    UpGradedVersionLog("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.UpGradedVersionLog", "812287f3-6c03-4a7b-803c-496144f3f7a4", "升版记录101"),
    dispatchOrder("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrder", "40f84b2e-8f64-4df3-a132-7bfffbd8bc83", "派工单"),
    dispatchOrderDetail("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrderDetail", "018220d8-3684-4e02-bc85-8b0043938394", "派工单详情"),
    componentOrder("com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentOrder", "92a86773-bfc3-403b-91c3-e15b83cb448f", "零件订单"),
    componentBatchOrder("com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentBatchOrder", "e8fc0ae7-8956-48ef-9266-6d180350cdd5", "零件分批订单"),
    DGMOMGLCLFSCGL("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL", "fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b", "生产管理"),
    JgNlGx("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.JgNlGx", "c3708c13-addd-4d61-b078-5697f81fc2e8", "加工能力工序集"),
    BzJgNlPz("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.BzJgNlPz", "33a34c52-a75b-4a07-b594-cb13e42ad36c", "班组加工能力配置"),
    EmployeeSkill("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.EmployeeSkill", "6aac5bf2-3c30-4cf9-bdca-d1745305c8f1", "员工工序技能配置表"),
    EmployeeSkillLog("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.EmployeeSkillLog", "30677cb2-2b19-489f-bb9f-7ae58cf733a8", "员工能力配置记录"),

    //报工记录
    DGMOMGLHQYSYMSCZXBZBG("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.back.DGMOMGLHQYSYMSCZXBZBG", "35509577-8acd-4b36-a08d-6bbe939b66a9", "班组派工单报工"),

    //零件清单
    DgFgmComponent("com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjljqd.dgmomglfgmjcsjljqd.back.DgFgmComponent", "e2c87bb3-4f92-4004-89e6-0b2a779d86aa", "零件清单实体"),
    DgFgmBom("com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjbom.dgmomglfgmjcsjbom.back.DgFgmBom", "7dc8c45e-c32a-4c4f-b172-884d936e2651", "BOM管理实体"),
    DgFgmProcessRoute("com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjgylx.dgmomglfgmjcsjgylx.back.DgFgmProcessRoute", "d49361e9-11d1-4eb2-b902-ffcaa628131a", "工艺路线实体"),
    //
    DgFgmBzComponent("com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjwlgl.dgmomglfgmjcsjwlgl.back.DgFgmBzComponent", "7c5ca7c2-9b4e-460b-9c12-df536892df21", "物料管理实体"),
    //排料记录表
    MOMGLLJWLGLPLJLB("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.MOMGLLJWLGLPLJLB", "48367479-04d9-4167-9a37-9a595a0753c0", "排料记录表"),

    DgYjyStandardProcess("com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjbzgx.dgmomglyjyjcsjbzgx.back.DgYjyStandardProcess", "c2744734-4955-46ce-b6fe-f3906d72bbb5", "标准工序维护"),
    //制造检验标准,
    DGMOMGLYJYZZJY("com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyzzjy.dgmomglyjyzzjy.back.DGMOMGLYJYZZJY", "808bb9d8-0ba0-449e-a06a-67bacde44b89", "制造检验标准"),
    //质检表单模板,
    QcFormTemplate("com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.QcFormTemplate", "f40777b9-9349-47c5-8e88-e5785ca1a074", "质检表单模板"),
    //质检执行
    WeldQcTask("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.WeldQcTask", "aa5a09e2-a1b2-41e8-ba01-91d23c4f4174", "质检任务"),
    WeldSliceBit("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.WeldSliceBit", "4227c8e5-00f9-4ed8-84aa-dfdb6c8a0b39", "焊缝片位明细"),
    QcReportRecord("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.QcReportRecord", "84baaebb-68ed-4634-b9de-0c12ab129c41", "录入检查记录"),
    QcTypeInResult("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.QcTypeInResult", "d03f69bb-ceec-4271-9022-4f29e97fe11a", "质检录入结果"),
    //用户
    GspUser("com.inspur.gs.gsp.sys.user.GspUser", "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9", "用户"),
    //产线管理
    DgYjylineManagement("com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyzzjgcxgl.dgmomglyjyzzjgcxgl.back.DgYjylineManagement", "a19a80e6-f67c-4c6d-88fb-38a1fb5fc6ab", "产线管理"),
    //班组管理
    DGMOMGLHQYBZGL("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.back.DGMOMGLHQYBZGL", "d288c313-04e3-4c14-ad49-13784c1d011e", "班组管理"),
    //工厂管理
    GCJMSYMGCGL("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.GCJMSYMGCGL", "1db7e42b-c6c4-4ea8-8c1d-120f11009e6e", "工厂管理"),
    //拼法主表
    DGMOMGLLXWLGLLJPFB("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.DGMOMGLLXWLGLLJPFB", "4a2c9153-43b8-4161-ac14-c72765247c96", "零件拼法表"),
    ElbowClassPlan("com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.ElbowClassPlan", "f7da8314-f795-45ec-b1fd-67e2ca14338f", "弯管班计划"),
    //线边库
    DGMOMGLLJEJKGLXBK("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjejkglxbk.dgmomglljjejkglxbk.back.DGMOMGLLJEJKGLXBK", "10214c5e-f8fe-4985-9057-832d7f13057f", "线边库库存明细"),
    InOutBoundEvent("com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.InOutBoundEvent", "a10d514c-032c-4f9a-9469-f55b130bf994", "出入库事件"),
    InOutBoundOrder("com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.InOutBoundOrder", "92c79e27-034c-4d05-a08b-6d081ddf38f8", "出入库单据"),
    //装配执行
    AssemblyPlan("com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.AssemblyPlan", "d3c91fb9-10f0-48bc-92be-e1ae8d1d2031", "装配计划"),
    AssemblyBatchNo("com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.AssemblyBatchNo", "f41cfa98-e8e0-48e6-b660-f34fedb4e2b2", "装配计划管屏批次号表"),
    AssemblyComponent("com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.AssemblyComponent", "7111fc58-d448-47ac-98cf-dd36daeac108", "装配计划零件图号物料消耗"),
    AssemblyProcess("com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.AssemblyProcess", "d299e3b6-8c8a-41d0-8232-66a840ece89d", "装配计划工序"),
    //工序关联 DGMOMGLLJJCSJGXMX
    DGMOMGLLJJCSJGXGL("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.DGMOMGLLJJCSJGXGL", "49aff597-02f6-42ea-9a3e-018c7146443e", "工序关联"),
    //物料消耗
    DGMOMGLFGMJCSJWLXH("com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjwlxh.dgmomglfgmjcsjwlxh.back.DGMOMGLFGMJCSJWLXH", "638c64e6-1254-4ddd-b886-350818bcd687", "物料消耗"),

    //工段计划,
    WorkshopSection("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.WorkshopSection", "decc7282-68bc-4dba-b126-509ff7c139a7", "部件工段计划"),
    GpGradeRecord("com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.GpGradeRecord", "bcb23794-4120-4c5f-9391-a8ef4f7aeaf9", "管屏加工等级记录"),
    //库区
    DGMOMGLLJJCKGLKQXX("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckgljczl.dgmomglljjckgljczl.back.DGMOMGLLJJCKGLKQXX", "e64dc412-7970-4a23-9b98-f7f30e63c036", "库区信息"),
    DGMOMGLLJJPLWGJLB("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.DGMOMGLLJJPLWGJLB", "d9a366b9-b8e8-4592-ba0b-5342433cc1d0", "排料弯管记录表"),
    //班组小组管理
    DGMOMGLHQYXZBZGL("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.back.DGMOMGLHQYXZBZGL", "0d510cb5-9418-4e81-affc-3724d576e7f5", "班组小组管理"),
    //部件工序负荷
    PartsProcessLoad("com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.PartsProcessLoad", "6fe407cc-5ce3-46b0-b8d1-276ad29a40af", "部件工序负荷"),
    //装配产能
    DGMOMGLHQYZPCN("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyzpcn.dgmomglhqyzpcn.back.DGMOMGLHQYZPCN", "10d95a10-1001-42f0-83d0-a5a52db63477", "装配产能"),
    //弯管产能
    DGMOMGLHQYWGCN("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgcn.dgmomglhqywgcn.back.DGMOMGLHQYWGCN", "47365c03-9ecf-4e1c-abb7-bf34853cb93a", "弯管产能"),
    //机焊产能
    DGMOMGLHQYJHCN("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyjhcn.dgmomglhqyjhcn.back.DGMOMGLHQYJHCN", "e77e9c09-5400-4f69-9f24-1d7d6a225d0e", "机焊产能"),
    //弯管工序提前期
    DGMOMGLSYMWGGXTQQ("com.inspur.gs.dgmompt.dgmomgl.dgmomglsymgxtqq.dgmomglsymgxtqq.back.DGMOMGLSYMWGGXTQQ", "dc96c9f2-a93f-46f7-91ae-db69c62396ce", "弯管工序提前期"),
    //接长工序提前期
    DGMOMGLHQYJCGXTQQ("com.inspur.gs.dgmompt.dgmomgl.dgmomglsymgxtqq.dgmomglsymgxtqq.back.DGMOMGLHQYJCGXTQQ", "3aebecca-3edd-4ab1-8baf-7de911281e8f", "接长工序提前期"),
    OutsourcingPlan("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.OutsourcingPlan", "6a3941cf-4c2e-46ec-8f4c-c3e3e387c188", "外协外委计划"),
    OutsourcingDetail("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.OutsourcingDetail", "3924f523-bfae-431a-906c-82727b0f96d3", "外协外委明细"),
    DGMOMGLSYMCSGL("com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.back.DGMOMGLSYMCSGL", "8283e643-edc9-438c-b286-51bb917f46a0", "厂商管理"),
    ExternalUserConfig("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.ExternalUserConfig", "a5516da6-f7be-4f35-8956-437b3c58e44c", "第三方审批用户配置"),
    QcGuaranteeWelding("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.QcGuaranteeWelding", "d7d53de4-43b9-4121-bb4a-4389754f18bb", "质量保证书-焊接"),
    QcGuaranteeWm("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.QcGuaranteeWm", "1707c495-1f6e-428b-9626-b7168ea3bdcc", "质量保证书-焊接材料"),
    QcGuaranteeHt("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.QcGuaranteeHt", "75e11c04-462f-459f-9ed8-543cd8be7a6c", "质量保证书-热处理"),
    QcGuaranteePm("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.QcGuaranteePm", "c93da9fa-f155-4c48-a444-85bea29fb6f1", "质量保证书-受压元件原材料"),
    Wlqtjl("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.Wlqtjl", "05530517-47fc-4e8a-84b1-4fa05f13f479", "物料齐套记录"),


    QpmQptQt("com.inspur.gs.dgmompt.dgmomgl.qcprojectmodel.qcprojectmodel.back.QpmQptQt", "8d04ee68-6f98-42ba-83ef-5ef2125df3a6", "部件质检建模关联标准工序模板质检模板");

    private String nameSpace;
    private String metaId;
    private String desc;

    NameSpaceEnum(String nameSpace, String metaId, String desc) {
        this.nameSpace = nameSpace;
        this.metaId = metaId;
        this.desc = desc;
    }

    public String getNameSpace() {
        return nameSpace;
    }

    public void setNameSpace(String nameSpace) {
        this.nameSpace = nameSpace;
    }

    public String getMetaId() {
        return metaId;
    }

    public void setMetaId(String metaId) {
        this.metaId = metaId;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}
