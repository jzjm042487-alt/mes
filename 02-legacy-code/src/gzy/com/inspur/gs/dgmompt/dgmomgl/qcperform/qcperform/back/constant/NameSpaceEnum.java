package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.constant;

/**
 * @author guozy
 * @date 2023年10月17日 19:56
 */
public enum NameSpaceEnum {
    MOMGLLJWLGLPLJLB("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.MOMGLLJWLGLPLJLB", "48367479-04d9-4167-9a37-9a595a0753c0", "排料记录表"),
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
    WeldFeedback("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.WeldFeedback", "2d94a8d8-0cd7-4d93-ab5a-f6cb488cc31b", "探伤反馈"),
    WeldQcRepair("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.WeldQcRepair", "1c5c9a21-cbb3-4091-a069-74dd0aa7bb3a", "探伤返修说明"),
    WeldQcRepairImg("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.WeldQcRepairImg", "610eeee3-867f-4fa7-84bc-50744cc67f3a", "质检返修图片"),

    QcPerformDocument("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.QcPerformDocument", "f943cf9c-3433-439d-9567-991a26b85a66", "质检执行相关文件"),
    WeldQcReport("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.WeldQcReport", "f2034a40-f318-462c-a411-c8745701789d", "探伤质检报告"),
    QcReportDetail("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.QcReportDetail", "a32a5485-ad16-4d1c-8716-1491b6aa6f45", "探伤质检报告-项目明细"),
    WeldSliceBit("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.WeldSliceBit", "4227c8e5-00f9-4ed8-84aa-dfdb6c8a0b39", "焊缝片位明细"),
    QcReportRecord("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.QcReportRecord", "84baaebb-68ed-4634-b9de-0c12ab129c41", "录入检查记录"),
    DGMOMGLLJTSJT("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.DGMOMGLLJTSJT", "c53a58fc-f406-4906-9917-94c8a8340f57", "探伤简图"),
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
    //班组管理
    DGMOMGLHQYBZGL("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.back.DGMOMGLHQYBZGL", "d288c313-04e3-4c14-ad49-13784c1d011e", "班组管理"),
    //移库任务
    DGMOMGLYKRW("com.inspur.gs.dgmompt.dgmomgl.migrationtasksym.migrationtasksym.back.DGMOMGLYKRW", "86556c85-6d85-4656-a29e-ba4cb142166e", "移库任务"),
    //烘机管理
    DGMOMGLSYMHJGL("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.back.DGMOMGLSYMHJGL", "cc20122f-bf7c-4be9-8773-c98af8288d9f", "烘机管理"),
    //烘焙记录卡
    DGMOMGLHQYHBJLK("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.back.DGMOMGLHQYHBJLK", "2bc4bd0b-ed14-48a3-b98e-e2111759d20a", "烘焙记录卡"),
    //基础数据维护-烘焙
    DGMOMGLLJJCKGLJCSJWH("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglhcrjk.dgmomglljjckglhcrjk.back.DGMOMGLLJJCKGLJCSJWH", "746dabd6-d7bc-4068-ae03-85124b5d74ba", "基础数据维护"),
    //库存明细
    DGMOMGLLJJCKGLKCMX("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglhcrjk.dgmomglljjckglhcrjk.back.DGMOMGLLJJCKGLKCMX", "90cd86d6-dcc5-4907-b058-4cd940443de7", "库存明细"),
    //烘焙记录详情
    BakingRecordDetail("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.BakingRecordDetail", "5db7d4fd-639c-4f63-b889-6d2df6b8adfe", "烘焙记录详情"),
    //货位信息
    DGMOMGLLJJCKGLHWXX("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckgljczl.dgmomglljjckgljczl.back.DGMOMGLLJJCKGLHWXX", "871e6a5f-ecb2-43e8-9972-5ec6cfd62e6a", "货位信息"),
    //库区信息
    DGMOMGLLJJCKGLKQXX("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckgljczl.dgmomglljjckgljczl.back.DGMOMGLLJJCKGLKQXX", "e64dc412-7970-4a23-9b98-f7f30e63c036", "库区信息"),
    //仓库信息
    DGMOMGLLJJCKGLCKXX("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckgljczl.dgmomglljjckgljczl.back.DGMOMGLLJJCKGLCKXX", "e4f0b07e-1ded-4d38-8c3c-aec5464fec52", "仓库信息"),
    //质检缺陷记录
    QcDefectRecord("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.QcDefectRecord", "9a55f8cf-3149-423f-8c4d-aa5008347b96", "质检缺陷记录"),
    FdReoportRecord("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.FdReoportRecord", "f6afdf07-2295-457e-ad85-b7aedaf59db6", "非常规探伤报工记录"),
    DGMOMGLLXFXRW("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.DGMOMGLLXFXRW", "092b983e-0729-4f0b-9e69-3f494a393668", "返修任务表"),
    SopInfo("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.SopInfo", "5adfd5ea-bbb2-4a2c-a17f-8e9fa08b20b1", "Sop管理信息"),
    SopFile("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.SopFile", "b0f56d23-8af3-4762-b079-14632b9b9bbd", "sop文件列表"),
    SopViewRecords("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.SopViewRecords", "b0f8b444-9c44-4b0a-9142-f77142e8fe27", "Sop查看记录"),
    //通球直径配置
    BallDiameterConfig("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.BallDiameterConfig", "ed8938e6-6748-4464-ba05-a41c04715f68", "通球直径配置"),
    BallDiameterQc("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.BallDiameterQc", "7a9b9d94-829d-4379-947d-474a7373ba8e", "通球检查"),
    BdQcDetail("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.BdQcDetail", "711da0af-a5aa-4cdf-b9a9-e995d680cfa7", "通球检查详情"),
    BdQcRecord("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.BdQcRecord", "4cb70f6f-47fd-4c85-a54c-fad954cf002b", "通球检查记录"),
    SpecialFinalQc("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.SpecialFinalQc", "a0dce322-0f86-45ca-bee0-b5f5bd276789", "完工特殊检查"),
    DGMOMGLSYMRCLLCB("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.DGMOMGLSYMRCLLCB", "6d6050a2-c00c-429e-94ba-890bfcc75633", "热处理炉次表"),
    DgYjyheatTreatment("com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyrcldkwh.dgmomglyjyrcldkwh.back.DgYjyheatTreatment", "e7625d66-3b31-437a-aa85-222ddf376daf", "热处理典卡维护"),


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
