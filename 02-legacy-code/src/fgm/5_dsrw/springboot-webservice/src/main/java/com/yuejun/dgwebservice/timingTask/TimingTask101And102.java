package com.yuejun.dgwebservice.timingTask;

import com.yuejun.config.SerialTaskExecutor;
import com.yuejun.domain.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * @author fgm
 * @create 2022-08-25 9:35
 */
@TimingTaskComponent
public class TimingTask101And102 {

    @Autowired
    private SerialTaskExecutor serialTaskExecutor;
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
    private ComponentListService componentListServiceTemp;
    @Autowired
    private DgMomFgmProcessFlowCardService dgMomFgmProcessFlowCardService;
    @Autowired
    private PlatformTransactionManager transactionManager;


    //  //======================================================================通用=========================================
    //定时任务汇总；定时任务汇总 101,102,103,104,106
    @Scheduled(cron = "0 0 23 * * ?")   //每天早上8点，中午12点，18点各执行一次;
    //@Scheduled(initialDelay=1000*10, fixedDelay=1000 * 60 * 65 * 15)
    public void allTask() {
        //提交到串行队列，按到达顺序逐个执行；立即返回，避免错过本次整点触发
        serialTaskExecutor.submit("【公用】allTask", this::doAllTask);
    }

    private void doAllTask() {
        //抽取文件汇总数据
        executeInNewTransaction("【公用】抽取文件汇总数据失败，继续执行下一步", this::getFileSummary);
        //文件汇总临时数据转正式数据
        executeInNewTransaction("【公用】文件汇总临时数据转正式数据失败，继续执行下一步", this::tempFileSummaryToFileSummary);
        //抽取工艺流程卡数据
        executeInNewTransaction("【公用】抽取工艺流程卡数据失败，继续执行下一步", this::getRouteFlow);
        //工艺流程卡临时数据转正式表
        executeInNewTransaction("【公用】工艺流程卡临时数据转正式表失败，继续执行下一步", this::tempRouteFlowToRouteFlow);
        //管子工艺流程卡临时数据转正式表
        executeInNewTransaction("【公用】管子工艺流程卡临时数据转正式表失败，继续执行下一步", this::toPipeProcessTempToPipeProcess);
        //查找文件号
        executeInNewTransaction("【公用】查找文件号失败，继续执行下一步", this::toFindMomFileNumbers);
        //生成工艺路线明细
        executeInNewTransaction("【公用】生成工艺路线明细失败", this::toGenerateProcessRouteMX);
    }

    @Scheduled(cron = "0 0 01 * * ?")
//    @Scheduled(initialDelay=1000*10, fixedDelay=1000 * 60 * 65 * 50)
    public void JYTask() {
        //提交到串行队列，按到达顺序逐个执行；立即返回，避免错过本次整点触发
        serialTaskExecutor.submit("【公用】JYTask", this::doJYTask);
    }

    private void doJYTask() {
        //查找文件号;
        executeInNewTransaction("【借用件文件号】处理失败，继续执行生成工艺路线明细", () -> dgMomFgmBomService.PpFindMomFileNumbers_JY(null));
        //生成工艺路线明细
        executeInNewTransaction("【公用】生成工艺路线明细失败", this::toGenerateProcessRouteMX);
    }



    @Scheduled(cron = "0 0 17 * * ?")   //每天早上8点，中午12点，18点各执行一次;
    //@Scheduled(initialDelay=1000*10, fixedDelay=1000 * 60 * 65)
    public void YTHask() {
        //提交到串行队列，按到达顺序逐个执行；立即返回，避免错过本次整点触发
        serialTaskExecutor.submit("【公用】YTHask", this::doYTHask);
    }

    private void doYTHask() {
        //一体化零件清单转CAPP处理逻辑;
        executeInNewTransaction("【一体化零件清单转CAPP】处理失败，继续执行一体化工艺路线转CAPP", this::toGeneratePlmLjqd);
        //一体化工艺路线转CAPP处理逻辑;
        executeInNewTransaction("【一体化工艺路线转CAPP】处理失败", this::toGeneratePlmGylx);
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


    /**
     * 更新资料齐套的状态
     * materialParseStatus
     * 资料未解析：    0（默认状态）
     * 零件清单已解析  1
     * 工艺路线已解析  2
     * 绑定了零件清单
     */
    @Scheduled(initialDelay = 1000 * 10, fixedDelay = 1000 * 60 * 60 * 6)
    public void findScglDataAndUpdateMaterialParseStatus111() {
        //提交到串行队列，按到达顺序逐个执行；立即返回，避免错过本次触发
        serialTaskExecutor.submit("【公用】findScglDataAndUpdateMaterialParseStatus111", this::doFindScgl111);
    }

    private void doFindScgl111() {
        executeInNewTransaction("【公用】查询资料齐套为【未解析】的生产管理数据,更新零件清单的状态失败", () -> {
            System.out.println("==================【公用】资料齐套未解析状态更新开始【101,102,103】======================" + new Date());
            dgMomFgmComponentService.findScglDataAndUpdateMaterialParseStatus(null);
            System.out.println("==================【公用】资料齐套未解析状态更新结束【101,102,103】======================" + new Date());
        });
    }


    /**
     * ；
     * materialParseStatus
     * 资料未解析：    0（默认状态）
     * 零件清单已解析  1
     * 工艺路线已解析  2
     * 没有绑定了零件清单（每次都查询最新版的零件清单）
     */
    @Scheduled(initialDelay = 1000 * 60 * 2, fixedDelay = 1000 * 60 * 60 * 6)
    public void findScglDataAndUpdateMaterialParseStatus222() {
        //提交到串行队列，按到达顺序逐个执行；立即返回，避免错过本次触发
        serialTaskExecutor.submit("【公用】findScglDataAndUpdateMaterialParseStatus222", this::doFindScgl222);
    }

    private void doFindScgl222() {
        executeInNewTransaction("【公用】查询资料齐套为【零件清单已解析】的生产管理数据,更新零件清单的状态失败", () -> {
            System.out.println("==================【公用】资料齐套零件清单已解析状态更新开始【101,102,103】======================" + new Date());
            dgMomFgmComponentService.findScglDataAndUpdateMaterialParseStatus222(null);
            System.out.println("==================【公用】资料齐套零件清单已解析状态更新结束【101,102,103】======================" + new Date());
        });
    }

















    /**
     * 查询103的所有部件
     * 获取零件清单初始化的最大版本，判断零件清单是否升版
     */
    //@Scheduled(initialDelay = 1000 * 10, fixedDelay = 1000 * 60 * 60 * 6)
    public void findScglDataAndUpdateMaterialParseStatus333() {
        System.out.println("==================【公用】获取零件清单初始化的最大版本，判断零件清单是否升版【101,102,103】开始======================" + new Date());
        System.out.println("==================【公用】获取零件清单初始化的最大版本，判断零件清单是否升版【101,102,103】开始======================" + new Date());
        dgMomFgmComponentService.findScglDataAndUpdateMaterialParseStatus333(null);
        System.out.println("==================【公用】获取零件清单初始化的最大版本，判断零件清单是否升版【101,102,103】结束======================" + new Date());
        System.out.println("==================【公用】获取零件清单初始化的最大版本，判断零件清单是否升版【101,102,103】结束======================" + new Date());
    }



    /**
     * 抽取文件汇总数据
     * 全量数据
     */
    //@Scheduled(initialDelay=1000*10, fixedDelay=1000 * 60 * 60)
    public void getFileSummary() {
        System.out.println("==================【公用】从接口表中抽取文件汇总数据【101,102,103】开始======================" + new Date());
        System.out.println("==================【公用】从接口表中抽取文件汇总数据【101,102,103】开始======================" + new Date());
        fileSummaryJkService.extractFileSummary();
        System.out.println("==================【公用】从接口表中抽取文件汇总数据【101,102,103】结束======================" + new Date());
        System.out.println("==================【公用】从接口表中抽取文件汇总数据【101,102,103】结束======================" + new Date());
    }


    /**
     * 文件汇总临时数据转正式数据；
     * 全量数据多车间兼容
     */
    //@Scheduled(initialDelay=1000*15, fixedDelay=1000 * 60 * 65)
    public void tempFileSummaryToFileSummary() {
        System.out.println("==================【公用】文件汇总临时表转正式表【101,102,103】开始======================" + new Date());
        System.out.println("==================【公用】文件汇总临时表转正式表【101,102,103】开始======================" + new Date());
        dgMomFgmFileSummaryTempService.tempFileSummaryToFileSummary();
        System.out.println("==================【公用】文件汇总临时表转正式表【101,102,103】结束======================" + new Date());
        System.out.println("==================【公用】文件汇总临时表转正式表【101,102,103】结束======================" + new Date());
    }


    /**
     * 抽取工艺流程卡数据
     * 全量数据
     */
    //@Scheduled(initialDelay=1000*20, fixedDelay=1000 * 60 * 70)
    public void getRouteFlow() {
        System.out.println("==================【公用】抽取工艺流程卡数据【101,102,103】开始======================" + new Date());
        System.out.println("==================【公用】抽取工艺流程卡数据【101,102,103】开始======================" + new Date());
        routeFlowJKService.extractRouteFlow(null);
        System.out.println("==================【公用】抽取工艺流程卡数据【101,102,103】结束======================" + new Date());
        System.out.println("==================【公用】抽取工艺流程卡数据【101,102,103】结束======================" + new Date());
    }


    /**
     * 工艺流程卡临时数据转正式表；
     * 指定部件
     */
    //@Scheduled(initialDelay=1000*10, fixedDelay=1000 * 60 * 30)
    public void tempRouteFlowToRouteFlow() {


        System.out.println("==================【公用】工艺流程卡临时表转正式表【101,102,103】开始======================" + new Date());
        System.out.println("==================【公用】工艺流程卡临时表转正式表【101,102,103】开始======================" + new Date());
        dgMomFgmProceFlowCardTempService.tempRouteFlowToRouteFlow(null);
        System.out.println("==================【公用】工艺流程卡临时表转正式表【101,102,103】结束======================" + new Date());
        System.out.println("==================【公用】工艺流程卡临时表转正式表【101,102,103】结束======================" + new Date());


    }


    /**
     * 管子工艺流程卡
     * 处理数据合并问题；
     */
    //@Scheduled(initialDelay=1000*30, fixedDelay=1000 * 60 * 15)
    public void toPipeProcessTempToPipeProcess() {
        System.out.println("==================【公用】管子工艺流程卡转正式表【101,102,103】开始======================" + new Date());
        System.out.println("==================【公用】管子工艺流程卡转正式表【101,102,103】开始======================" + new Date());
        dgMomPipeProcessTempService.toPipeProcessTempToPipeProcess(null);
        System.out.println("==================【公用】管子工艺流程卡转正式表【101,102,103】结束======================" + new Date());
        System.out.println("==================【公用】管子工艺流程卡转正式表【101,102,103】结束======================" + new Date());
    }


    /**
     * 查找文件号；
     * * 0:自制件
     * * 1:借用件
     * * 2:标准件
     */
    //@Scheduled(initialDelay=1000*35, fixedDelay=1000 * 60 * 60 * 2)
    public void toFindMomFileNumbers() {

        System.out.println("====================【公用】查找文件号 1.普通零件的【自制件，借用件，标准件】 2.特殊零件【管子】开始======================" + new Date());
        System.out.println("====================【公用】查找文件号 1.普通零件的【自制件，借用件，标准件】 2.特殊零件【管子】开始======================" + new Date());
        dgMomFgmBomService.toFindMomFileNumbers(null);
        System.out.println("====================【公用】查找文件号 1.普通零件的【自制件，借用件，标准件】 2.特殊零件【管子】结束======================" + new Date());
        System.out.println("====================【公用】查找文件号 1.普通零件的【自制件，借用件，标准件】 2.特殊零件【管子】结束======================" + new Date());

    }


    /**
     * 生成工艺路线明细
     */
    //@Scheduled(initialDelay=1000*10, fixedDelay=1000 * 60 * 65)
    //@Scheduled(cron = "0 0 22 * * ?")
    public void toGenerateProcessRouteMX() {

        System.out.println("==================【公用】生成工艺路线明细表【101,102,103】开始======================" + new Date());
        System.out.println("==================【公用】生成工艺路线明细表【101,102,103】开始======================" + new Date());
        String ssbjguid = null;
        dgMomFgmProcessRouteService.toGenerateProcessRouteMX(ssbjguid, null);
        dgMomFgmProcessRouteService.toGenerateProcessRouteMX103(ssbjguid, null);//103专用
        //处理质检点；
        dgMomFgmProcessRouteService.updateMomqualitypoint();
        System.out.println("==================【公用】生成工艺路线明细表【101,102,103】结束======================" + new Date());
        System.out.println("==================【公用】生成工艺路线明细表【101,102,103】结束======================" + new Date());
    }


    /**
     * 一体化零件清单转CAPP处理逻辑;
     */
    //@Scheduled(initialDelay=1000*10, fixedDelay=1000 * 60 * 65)
    public void toGeneratePlmLjqd() {
        System.out.println("==================【多车间公用】一体化【零件清单】转CAPP处理逻辑开始======================" + new Date());
        System.out.println("==================【多车间公用】一体化【零件清单】转CAPP处理逻辑开始======================" + new Date());
        componentListServiceTemp.PLMtoGenerateLjqd(null, null);
        System.out.println("==================【多车间公用】一体化【零件清单】转CAPP处理逻辑结束======================" + new Date());
        System.out.println("==================【多车间公用】一体化【零件清单】转CAPP处理逻辑结束======================" + new Date());
    }


    /**
     * 一体化工艺路线转CAPP处理逻辑;
     */
    //@Scheduled(initialDelay=1000*10, fixedDelay=1000 * 60 * 65)
    public void toGeneratePlmGylx() {
        System.out.println("==================【多车间公用】一体化【工艺路线】转CAPP处理逻辑开始======================" + new Date());
        System.out.println("==================【多车间公用】一体化【工艺路线】转CAPP处理逻辑开始======================" + new Date());
        dgMomFgmProcessFlowCardService.PLMtoGenerateGYLX(null, null);
        System.out.println("==================【多车间公用】一体化【工艺路线】转CAPP处理逻辑结束======================" + new Date());
        System.out.println("==================【多车间公用】一体化【工艺路线】转CAPP处理逻辑结束======================" + new Date());
    }


//    //    //======================================================================通用========================================


}







