package com.yuejun.dgwebservice.timingTask;

import com.yuejun.domain.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;

/**
 * @author fgm
 * @create 2022-08-25 9:35
 */
@TimingTaskComponent
public class TimingTask {

    @Autowired
    private MaterialInfoService materialInfoService;
    @Autowired
    private MaterialInventoryService materialInventoryService;
    @Autowired
    private IssueMaterialDetailService issueMaterialDetailService;
    @Autowired
    private BatchInventoryStatementService batchInventoryStatementServie;
    @Autowired
    private DataSetService datasetservice;
    @Autowired
    private MomOrganizationService momorganizationservice;
    @Autowired
    private MomPersonalInformationService momPersonalInformationService;
    @Autowired
    private MomPersonnelOrganizationalService momPersonnelOrganizationalService;
    @Autowired
    private ComponentListJkService componentListJkService;
    @Autowired
    private FileSummaryJkService fileSummaryJkService;
    @Autowired
    private RouteFlowJKService routeFlowJKService;
    @Autowired
    private DgMomFgmComponentTempService dgMomFgmComponentTempService;
    @Autowired
    private DgMomFgmFileSummaryService dgMomFgmFileSummaryService;
    @Autowired
    private DgMomFgmFileSummaryTempService dgMomFgmFileSummaryTempService;
    @Autowired
    private DgMomFgmProceFlowCardTempService dgMomFgmProceFlowCardTempService;
    @Autowired
    private DgMomFgmBzComponentService dgMomFgmBzComponentService;
    @Autowired
    private DgMomFgmBomService dgMomFgmBomService;
    @Autowired
    private DgMomFgmProcessRouteService dgMomFgmProcessRouteService;
    @Autowired
    private DgMomFgmWeldMaterialService dgMomFgmWeldMaterialService;
    @Autowired
    private DgMomFgmPartWeldInfoService dgMomFgmPartWeldInfoService;
    @Autowired
    private DgMomFgmWeldMainService dgMomFgmWeldMainService;
    @Autowired
    private DgMomFgmComponentService dgMomFgmComponentService;
    @Autowired
    private DgMomYjyLineManagementService dgMomYjyLineManagementService;
    @Autowired
    private DgMomPipeProcessTempService dgMomPipeProcessTempService;
    @Autowired
    private DgMomPipeProcessCardService dgMomPipeProcessCardService;
    @Autowired
    private DgMomSymxtsjsbtzService dgMomSymxtsjsbtzService;
    @Autowired
    private DgMomYjySchedulingPlanService dgMomYjySchedulingPlanService;
    @Autowired
    private MomMaterialCheckCodingService momMaterialCheckCodingService;
    @Autowired
    private DgMomLgPartPlanService dgMomLgPartPlanService;
    @Autowired
    private DgMomGlclfscglService dgMomGlclfscglService;
    @Autowired
    private DgMomFgmPLMgykService dgMomFgmPLMgykService;




    /**
     * 同步物料信息
     * MOM->SCADA
     * ---已联调 1.规格有问题
     */
    //@Scheduled(fixedRate = 1000 * 60 * 1)
    public void momToScadaComponentList(){
        dgMomFgmBzComponentService.momToScadaComponentList();
    }


    /**
     * 同步产线信息
     * MOM->SCADA
     */
    //@Scheduled(fixedRate = 1000 * 60 * 1)
    public void momToScadaLineManagement(){
        dgMomYjyLineManagementService.momToScadaLineManagement();
    }




    /**
     * 同步设备台账
     * MOM->SCADA
     */
    //@Scheduled(fixedRate = 1000 * 60 * 1)
    public void momToScadaSbtz(){
        dgMomSymxtsjsbtzService.momToScadaSbtz();
    }
    //{"factory":null,"code":"X20T","device_id":"5abd584d-37d3-4e20-a682-a792702f3a0e","name":"新20头","specification":null,"line_id":"8fa45e93-0b1c-40bc-80a3-9a1ba589520c"}




    /**
     * 同步产线值班人员
     * MOM->SCADA
     */
    //@Scheduled(fixedRate = 1000 * 60 * 1)
    public void momToScadaSchedulingPlan(){
        dgMomYjySchedulingPlanService.momToScadaSchedulingPlan();
    }






//
//    /**
//     * 补充部件计划表中的生产和质量的部件类型
//     *
//     */
////    @Scheduled(fixedRate = 1000 * 60 * 10)
////    public void momSupplementalPartType(){
////        dgMomGlclfscglService.momSupplementalPartType();
////    }
//
//
////
////    /**
////     *
////     * 抽取零件清单数据
////     * 全量数据
////     *
////     */
//////    @Scheduled(fixedRate = 1000 * 60 * 60 * 8)
////    public void getComponentList(){
////        componentListJkService.extractComponentList();
////    }
////
////    /**
////     * 重构零件清单；
////     * 长管含油包管:
////     * 短管含油包管:
////     * 全量数据
////     */
//////    @Scheduled(fixedRate = 1000 * 15)
////    public void tempComponentListToComponentList111(){
////        //长管含油包管:
////        dgMomFgmComponentTempService.tempComponentListToComponentList111();
////        //短管含油包管:
////        dgMomFgmComponentTempService.tempComponentListToComponentList222();
////    }
////
////    /**
////     *
////     * 重构零件清单；
////     * 无管段层级 管屏--》管圈--》管段
////     * 管段缺失
////     * (重构顺序1)
////     *
////     */
//////    @Scheduled(fixedRate = 1000 * 1500)
////    public void tempComponentListToComponentList333(){
////        //管段缺失
////        dgMomFgmComponentTempService.tempComponentListToComponentList333();
////    }
////
////
////    /**
////     * 重构零件清单；
////     * 管屏借用,借用同部件下的零件
////     * (重构顺序2)
////     */
//////    @Scheduled(fixedRate = 1000 * 1500)
////    public void tempComponentListToComponentList444(){
////        //管屏借用
////        dgMomFgmComponentTempService.tempComponentListToComponentList444();
////    }
////
////
////    /**
////     * 重构零件清单；
////     * 管屏数量与管屏下管圈数量并非1:1关系
////     * (重构顺序3)
////     */
//////    @Scheduled(fixedRate = 1000 * 15000)
////    public void tempComponentListToComponentList555(){
////        //管屏数量与管屏下管圈数量并非1:1关系
////        dgMomFgmComponentTempService.tempComponentListToComponentList555();
////    }
////
////
////    /**
////     * 重构零件清单；
////     * 管圈数量与管段数量并非1:1关系
////     */
////    //@Scheduled(fixedRate = 1000 * 15)
////    public void tempComponentListToComponentList666(){
////        //管圈数量与管段数量并非1:1关系
////        dgMomFgmComponentTempService.tempComponentListToComponentList666();
////    }
////
////
////
////
////
////
////    /**
////     * 统一的方法  全量数据
////     * 零件清单临时表转正式表；
////     */
//////   @Scheduled(fixedRate = 1000 * 60 * 20)
////    public void tempComponentListToComponentList(){
////
////        //零件清单临时表转正式表及103车间业务，处理无图问题
//////                 dgMomFgmComponentTempService.tempComponentListToComponentList();
////        //         查询所有的零件清单,补充材质，规格，长，宽,零件类别等，并解析出材质，规格，长，宽,零件类别
//////                   dgMomFgmComponentService.toComponentListClean();
////
////
//////                //===========================================102GYSL=======================================
//////                // 图号DRAWING，
//////                // 材料MRL，
//////                // 直径DIAMETER，
//////                // 壁厚WALLTHICK，
//////                // 长度LEN
//////                   dgMomFgmComponentService.toGyslCl();
////
////        //         零件清单转标准产品（物料表）
//////                 dgMomFgmBzComponentService.componentListToBzComponentList();
////
////    }
////
////
////
////    /**
////     * 抽取文件汇总数据
////     * 全量数据
////     * 已处理0925
////     */
//////    @Scheduled(fixedRate = 1000 * 60 * 60 * 8)
//////    public void getFileSummary(){
//////        fileSummaryJkService.extractFileSummary();
//////    }
////
////
////    /**
////     * 文件汇总临时数据转正式数据；
////     * 全量数据
////     */
//////    @Scheduled(fixedRate = 1000 * 60 * 2)
//////    public void tempFileSummaryToFileSummary(){
//////        dgMomFgmFileSummaryTempService.tempFileSummaryToFileSummary();
//////    }
////
////
////
////    /**
////     *
////     * 抽取工艺流程卡数据
////     * 全量数据
////     *
////     */
//////    @Scheduled(fixedRate = 1000 * 60 * 60 * 8)
//////    public void getRouteFlow(){
//////        routeFlowJKService.extractRouteFlow();
//////    }
////
////
////    /**
////     * 工艺流程卡临时数据转正式表；
////     * 指定部件
////     */
//////    @Scheduled(fixedRate = 1000 * 60 * 60 * 8)
//////    public void tempRouteFlowToRouteFlow(){
//////        dgMomFgmProceFlowCardTempService.tempRouteFlowToRouteFlow();
//////    }
////
////
//////    /**
//////     * 零件清单正式表
//////     * 查询所有的零件清单，处理材质，规格，长，宽等
//////     */
//////    //@Scheduled(fixedRate = 1000 *  60 * 60 * 60)
//////    public void toComponentListClean(){
//////        dgMomFgmComponentService.toComponentListClean();
//////    }
////
////
//////    /**
//////     * 零件清单转标准产品（物料表）
//////     */
//////    //@Scheduled(fixedRate = 1000 * 60 * 60)
//////    public void componentListToBzComponentList(){
//////        dgMomFgmBzComponentService.componentListToBzComponentList();
//////    }
////
////
////    /**
////     *
////     * 零件清单转Bom表
////     *
////     */
//////   @Scheduled(fixedRate = 1000 * 60 * 60 * 8)
//////    public void componentListToBom(){
//////        dgMomFgmBomService.componentListToBom();
//////    }
////
////
////    /**
////     * BOM整理；
////     * 处理管屏下的部分零件进行合并逻辑；
////     * 同一个管屏下，零件类别为‘组件1’的零件进行合并
////     */
////    //@Scheduled(fixedRate = 1000 * 60 * 60 * 8)
////    public void bomToBom(){
////        dgMomFgmBomService.bomToBom();
////    }
////
////
////    /**
////     * 更新零件类型；
////     *  零件类型
////     *  0:自制件
////     *  1:借用件
////     *  2:标准件
////     */
//////    @Scheduled(fixedRate = 1000 *  60 * 60)
//////    public void toUpdateBomType(){
//////        dgMomFgmBomService.toUpdateBomType();
//////    }
////
////    /**
////     * 根据Bom,生成工艺路线主表
////     */
//////    @Scheduled(fixedRate = 1000 * 10)
//////    public void toGenerateProcessRoute(){
//////        dgMomFgmProcessRouteService.toGenerateProcessRoute();
//////    }
////
////
////
////    /**
////     * 查找文件号；
////     */
//////    @Scheduled(fixedRate = 1000 *  60 * 600)
//////    public void toFindMomFileNumbers(){
//////        dgMomFgmBomService.toFindMomFileNumbers();
//////    }
////
////
////
////    /**
////     *
////     * 查找文件号
////     * 103
////     *
////     */
//////    @Scheduled(fixedRate = 1000 *  60 * 600)
//////    public void toFindMomFileNumbers103(){
//////        dgMomFgmBomService.toFindMomFileNumbers103();
//////    }
////
////
////
////
////
////
////
////
//    /**
//     * 生成工艺路线明细；
//     */
////    @Scheduled(fixedRate = 1000 *  60 * 60)
////    public void toGenerateProcessRouteMX(){
////        dgMomFgmProcessRouteService.toGenerateProcessRouteMX();
////    }
//
//
////
////
////
////    /**
////     * 焊缝焊材信息表
////     * 转换成
////     * 部件焊缝表
////     */
////    //@Scheduled(fixedRate = 1000 *  60 * 60 * 60)
////    public void toGeneratePartWeldAndWeldInfo(){
////        dgMomFgmWeldMaterialService.toGeneratePartWeldAndWeldInfo();
////    }
////
////
////
////    /**
////     * 部件焊缝表
////     * 转
////     * 焊材主表
////     */
////    //@Scheduled(fixedRate = 1000 *  60 * 60 * 60)
////    public void toGenerateWeldInfo(){
////        dgMomFgmPartWeldInfoService.toGenerateWeldAndWeldDetailInfo();
////    }
////
////    /**
////     *
////     * 焊材主表
////     * 转
////     * 焊材明细表
////     */
////    //@Scheduled(fixedRate = 1000 *  60 * 60 * 60)
////    public void toGenerateWeldDetailInfo(){
////        dgMomFgmWeldMainService.toGenerateWeldDetailInfo();
////    }
////
////
////
////
////    /**
////     * 管子工艺流程卡
////     * 处理数据合并问题；
////     */
////    @Scheduled(fixedRate = 1000 *  60 * 60 * 60)
////    public void toPipeProcessTempToPipeProcess(){
////        dgMomPipeProcessTempService.toPipeProcessTempToPipeProcess();
////    }
////
////
////
////    /**
////     *
////     * 获取管子工艺文件号；
////     *
////     */
//////    @Scheduled(fixedRate = 1000 *  60 * 60 * 60)
////    public void getPipeProcessWjh(){
////        dgMomPipeProcessCardService.getPipeProcessWjh();
////    }
////
////
////



////
////
////    /**
////     * 处理部件计划的相关参数;
////     * 1.总重量
////     *   数据统计逻辑：
////     *   部件总重量，部件的sumweight字段,顶层零件的重量（sumweight字段）
////     * 2.结算重量
////     *   数据统计逻辑：
////     *   ssbjguid-->sumweight （去除SEQ_NO等于0的），筛选：艺路线（route_line）包含102车间的
////     * 3.报交重量
////     * 4.总工时（h）
////     * 数据统计逻辑：
////     *   部件计划ID--》查询派工单表
////     *   单件工时、准结工时、数量
////     *   合计工时 = 单件工时*数量+准结
////     * 5.车间工时（h）,
////     *   筛选：筛选车间等于102的
////     *   部件计划ID--》查询派工单表
////     *   单件工时、准结工时、数量
////     *   合计工时 = 单件工时*数量+准结
////     * 6.已报工时,
////     * 7.总包数,
////     * 8.发包量,
////     */
//////====================================================
//////    @Scheduled(fixedRate = 1000 * 60 * 10)
//////    public void updateDgMomPartPlan(){
//////        dgMomLgPartPlanService.updateDgMomPartPlan();
//////    }
////
////
////
////
////
////
////
////
////    //=======================================================================================================================================================
////
//    /**
//     * 将接口收到的零件清单，同步到零件清单临时表中；
//     * =========================================处理【101,102,103】============================================================
//     */
////    @Scheduled(fixedRate = 1000 * 60 * 20)
////    //@Scheduled(cron = "0 0 08,12,18 * * ?")               //每天早上8点，中午12点，18点各执行一次;
////    public void getComponentListDCJ(){
////        String cj = "101A";
////        componentListJkService.extractComponentListDCJ(cj);
////    }
//
////
////    /**
////     * 零件清单临时表转正式表；
////     * =========================================只处理【101A】=============================================================
////     */
////    //@Scheduled(fixedRate = 1000 * 60 * 20)
////    //@Scheduled(cron = "0 0 09,13,19 * * ?")                //每天早上9点，中午13点，19点各执行一次;
////    public void tempComponentListToComponentList103(){
////        tempComponentListToComponentList888();
////        String cj = "101A";
////        //零件清单临时表转正式表及103车间业务，处理无图问题
////        //零件清单正式数据,补充材质，规格，长，宽,零件类别等，并解析出材质，规格，长，宽,零件类别
////        dgMomFgmComponentTempService.tempComponentListToComponentList103(cj);
////        //零件清单转标准产品（物料表）
////        dgMomFgmBzComponentService.componentListToBzComponentList();          //===============通用(后续只会有一套代码走)=====================
////    }
////
////    /**
////     * =========================================处理【101A】============================================================
////     * 重构零件清单；
////     * 长管含油包管:
////     * 短管含油包管:
////     * 全量数据
////     */
////    public void tempComponentListToComponentList888(){
////        //长管含油包管: DGMOMPTDGFGMCOMPONENTTEMP
////        dgMomFgmComponentTempService.tempComponentListToComponentList111();
////        //短管含油包管: DGMOMPTDGFGMCOMPONENTTEMP
////        dgMomFgmComponentTempService.tempComponentListToComponentList222();
////    }
////
////
//    /**
//     * 抽取文件汇总数据
//     * 全量数据
//     * =========================================处理【101,102,103】============================================================
//     */
////    @Scheduled(fixedRate = 1000 * 60 * 60 * 8)
////    public void getFileSummary(){
////        fileSummaryJkService.extractFileSummary();
////    }
////
////    /**
////     *
////     * 文件汇总临时数据转正式数据；
////     * 全量数据多车间兼容
////     * =========================================处理【101,102,103】============================================================
////     */
////    @Scheduled(fixedRate = 1000 * 60 * 2)
////    public void tempFileSummaryToFileSummary(){
////        dgMomFgmFileSummaryTempService.tempFileSummaryToFileSummary();
////    }
////
////
////    /**
////     *
////     * 零件清单转Bom表
////     * =========================================只处理【103】============================================================
////     */
////    //@Scheduled(fixedRate = 1000 * 60 * 5)
////    @Scheduled(cron = "0 0 10,14,20 * * ?")                //每天早上10点，中午14点，20点各执行一次;
////    public void componentListToBom(){
////        String cj = "101A";
////        dgMomFgmBomService.componentListToBom(cj);
////        toUpdateBomType(); //=========================================通用===============================================
////    }
////
////
////    /**
////     * 更新零件类型；
////     *  零件类型
////     *  0:自制件
////     *  1:借用件
////     *  2:标准件
////     *  =========================================通用============================================================
////     */
////    public void toUpdateBomType(){
////        dgMomFgmBomService.toUpdateBomType();
////    }
////
////
////    /**
////     * 根据Bom,生成工艺路线主表
////     * ==================================================通用===================================================
////     *
////     */
////    //@Scheduled(fixedRate = 1000 * 10)
////    @Scheduled(cron = "0 0 11,15,21 * * ?")                //每天早上11点，中午13点，21点各执行一次;
////    public void toGenerateProcessRoute(){
////        dgMomFgmProcessRouteService.toGenerateProcessRoute();
////    }
//
//    @Autowired
//    private WeldingMaterialsBaseDataService weldingMaterialsBaseDataService;
//    @Autowired
//    private DgMomLjHancaiBaseInfoTempService dgMomLjHancaiBaseInfoTempService;
//
//
//    /**
//     * 时间间隔，每隔5秒执行一次
//     * 同步焊材基础信息至临时表
//     */
//    //@Scheduled(fixedRate = 1000  * 5)
//    public void getHancaiBaseInfo() {
//        System.out.println("================================冯老师业务接口=====================");
//        weldingMaterialsBaseDataService.extractHancaiBaseInfo();
//        dgMomLjHancaiBaseInfoTempService.extractHancaiBaseTempInfo();
//    }
////        /**
////         *查找文件号；
////         */
////        //@Scheduled(fixedRate = 1000 *  60 * 60)
////        public void toFindMomFileNumbers() {
////            dgMomFgmBomService.toFindMomFileNumbers();
////        }
//
//
////    /**
////     * 查找文件号；
////     * =========================================通用的============================================================
////     */
////    @Scheduled(fixedRate = 1000 *  60 * 600)
////    public void toFindMomFileNumbers(){
////        dgMomFgmBomService.toFindMomFileNumbers();
////    }
//
//
//    @Autowired
//    private MomDryerDataService momDryerDataService;
//
//    /**
//     * 时间间隔，每隔5秒执行一次
//     * 同步烘机维护
//     */
//    //@Scheduled(fixedRate = 1000  * 5)
//    public void getDryer() {
//        System.out.println("================================冯老师业务接口=====================");
//        momDryerDataService.extractMomDryer();
//        System.out.println("================================冯老师业务接口=====================");
//    }
//
//    @Autowired
//    private DischargeResultService dischargeResultService;
//
//    /**
//     * 获取排料结果
//     */
//    //@Scheduled(fixedRate = 1000  * 60)
//    public void getDischargeResult() {
//        dischargeResultService.saveDischargeResult();
//    }
//
//    /**
//     * 获取焊材一级库下发数据至临时表
//     */
//    @Autowired
//    private HanCaiErJiKuMessageTempService hanCaiErJiKuMessageTempService;
//
//    //    @Scheduled(fixedRate = 1000  * 60*5)
//    public void getHancaiErJiKuMessageTmp() {
//        hanCaiErJiKuMessageTempService.extractHancaiBaseTempInfo();
//    }
//
//    /**
//     * 获取焊材一级库下发数据至焊材基础数据表
//     */
//    @Autowired
//    private HanCaiErJiKuMessageService hanCaiErJiKuMessageService;
//
//    //    @Scheduled(fixedRate = 1000  * 60*2)
//    public void getHancaiErJiKuMessage() {
//        hanCaiErJiKuMessageService.extractHancaiMessageInfo();
//    }
//
//    /**
//     * 同步工步临时表数据至工步表
//     */
//    @Autowired
//    private GbXxTempService gbxxTempService;
//
//    //@Scheduled(fixedRate = 1000 * 60 * 2)
//    public void syncGbXxTempToGbXx() {
//        gbxxTempService.syncGbXxTempToGbXx();
//    }
//
//    /**
//     * 同步工序工装临时表数据至工序工装表
//     */
//    @Autowired
//    private GxGzTempService gxGzTempService;
//
//    //@Scheduled(fixedRate = 1000 * 60 * 2)
//    public void syncGxGzTempToGxGz() {
//        gxGzTempService.syncGxGzTempToGxGz();
//    }
//
//    /**
//     * 同步工序物料消耗临时表数据至工序物料消耗表
//     */
//    @Autowired
//    private GxWlTempService gxWlTempService;
//
//    //@Scheduled(fixedRate = 1000 * 60 * 2)
//    public void syncGxWlTempToGxWl() {
//        gxWlTempService.syncGxWlTempToGxWl();
//    }
//
//    /**
//     * 同步工序焊缝消耗临时表数据至工序焊缝消耗表
//     */
//    @Autowired
//    private GxHfTempService gxHfTempService;
//
//    @Scheduled(fixedRate = 1000 * 60 * 2)
//    public void syncGxHfTempToGxHf() {
//        gxHfTempService.syncGxHfTempToGxHf();
//    }

    /**
     * 补充工艺卡的 CARDNAMEHZ 字段
     * 将工序信息的第一条记录的 CARDNAME 赋值给工艺卡的 CARDNAMEHZ
     */
//    @Scheduled(fixedRate = 1000 * 60 * 1000)
    public void supplementCardNameHz() {
        dgMomFgmPLMgykService.supplementCardNameHz();
    }


}







