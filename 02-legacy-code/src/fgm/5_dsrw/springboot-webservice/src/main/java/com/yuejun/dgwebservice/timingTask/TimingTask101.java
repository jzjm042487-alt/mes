package com.yuejun.dgwebservice.timingTask;


import com.yuejun.config.SerialTaskExecutor;
import com.yuejun.domain.service.*;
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
public class TimingTask101 {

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




      //101定时任务汇总；定时任务汇总
    @Scheduled(cron = "0 0 18 * * ?")     //每天早上8点，中午12点，18点各执行一次;
    //@Scheduled(fixedDelay = 1000 * 60 * 60 * 6)
    public void allTask() {
        //提交到串行队列，按到达顺序逐个执行；立即返回，避免错过本次整点触发
        serialTaskExecutor.submit("【101】allTask", this::doAllTask);
    }

    private void doAllTask() {
        //将接口收到的零件清单，同步到零件清单临时表中；
        executeInNewTransaction("【101A】将接口收到的零件清单同步到临时表失败，继续执行下一步", this::getComponentListDCJ);
        //零件清单临时表转正式表;重构零件清单；长管含油包管:短管含油包管:
        executeInNewTransaction("【101A】零件清单临时表转正式表失败，继续执行下一步", this::tempComponentListToComponentList103);
        //外协外委
        executeInNewTransaction("【101A】外协外委处理失败，继续执行下一步", this::wxww);
        //零件清单转Bom表
        executeInNewTransaction("【101A】零件清单转BOM表失败，继续执行下一步", this::componentListToBom);
        //根据Bom,生成工艺路线主表
        executeInNewTransaction("【101A】根据BOM生成工艺路线主表失败", this::toGenerateProcessRoute);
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






    //101定时任务处理工时
    @Scheduled(cron = "0 0 12 * * ?")  //每天早上8点，中午12点，18点各执行一次;
    //@Scheduled(fixedDelay = 1000 * 60 * 60 * 2)
    public void gsTask() {
        //提交到串行队列，按到达顺序逐个执行；立即返回，避免错过本次整点触发
        serialTaskExecutor.submit("【101】gsTask", this::doGsTask);
    }

    private void doGsTask() {
        //查询101车间指定部件下的零件,对应的工艺路线明细,处理工时;
        //=============CAPP
        executeInNewTransaction("【101A】CAPP工时处理失败，继续执行PLM工时处理", this::clGs1);
        //查询101车间指定部件下的零件,对应的工艺路线明细,处理工时;
        //=============PLM
        executeInNewTransaction("【101A】PLM工时处理失败", this::clGs2);
    }





    /**
     *  将接口收到的零件清单，同步到零件清单临时表中；
     */
    //@Scheduled(cron = "0 0 18 * * ?")                                                    //每天早上8点，中午12点，18点各执行一次;
    //@Scheduled(fixedRate = 1000 * 60 * 60 * 6)
    public void getComponentListDCJ() {
        System.out.println("==================【101A】将接口收到的零件清单，同步到零件清单临时表中开始======================" + new Date());
        System.out.println("==================【101A】将接口收到的零件清单，同步到零件清单临时表中开始======================" + new Date());
        String cj = "101";
        componentListJkService.extractComponentListDCJ(cj, null);
        System.out.println("==================【101A】将接口收到的零件清单，同步到零件清单临时表中结束======================" + new Date());
        System.out.println("==================【101A】将接口收到的零件清单，同步到零件清单临时表中结束======================" + new Date());
    }


    /**
     * 重构零件清单；
     * 长管含油包管:
     * 短管含油包管:
     * 全量数据
     * bom重构
     * SEQNO:做重构操作，
     * UDA2C:记录原始的SEQNO
     */
    public void tempComponentListToComponentList888() {
        System.out.println("==================【101A】重构零件清单[油包管]开始======================" + new Date());
        System.out.println("==================【101A】重构零件清单[油包管]开始======================" + new Date());
        //长管含油包管: DGMOMPTDGFGMCOMPONENTTEMP
        dgMomFgmComponentTempService.tempComponentListToComponentList111(null);
        //短管含油包管: DGMOMPTDGFGMCOMPONENTTEMP
        dgMomFgmComponentTempService.tempComponentListToComponentList222(null);
        System.out.println("==================【101A】重构零件清单[油包管]结束======================" + new Date());
        System.out.println("==================【101A】重构零件清单[油包管]结束======================" + new Date());
    }


    /**
     * 零件清单临时表转正式表；
     */
    //@Scheduled(cron = "0 20 18 * * ?")                                                    //每天早上8点，中午12点，18点各执行一次;
    //@Scheduled(fixedRate = 1000 * 60 * 60 * 6)
    public void tempComponentListToComponentList103() {
        System.out.println("==================【101A】零件清单临时表转正式表[中途1.处理油包管;2.补充零件长，宽，材质等;3.转标准物料]开始======================" + new Date());
        System.out.println("==================【101A】零件清单临时表转正式表[中途1.处理油包管;2.补充零件长，宽，材质等;3.转标准物料]开始======================" + new Date());
        tempComponentListToComponentList888();
        //把UDA2C和SEQNO互换一下;
        //查询长管油包管，短管油包管；更新数据;-------------------油包管零件类别补充处理
        dgMomFgmComponentTempService.updateComponentTempSQ();
        String cj = "101";
        //零件清单临时表转正式表及103车间业务，处理无图问题
        //零件清单正式数据,补充材质，规格，长，宽,零件类别等，并解析出材质，规格，长，宽,零件类别
        dgMomFgmComponentTempService.tempComponentListToComponentList103(cj, null);
        //零件清单转标准产品（物料表）
        dgMomFgmBzComponentService.componentListToBzComponentList(cj, null);
        //获取没有重构的零件清单,把SEQNO字段赋值给UDA2C字段
        dgMomFgmComponentService.zHComponentListWCG(cj);
        System.out.println("==================【101A】零件清单临时表转正式表[中途1.处理油包管;2.补充零件长，宽，材质等;3.转标准物料]结束======================" + new Date());
        System.out.println("==================【101A】零件清单临时表转正式表[中途1.处理油包管;2.补充零件长，宽，材质等;3.转标准物料]结束======================" + new Date());
    }


    /**
     * 零件清单转Bom表
     * =========================================只处理【103】============================================================
     */
    //@Scheduled(fixedRate = 1000 * 60 * 60 * 6)
    //@Scheduled(cron = "0 40 18 * * ?")                                                    //每天早上8点，中午12点，18点各执行一次;
    public void componentListToBom() {
        System.out.println("==================【101A】零件清单转BOM表开始======================" + new Date());
        System.out.println("==================【101A】零件清单转BOM表开始======================" + new Date());
        String cj = "101";
        String th = null;
        dgMomFgmBomService.componentListToBom(cj, th);
        toUpdateBomType(cj);
        System.out.println("==================【101A】零件清单转BOM表结束======================" + new Date());
        System.out.println("==================【101A】零件清单转BOM表结束======================" + new Date());
    }

    /**
     * 更新零件类型；
     * 零件类型
     * 0:自制件
     * 1:借用件
     * 2:标准件
     */
    public void toUpdateBomType(String cj) {
        dgMomFgmBomService.toUpdateBomType(cj, null);
    }

    /**
     * 根据Bom,生成工艺路线主表
     */
    //@Scheduled(cron = "0 0 19 * * ?")                                                    //每天早上8点，中午12点，18点各执行一次;
    public void toGenerateProcessRoute() {
        System.out.println("==================【101A】根据BOM,生成工艺路线主表开始======================" + new Date());
        System.out.println("==================【101A】根据BOM,生成工艺路线主表开始======================" + new Date());
        String cj = "101";
        dgMomFgmProcessRouteService.toGenerateProcessRoute(cj, null);
        System.out.println("==================【101A】根据BOM,生成工艺路线主表结束======================" + new Date());
        System.out.println("==================【101A】根据BOM,生成工艺路线主表结束======================" + new Date());
    }

    /**
     * 查询101车间指定部件下的零件,对应的工艺路线明细,处理工时;
     * CAPP
     */
    //@Scheduled(cron = "0 0 19 * * ?")
    //@Scheduled(fixedRate = 1000 * 60 * 60 * 6)  //每天早上8点，中午12点，18点各执行一次;
    public void clGs1() {
        System.out.println("==================【101A】工时处理开始======================" + new Date());
        System.out.println("==================【101A】工时处理开始======================" + new Date());
        String cj = "101";
        dgMomFgmProcessRouteService.clGs1(cj, null);
        System.out.println("==================【101A】工时处理结束======================" + new Date());
        System.out.println("==================【101A】工时处理结束======================" + new Date());
    }


    /**
     * 查询101车间指定部件下的零件,对应的工艺路线明细,处理工时;
     * PLM一体化
     */
    //@Scheduled(cron = "0 0 19 * * ?")
//    @Scheduled(fixedRate = 1000 * 60 * 60 * 6)  //每天早上8点，中午12点，18点各执行一次;
    public void clGs2() {
        System.out.println("==================【101A】工时处理开始======================" + new Date());
        System.out.println("==================【101A】工时处理开始======================" + new Date());
        String cj = "101";
        dgMomFgmProcessRouteService.clGs2(cj, null);
        System.out.println("==================【101A】工时处理结束======================" + new Date());
        System.out.println("==================【101A】工时处理结束======================" + new Date());
    }

//    //@Scheduled(fixedRate = 1000 * 60 * 60 * 6)  //每天早上8点，中午12点，18点各执行一次;
//    public void clLsGs() {
//        System.out.println("==================【101A】工时处理开始======================" + new Date());
//        System.out.println("==================【101A】工时处理开始======================" + new Date());
//        String cj = "101";
//        dgMomFgmProcessRouteService.clLsGs(cj,null);
//        System.out.println("==================【101A】工时处理开始结束======================" + new Date());
//        System.out.println("==================【101A】工时处理开始结束======================" + new Date());
//    }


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