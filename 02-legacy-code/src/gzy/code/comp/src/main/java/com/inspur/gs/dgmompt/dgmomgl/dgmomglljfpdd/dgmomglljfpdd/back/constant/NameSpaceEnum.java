package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.constant;

/**
 * @author guozy
 * @date 2023年10月17日 19:56
 */
public enum NameSpaceEnum {
    QC_POINT_TEMPLATE("com.inspur.gs.dgmompt.dgmomgl.qcpointtemplate.qcpointtemplate.back.QcPointTemplate", "f14083a2-4e2a-4ec6-b32c-7e052c0c1004", "质检点模板"),
    QC_POINT_TEMPLATE_DETAIL("com.inspur.gs.dgmompt.dgmomgl.qcpointtemplate.qcpointtemplate.back.QcTemplateDetail", "2b0c86c1-60a0-432a-80cd-38f798209fa5", "质检点模板详情"),
    FPIS("com.inspur.gs.dgmompt.dgmomgl.fpis.fpis.back.Fpis", "c9a4cb1a-ac37-4817-a0f7-4dd66d1a00a8", "制造标准关联"),
    FPIS_DETAIL("com.inspur.gs.dgmompt.dgmomgl.fpis.fpis.back.FpisDetail", "3319c089-1059-497e-95d8-36969a674965", "制造标准-工序-检验标准明细"),
    DGMOMGLLJBZGXMB("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.DGMOMGLLJBZGXMB", "9717922d-aec3-403d-a899-f395728bb066", "标准工序模板"),
    QcProjectModel("com.inspur.gs.dgmompt.dgmomgl.qcprojectmodel.qcprojectmodel.back.QcProjectModel", "a9272a5f-751a-4e03-a993-e120dd4af951", "部件质检建模关联"),
    QpmDoQt("com.inspur.gs.dgmompt.dgmomgl.qcprojectmodel.qcprojectmodel.back.QpmDoQt", "2cf348fa-983a-4c98-9a27-c5ec9504d4fe", "部件质检建模关联派工单质检模板"),

    dispatchOrder("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrder", "40f84b2e-8f64-4df3-a132-7bfffbd8bc83", "派工单"),
    dispatchOrderDetail("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrderDetail", "018220d8-3684-4e02-bc85-8b0043938394", "派工单详情"),
    componentOrder("com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentOrder", "92a86773-bfc3-403b-91c3-e15b83cb448f", "零件订单"),
    componentBatchOrder("com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentBatchOrder", "e8fc0ae7-8956-48ef-9266-6d180350cdd5", "零件分批订单"),
    DGMOMGLCLFSCGL("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL", "fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b", "生产管理"),

    //报工记录
    DGMOMGLHQYSYMSCZXBZBG("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.back.DGMOMGLHQYSYMSCZXBZBG", "35509577-8acd-4b36-a08d-6bbe939b66a9", "班组派工单报工"),

    //零件清单
    DgFgmComponent("com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjljqd.dgmomglfgmjcsjljqd.back.DgFgmComponent", "e2c87bb3-4f92-4004-89e6-0b2a779d86aa", "零件清单实体"),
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
    DgYjyClassesManage("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybcglgl.dgmomglhqybcglgl.back.DgYjyClassesManage", "1ba986fe-f70a-4713-89dc-4ba03ab4c9e8", "班次管理"),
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
    //接长班计划
    DGMOMGLLJSCZXJCBJH("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxjczx.dgmomglljjsczxjczx.back.DGMOMGLLJSCZXJCBJH", "65695c7d-bb14-4544-9518-1ea93b0fa12f", "接长班计划"),
    //上料计划
    FeedingPlan("com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.FeedingPlan", "9728fb8c-c8dd-49d2-9440-02496330599f", "上料计划102APS"),
    //部件APS排产记录
    DGMOMGLBJPCGLCZ("com.inspur.gs.dgmompt.dgmomgl.dgmomglbjpcglcz.dgmomglbjpcglcz.back.DGMOMGLBJPCGLCZ", "b91b2dba-2d78-4fdc-aa07-6eb8ae2857c9", "部件APS排产"),
    DGMOMGLLJJPLWGJLB("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.DGMOMGLLJJPLWGJLB", "d9a366b9-b8e8-4592-ba0b-5342433cc1d0", "排料弯管记录表"),
    //落料单
    DGMOMGLLXLLD("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.DGMOMGLLXLLD", "797fe1e0-1500-4ae5-8b3e-a1ec70177f52", "落料单"),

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
