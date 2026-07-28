package com.yuejun.dgwebservice.timingTask;

import com.yuejun.config.SerialTaskExecutor;
import com.yuejun.domain.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.Date;


/**
 * @author fgm
 * @create 2022-08-25 9:35
 */
@TimingTaskComponent
public class TimingTask102 {

    private static final Logger log = LoggerFactory.getLogger(TimingTask102.class);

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
    private DgMomGlclfscglService dgMomGlclfscglService;
    @Autowired
    private DgMomPtFgmJcsjwlxhService dgMomPtFgmJcsjwlxhService;
    @Autowired
    private PlatformTransactionManager transactionManager;

////////////==================================102的定时任务=======================================================


    //102定时任务汇总；定时任务汇总
    @Scheduled(cron = "0 0 19 * * ?")                                                    //每天早上8点，中午12点，18点各执行一次;
    //@Scheduled(fixedDelay = 1000 * 60 * 60 * 6)
    public void allTask() {
        //提交到串行队列，按到达顺序逐个执行；立即返回，避免错过本次整点触发
        serialTaskExecutor.submit("【102】allTask", this::doAllTask);
    }

    private void doAllTask() {
        //将接口收到的零件清单，同步到零件清单临时表中;
        executeInNewTransaction("【102】将接口收到的零件清单同步到临时表失败，继续执行下一步", this::getComponentListDCJ);
        //零件清单临时表转正式表;
        executeInNewTransaction("【102】零件清单临时表转正式表失败，继续执行下一步", this::tempComponentListToComponentList103);
        //外协外委
        executeInNewTransaction("【102】外协外委处理失败，继续执行下一步", this::wxww);
        //零件清单转Bom表
        executeInNewTransaction("【102】零件清单转BOM表失败，继续执行下一步", this::componentListToBom);
        //根据Bom,生成工艺路线主表
        executeInNewTransaction("【102】根据BOM生成工艺路线主表失败，继续执行下一步", this::toGenerateProcessRoute);
        //102管屏文件号获取；
        executeInNewTransaction("【102】管屏文件号获取失败", this::toMomFindMomFileNumbersGP);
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
     * 补充部件计划表中的生产和质量的部件类型。
     * 根据 BOM/类型表为部件计划表补全「生产类型」「质量类型」字段。
     * 定时：每 8 小时执行一次（fixedRate = 1000*60*60*8 ms）。
     * 事务与回滚：由 Service 层 {@link DgMomGlclfscglService#momSupplementalPartType()} 的 @Transactional 控制，异常时已执行的更新会回滚。
     */
    @Scheduled(fixedDelay = 1000 * 60 * 60 * 8)
    public void momSupplementalPartType() {
        //提交到串行队列，按到达顺序逐个执行；立即返回，避免错过本次触发
        serialTaskExecutor.submit("【102】momSupplementalPartType", this::doMomSupplementalPartType);
    }

    private void doMomSupplementalPartType() {
        long start = System.currentTimeMillis();
        log.info("【102】更新部件计划表【生产/质量】类型 任务开始");
        try {
            dgMomGlclfscglService.momSupplementalPartType();
            long cost = System.currentTimeMillis() - start;
            log.info("【102】更新部件计划表【生产/质量】类型 任务结束，耗时 {} ms", cost);
        } catch (Exception e) {
            long cost = System.currentTimeMillis() - start;
            log.error("【102】更新部件计划表【生产/质量】类型 任务异常，已耗时 {} ms", cost, e);
            //不再 throw：异常交由 SerialTaskExecutor 统一捕获记录，避免周期任务被调度器永久移除
        }
    }

    /**
     * 102 工序物料消耗解析。
     * 针对管屏工艺路线明细（工序 S811151300），根据 BOM 解析出管圈并生成工序物料消耗记录，同时标记明细已解析。
     * 定时：每 6 小时执行一次（fixedRate = 1000*60*60*6 ms）。需启用时去掉下方 @Scheduled 注释。
     * 事务与回滚：由 Service 层 @Transactional 控制，异常时已执行的写入会回滚。
     */
    @Scheduled(fixedDelay = 1000 * 60 * 60 * 6)
    public void jxwlxh() {
        //提交到串行队列，按到达顺序逐个执行；立即返回，避免错过本次触发
        serialTaskExecutor.submit("【102】jxwlxh", this::doJxwlxh);
    }

    private void doJxwlxh() {
        long start = System.currentTimeMillis();
        log.info("【102】工序物料消耗解析 任务开始");
        try {
            dgMomPtFgmJcsjwlxhService.jxwlxh();
            long cost = System.currentTimeMillis() - start;
            log.info("【102】工序物料消耗解析 任务结束，耗时 {} ms", cost);
        } catch (Exception e) {
            long cost = System.currentTimeMillis() - start;
            log.error("【102】工序物料消耗解析 任务异常，已耗时 {} ms", cost, e);
            //不再 throw：异常交由 SerialTaskExecutor 统一捕获记录，避免周期任务被调度器永久移除
        }
    }







    /**
     * 将接口收到的零件清单，同步到零件清单临时表中；
     */
    //@Scheduled(cron = "0 20 19 * * ?")
    //@Scheduled(fixedRate = 1000 * 60 * 15)
    public void getComponentListDCJ() {
        System.out.println("==================【102】将接口收到的零件清单，同步到零件清单临时表中，并且处理102特殊重构逻辑开始======================" + new Date());
        System.out.println("==================【102】将接口收到的零件清单，同步到零件清单临时表中，并且处理102特殊重构逻辑开始======================" + new Date());
        String cj = "102";
        String th = null;
        componentListJkService.extractComponentListDCJ(cj,th);
        System.out.println("==================【102】将接口收到的零件清单，同步到零件清单临时表中，并且处理102特殊重构逻辑结束======================" + new Date());
        System.out.println("==================【102】将接口收到的零件清单，同步到零件清单临时表中，并且处理102特殊重构逻辑结束======================" + new Date());
    }


    /**
     * 零件清单临时表转正式表；
     */
    //@Scheduled(cron = "0 40 19 * * ?")
    //@Scheduled(fixedRate = 1000 * 60 * 15)
    public void tempComponentListToComponentList103() {
        System.out.println("==================【102】零件清单临时表转正式表[中途1.补充零件长，宽，材质等;2.转标准物料]开始======================" + new Date());
        System.out.println("==================【102】零件清单临时表转正式表[中途1.补充零件长，宽，材质等;2.转标准物料]开始======================" + new Date());
        String cj = "102";
        String th = null;
        //零件清单临时表转正式表及103车间业务，处理无图问题
        //零件清单正式数据,补充材质，规格，长，宽,零件类别等，并解析出材质，规格，长，宽,零件类别
        dgMomFgmComponentTempService.tempComponentListToComponentList103(cj,th);
        //零件清单转标准产品（物料表）
        dgMomFgmBzComponentService.componentListToBzComponentList(cj,th);
        //获取没有重构的零件清单,把SEQNO字段赋值给UDA2C字段
        dgMomFgmComponentService.zHComponentListWCG(cj);
        System.out.println("==================【102】零件清单临时表转正式表[中途1.补充零件长，宽，材质等;2.转标准物料]结束======================" + new Date());
        System.out.println("==================【102】零件清单临时表转正式表[中途1.补充零件长，宽，材质等;2.转标准物料]结束======================" + new Date());
    }


    /**
     *   102管屏文件号获取；
     */
    //@Scheduled(fixedRate = 1000 * 60 * 15)
    public void toMomFindMomFileNumbersGP() {
        System.out.println("================102管屏文件号获取===================");
        System.out.println("================102管屏文件号获取===================");
        String cj = "102";
        dgMomFgmBomService.toMomFindMomFileNumbersGP(cj,null);
        System.out.println("================102管屏文件号获取===================");
        System.out.println("================102管屏文件号获取===================");
    }


    /**
     * 零件清单转Bom表
     */
    //@Scheduled(cron = "0 0 20 * * ?")
    //@Scheduled(fixedRate = 1000 * 60 * 60 * 6)
    public void componentListToBom() {
        System.out.println("==================【102】零件清单转BOM表开始======================" + new Date());
        System.out.println("==================【102】零件清单转BOM表开始======================" + new Date());
        String cj = "102";
        dgMomFgmBomService.componentListToBom(cj,null);
        toUpdateBomType(cj);
        System.out.println("==================【102】零件清单转BOM表结束======================" + new Date());
        System.out.println("==================【102】零件清单转BOM表结束======================" + new Date());
    }

    /**
     * 更新零件类型；
     * 零件类型
     * 0:自制件
     * 1:借用件
     * 2:标准件
     */
    public void toUpdateBomType(String cj) {
        dgMomFgmBomService.toUpdateBomType(cj,null);
    }

    /**
     * 根据Bom,生成工艺路线主表
     */
    //@Scheduled(cron = "0 20 20 * * ?")
    public void toGenerateProcessRoute() {
        System.out.println("==================【102】根据BOM,生成工艺路线主表开始======================" + new Date());
        System.out.println("==================【102】根据BOM,生成工艺路线主表开始======================" + new Date());
        String cj = "102";
        dgMomFgmProcessRouteService.toGenerateProcessRoute(cj,null);
        System.out.println("==================【102】根据BOM,生成工艺路线主表结束======================" + new Date());
        System.out.println("==================【102】根据BOM,生成工艺路线主表结束======================" + new Date());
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































//
//    /**
//     * 查找文件号
//     * 针对MOM维护好的一屏一卡
//     * 103的管屏是手动维护的（吕霞开发的一屏一卡的工艺流程卡页面）
//     * =========================================只处理【103】=============================================================
//     */
//    @Scheduled(fixedRate = 1000 * 60 * 15)
//    public void toMomFindMomFileNumbers103() {
//        System.out.println("================针对MOM维护好的一屏一卡,查找文件号===================");
//        System.out.println("================针对MOM维护好的一屏一卡,查找文件号===================");
//        String cj = "102";
//        dgMomFgmBomService.toMomFindMomFileNumbers103(cj);
//        System.out.println("================针对MOM维护好的一屏一卡,查找文件号===================");
//        System.out.println("================针对MOM维护好的一屏一卡,查找文件号===================");
//    }










}







