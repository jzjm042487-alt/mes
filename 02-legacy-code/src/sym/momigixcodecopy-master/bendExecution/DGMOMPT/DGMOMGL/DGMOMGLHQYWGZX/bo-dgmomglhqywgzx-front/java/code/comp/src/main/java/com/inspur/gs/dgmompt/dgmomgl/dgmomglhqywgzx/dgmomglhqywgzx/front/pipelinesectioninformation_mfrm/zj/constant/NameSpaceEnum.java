package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.constant;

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
    //零件清单
    DgFgmComponent("com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjljqd.dgmomglfgmjcsjljqd.back.DgFgmComponent", "e2c87bb3-4f92-4004-89e6-0b2a779d86aa", "零件清单实体"),
    //物料管理实体
    DgFgmBzComponent("com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjwlgl.dgmomglfgmjcsjwlgl.back.DgFgmBzComponent", "7c5ca7c2-9b4e-460b-9c12-df536892df21", "物料管理实体"),

    dispatchOrder("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrder", "40f84b2e-8f64-4df3-a132-7bfffbd8bc83", "派工单"),
    componentOrder("com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentOrder", "92a86773-bfc3-403b-91c3-e15b83cb448f", "零件订单"),
    componentBatchOrder("com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentBatchOrder", "e8fc0ae7-8956-48ef-9266-6d180350cdd5", "零件分批订单"),
    DgYjyStandardProcess("com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjbzgx.dgmomglyjyjcsjbzgx.back.DgYjyStandardProcess", "c2744734-4955-46ce-b6fe-f3906d72bbb5", "标准工序维护"),
    DGMOMGLCLFSCGL("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL", "fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b", "生产管理"),
    //制造检验标准,
    DGMOMGLYJYZZJY("com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyzzjy.dgmomglyjyzzjy.back.DGMOMGLYJYZZJY", "808bb9d8-0ba0-449e-a06a-67bacde44b89", "制造检验标准"),
    //质检表单模板,
    QcFormTemplate("com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.QcFormTemplate", "f40777b9-9349-47c5-8e88-e5785ca1a074", "质检表单模板"),
    QcDataTemplate("com.inspur.gs.dgmompt.dgmomgl.qcdatatemplate.qcdatatemplate.back.QcDataTemplate", "34d53839-93fc-46c0-b2eb-155db142b278", "质检数据模板"),
    //质检执行
    WeldQcTask("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.WeldQcTask", "aa5a09e2-a1b2-41e8-ba01-91d23c4f4174", "质检任务"),
    WeldQcReport("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.WeldQcReport", "f2034a40-f318-462c-a411-c8745701789d", "探伤质检报告"),
    QcReportDetail("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.QcReportDetail", "a32a5485-ad16-4d1c-8716-1491b6aa6f45", "探伤质检报告-项目明细"),
    WeldSliceBit("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.WeldSliceBit", "4227c8e5-00f9-4ed8-84aa-dfdb6c8a0b39", "焊缝片位明细"),
    QcReportRecord("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.QcReportRecord", "84baaebb-68ed-4634-b9de-0c12ab129c41", "录入检查记录"),
    QcTypeInResult("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.QcTypeInResult", "d03f69bb-ceec-4271-9022-4f29e97fe11a", "质检录入结果"),
    //用户
    GspUser("com.inspur.gs.gsp.sys.user.GspUser", "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9", "用户"),
    //线边库
    DGMOMGLLJEJKGLXBK("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjejkglxbk.dgmomglljjejkglxbk.back.DGMOMGLLJEJKGLXBK", "10214c5e-f8fe-4985-9057-832d7f13057f", "线边库库存明细"),
    //巡检
    InspectTask("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.InspectTask", "926baf18-3cd3-4be8-aef4-912c241d3be5", "巡检任务"),
    InspectTaskConfig("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.InspectTaskConfig", "bcab8b48-c159-4495-b2b7-a6882dd05011", "巡检任务配置"),
    //工厂管理
    GCJMSYMGCGL("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.GCJMSYMGCGL", "1db7e42b-c6c4-4ea8-8c1d-120f11009e6e", "工厂管理"),
    //抽检比例,
    DGMOMGLLXCJBL("com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.DGMOMGLLXCJBL", "96cbf6ce-160b-49a3-a4b5-d5522e6ac278", "抽检比例"),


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
