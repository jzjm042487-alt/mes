package com.yuejun.dgwebservice.timingTask;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yuejun.config.SerialTaskExecutor;
import com.yuejun.dgwebservice.bean.*;
import com.yuejun.domain.service.*;
import com.yuejun.util.JsonUtils;
import com.yuejun.util.MathUtil;
import com.yuejun.util.RequestEsb;
import com.yuejun.util.XMLUtils;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;


/**
 * @author fgm
 * @create 2022-08-25 9:35
 */
@TimingTaskComponent
public class TimingTask103 {
    @Autowired
    private SerialTaskExecutor serialTaskExecutor;
    @Autowired
    private ComponentListJkService componentListJkService;
    @Autowired
    private DgMomFgmComponentTempService dgMomFgmComponentTempService;
    @Autowired
    private DgMomFgmBzComponentService dgMomFgmBzComponentService;
    @Autowired
    private DgMomFgmBomService dgMomFgmBomService;
    @Autowired
    private DgMomFgmProcessRouteService dgMomFgmProcessRouteService;
    @Autowired
    private DgMomFgmComponentService dgMomFgmComponentService;
    @Autowired
    private PlatformTransactionManager transactionManager;


      //103定时任务汇总；定时任务汇总
     @Scheduled(cron = "0 0 20 * * ?")
      //每天早上8点，中午12点，18点各执行一次;
      //@Scheduled(fixedDelay = 1000 * 60 * 60 * 15)
    public void allTask() {
        //提交到串行队列，按到达顺序逐个执行；立即返回，避免错过本次整点触发
        serialTaskExecutor.submit("【103】allTask", this::doAllTask);
    }

    private void doAllTask() {
        //将接口收到的零件清单，同步到零件清单临时表中;
        executeInNewTransaction("【103】将接口收到的零件清单同步到临时表失败，继续执行下一步", this::getComponentListDCJ);
        //零件清单临时表转正式表;
        executeInNewTransaction("【103】零件清单临时表转正式表失败，继续执行下一步", this::tempComponentListToComponentList103);
        //外协外委
        executeInNewTransaction("【103】外协外委处理失败，继续执行下一步", this::wxww);
        //零件清单转Bom表
        executeInNewTransaction("【103】零件清单转BOM表失败，继续执行下一步", this::componentListToBom);
        //根据Bom,生成工艺路线主表
        executeInNewTransaction("【103】根据BOM生成工艺路线主表失败，继续执行下一步", this::toGenerateProcessRoute);
        //查找文件号
        executeInNewTransaction("【103】查找文件号失败", this::toMomFindMomFileNumbers103);
    }

    private void executeInNewTransaction(String errorMessage, Runnable task) {
        TransactionTemplate transactionTemplate = new TransactionTemplate(transactionManager);
        transactionTemplate.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRES_NEW);
        try {
            transactionTemplate.execute(status -> {
                task.run();
                return null;
            });
        } catch (Exception e) {
            System.out.println("==================" + errorMessage + "======================" + new Date());
            e.printStackTrace();
        }
    }


//
//
//
//    /**
//     * 抽取文件汇总数据
//     * 全量数据
//     * 已处理0925
//     */
////    @Scheduled(fixedRate = 1000 * 60 * 60 * 8)
////    public void getFileSummary(){
////        fileSummaryJkService.extractFileSummary();
////    }
//
//
//    /**
//     * 文件汇总临时数据转正式数据；
//     * 全量数据
//     */
////    @Scheduled(fixedRate = 1000 * 60 * 2)
////    public void tempFileSummaryToFileSummary(){
////        dgMomFgmFileSummaryTempService.tempFileSummaryToFileSummary();
////    }
//
//
//
//    /**
//     *
//     * 抽取工艺流程卡数据
//     * 全量数据
//     *
//     */
////    @Scheduled(fixedRate = 1000 * 60 * 60 * 8)
////    public void getRouteFlow(){
////        routeFlowJKService.extractRouteFlow();
////    }
//
//
//    /**
//     * 工艺流程卡临时数据转正式表；
//     * 指定部件
//     */
////    @Scheduled(fixedRate = 1000 * 60 * 60 * 8)
////    public void tempRouteFlowToRouteFlow(){
////        dgMomFgmProceFlowCardTempService.tempRouteFlowToRouteFlow();
////    }
//
//
////    /**
////     * 零件清单正式表
////     * 查询所有的零件清单，处理材质，规格，长，宽等
////     */
////    //@Scheduled(fixedRate = 1000 *  60 * 60 * 60)
////    public void toComponentListClean(){
////        dgMomFgmComponentService.toComponentListClean();
////    }
//
//
////    /**
////     * 零件清单转标准产品（物料表）
////     */
////    //@Scheduled(fixedRate = 1000 * 60 * 60)
////    public void componentListToBzComponentList(){
////        dgMomFgmBzComponentService.componentListToBzComponentList();
////    }
//
//
//    /**
//     *
//     * 零件清单转Bom表
//     *
//     */
////   @Scheduled(fixedRate = 1000 * 60 * 60 * 8)
////    public void componentListToBom(){
////        dgMomFgmBomService.componentListToBom();
////    }
//
//
//    /**
//     * BOM整理；
//     * 处理管屏下的部分零件进行合并逻辑；
//     * 同一个管屏下，零件类别为‘组件1’的零件进行合并
//     */
//    //@Scheduled(fixedRate = 1000 * 60 * 60 * 8)
//    public void bomToBom(){
//        dgMomFgmBomService.bomToBom();
//    }
//
//
//    /**
//     * 更新零件类型；
//     *  零件类型
//     *  0:自制件
//     *  1:借用件
//     *  2:标准件
//     */
////    @Scheduled(fixedRate = 1000 *  60 * 60)
////    public void toUpdateBomType(){
////        dgMomFgmBomService.toUpdateBomType();
////    }
//
//    /**
//     * 根据Bom,生成工艺路线主表
//     */
////    @Scheduled(fixedRate = 1000 * 10)
////    public void toGenerateProcessRoute(){
////        dgMomFgmProcessRouteService.toGenerateProcessRoute();
////    }
//
//
//
//    /**
//     * 查找文件号；
//     */
////    @Scheduled(fixedRate = 1000 *  60 * 600)
////    public void toFindMomFileNumbers(){
////        dgMomFgmBomService.toFindMomFileNumbers();
////    }
//
//
//
//    /**
//     *
//     * 查找文件号
//     * 103
//     *
//     */
////    @Scheduled(fixedRate = 1000 *  60 * 600)
////    public void toFindMomFileNumbers103(){
////        dgMomFgmBomService.toFindMomFileNumbers103();
////    }
//
//
//
//
//
//
//
//

//
//
//
//    /**
//     * 焊缝焊材信息表
//     * 转换成
//     * 部件焊缝表
//     */
//    //@Scheduled(fixedRate = 1000 *  60 * 60 * 60)
//    public void toGeneratePartWeldAndWeldInfo(){
//        dgMomFgmWeldMaterialService.toGeneratePartWeldAndWeldInfo();
//    }
//
//
//
//    /**
//     * 部件焊缝表
//     * 转
//     * 焊材主表
//     */
//    //@Scheduled(fixedRate = 1000 *  60 * 60 * 60)
//    public void toGenerateWeldInfo(){
//        dgMomFgmPartWeldInfoService.toGenerateWeldAndWeldDetailInfo();
//    }
//
//    /**
//     *
//     * 焊材主表
//     * 转
//     * 焊材明细表
//     */
//    //@Scheduled(fixedRate = 1000 *  60 * 60 * 60)
//    public void toGenerateWeldDetailInfo(){
//        dgMomFgmWeldMainService.toGenerateWeldDetailInfo();
//    }
//
//
//
//
//    /**
//     * 管子工艺流程卡
//     * 处理数据合并问题；
//     */
////    @Scheduled(fixedRate = 1000 *  60 * 60 * 60)
//    public void toPipeProcessTempToPipeProcess(){
//        dgMomPipeProcessTempService.toPipeProcessTempToPipeProcess();
//    }
//
//
//
//    /**
//     *
//     * 获取管子工艺文件号；
//     *
//     */
////    @Scheduled(fixedRate = 1000 *  60 * 60 * 60)
//    public void getPipeProcessWjh(){
//        dgMomPipeProcessCardService.getPipeProcessWjh();
//    }
//
//
//
//    /**
//     * 同步物料信息
//     * MOM->SCADA
//     * ---已联调 1.规格有问题
//     */
//    //@Scheduled(fixedRate = 1000 * 60 * 1)
//    public void momToScadaComponentList(){
//        dgMomFgmBzComponentService.momToScadaComponentList();
//    }
//
//
//    /**
//     * 同步产线信息
//     * MOM->SCADA
//     */
//    //@Scheduled(fixedRate = 1000 * 60 * 1)
//    public void momToScadaLineManagement(){
//        dgMomYjyLineManagementService.momToScadaLineManagement();
//    }
//
//
//    /**
//     * 同步设备台账
//     * MOM->SCADA
//     */
//    //@Scheduled(fixedRate = 1000 * 60 * 1)
//    public void momToScadaSbtz(){
//        dgMomSymxtsjsbtzService.momToScadaSbtz();
//    }
//
//
//    /**
//     * 同步产线值班人员
//     * MOM->SCADA
//     */
//    //@Scheduled(fixedRate = 1000 * 60 * 1)
//    public void momToScadaSchedulingPlan(){
//        dgMomYjySchedulingPlanService.momToScadaSchedulingPlan();
//    }
//
//
//    /**
//     * 处理部件计划的相关参数;
//     * 1.总重量
//     *   数据统计逻辑：
//     *   部件总重量，部件的sumweight字段,顶层零件的重量（sumweight字段）
//     * 2.结算重量
//     *   数据统计逻辑：
//     *   ssbjguid-->sumweight （去除SEQ_NO等于0的），筛选：艺路线（route_line）包含102车间的
//     * 3.报交重量
//     * 4.总工时（h）
//     * 数据统计逻辑：
//     *   部件计划ID--》查询派工单表
//     *   单件工时、准结工时、数量
//     *   合计工时 = 单件工时*数量+准结
//     * 5.车间工时（h）,
//     *   筛选：筛选车间等于102的
//     *   部件计划ID--》查询派工单表
//     *   单件工时、准结工时、数量
//     *   合计工时 = 单件工时*数量+准结
//     * 6.已报工时,
//     * 7.总包数,
//     * 8.发包量,
//     */
////====================================================
////    @Scheduled(fixedRate = 1000 * 60 * 10)
////    public void updateDgMomPartPlan(){
////        dgMomLgPartPlanService.updateDgMomPartPlan();
////    }

    //=======================================================================================================================================================
    //=======================================================================================================================================================
    //=======================================================================================================================================================
    //=======================================================================================================================================================


    /**
     * 将接口收到的零件清单，同步到零件清单临时表中；
     * =========================================处理【101,102,103】============================================================
     */
    //@Scheduled(cron = "0 40 20 * * ?")
    //@Scheduled(fixedRate = 1000 * 60 * 60 * 6)
    public void getComponentListDCJ() {
        System.out.println("================将接口收到的零件清单，同步到零件清单临时表中开始103" + new Date());
        String cj = "103";
        componentListJkService.extractComponentListDCJ(cj, null);
        System.out.println("================将接口收到的零件清单，同步到零件清单临时表中结束103" + new Date());
    }


    /**
     * 零件清单临时表转正式表；
     * =========================================只处理【103】=============================================================
     */
    //@Scheduled(cron = "0 0 21 * * ?")
    //@Scheduled(fixedRate = 1000 * 60 * 60 * 6)
    public void tempComponentListToComponentList103() {
        System.out.println("================零件清单临时表转正式表开始103" + new Date());
        String cj = "103";
        //零件清单临时表转正式表及103车间业务，处理无图问题
        //零件清单正式数据,补充材质，规格，长，宽,零件类别等，并解析出材质，规格，长，宽,零件类别
        dgMomFgmComponentTempService.tempComponentListToComponentList103(cj, null);
        //零件清单转标准产品（物料表）
        dgMomFgmBzComponentService.componentListToBzComponentList(cj, null);
        //获取没有重构的零件清单,把SEQNO字段赋值给UDA2C字段
        dgMomFgmComponentService.zHComponentListWCG(cj);
        System.out.println("================零件清单临时表转正式表结束103" + new Date());
    }


    /**
     * 零件清单转Bom表
     * =========================================只处理【103】============================================================
     */
    //@Scheduled(cron = "0 20 21 * * ?")
    //@Scheduled(fixedRate = 1000 * 60 * 60 * 6)
    public void componentListToBom() {
        System.out.println("==============层级[a]关键字，未转化标准BOM问题【103】开启" + new Date());
        System.out.println("==============层级[a]关键字，未转化标准BOM问题【103】开启" + new Date());
        dgMomFgmBomService.componentListToBomCj();
        System.out.println("==============层级[a]关键字，未转化标准BOM问题【103】开启" + new Date());
        System.out.println("==============层级[a]关键字，未转化标准BOM问题【103】开启" + new Date());
        System.out.println("================零件清单转Bom表开始103" + new Date());
        String cj = "103";
        String th = null;
        dgMomFgmBomService.componentListToBom(cj, th);
        System.out.println("================零件清单转Bom表结束103" + new Date());
        //bomToBom();  //处理管屏下的部分零件进行合并逻辑；同一个管屏下，零件类别为‘组件1’的零件进行合并
        toUpdateBomType(cj); //=========================================通用===============================================
    }


    /**
     * 更新零件类型
     * 零件类型
     * 0:自制件
     * 1:借用件
     * 2:标准件
     * =========================================通用============================================================
     */
    public void toUpdateBomType(String cj) {
        System.out.println("===================更新零件类型开始==============" + new Date());
        dgMomFgmBomService.toUpdateBomType(cj, null);
        System.out.println("===================更新零件类型结束==============" + new Date());
    }

    /**
     * 根据Bom,生成工艺路线主表
     * ==================================================通用===================================================
     */
    //@Scheduled(cron = "0 40 21 * * ?")
    public void toGenerateProcessRoute() {
        System.out.println("================根据Bom,生成工艺路线主表103" + new Date());
        String cj = "103";
        dgMomFgmProcessRouteService.toGenerateProcessRoute(cj, null);
        System.out.println("================根据Bom,生成工艺路线主表103" + new Date());
    }

    /**
     * 查找文件号
     * 针对MOM维护好的一屏一卡
     * 103的管屏是手动维护的（吕霞开发的一屏一卡的工艺流程卡页面）
     * =========================================只处理【103】=============================================================
     */
    //@Scheduled(fixedRate = 1000 * 60 * 68)
    public void toMomFindMomFileNumbers103() {
        System.out.println("================针对MOM维护好的一屏一卡,查找文件号103===================" + new Date());
        String cj = "103";
        dgMomFgmBomService.toMomFindMomFileNumbers103(cj);
        System.out.println("================针对MOM维护好的一屏一卡,查找文件号103===================" + new Date());
    }

    //外协外委
    //@Scheduled(fixedRate = 1000 * 60 * 60 * 6)  //每天早上8点，中午12点，18点各执行一次;
    public void wxww() {
        System.out.println("==================外协外委处理开始======================" + new Date());
        System.out.println("==================外协外委处理开始======================" + new Date());
        dgMomFgmComponentService.findAllComponentList();
        System.out.println("==================外协外委处理结束======================" + new Date());
        System.out.println("==================外协外委处理结束======================" + new Date());
    }


}
