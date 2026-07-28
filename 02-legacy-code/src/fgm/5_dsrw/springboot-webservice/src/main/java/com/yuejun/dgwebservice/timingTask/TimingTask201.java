package com.yuejun.dgwebservice.timingTask;

import com.alibaba.fastjson2.JSON;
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
import java.util.*;

/**
 * @author fgm
 * @create 2022-08-25 9:35
 */
@TimingTaskComponent
public class TimingTask201 {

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
    private  DgMomSymxtsjsbtzService dgMomSymxtsjsbtzService;

    @Autowired
    private DgMomYjySchedulingPlanService dgMomYjySchedulingPlanService;

    @Autowired
    private MomMaterialCheckCodingService momMaterialCheckCodingService;

    @Autowired
    private DgMomLgPartPlanService dgMomLgPartPlanService;

    @Autowired
    private DgMomGlclfscglService dgMomGlclfscglService;
    @Autowired
    private PlatformTransactionManager transactionManager;


////////////    //==================================201的定时任务=========================================================


//    //201定时任务汇总；定时任务汇总
    @Scheduled(cron = "0 30 17 * * ?")                                         //每天早上8点，中午12点，18点各执行一次;
   //@Scheduled(initialDelay=1000*10, fixedDelay=1000 * 60 * 30)
    public void allTask() {
        //提交到串行队列，按到达顺序逐个执行；立即返回，避免错过本次整点触发
        serialTaskExecutor.submit("【201】allTask", this::doAllTask);
    }

    private void doAllTask() {
        //将接口收到的零件清单，同步到零件清单临时表中;
        executeInNewTransaction("【201】将接口收到的零件清单同步到临时表失败，继续执行下一步", this::getComponentListDCJ);
        //零件清单临时表转正式表;
        executeInNewTransaction("【201】零件清单临时表转正式表失败，继续执行下一步", this::tempComponentListToComponentList103);
        //零件清单转Bom表
        executeInNewTransaction("【201】零件清单转BOM表失败，继续执行下一步", this::componentListToBom);
        //根据Bom,生成工艺路线主表
        executeInNewTransaction("【201】根据BOM生成工艺路线主表失败", this::toGenerateProcessRoute);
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
     * 将接口收到的零件清单，同步到零件清单临时表中；
     */
    //@Scheduled(cron = "0 20 19 * * ?")
    public void getComponentListDCJ() {
        System.out.println("==================【201】将接口收到的零件清单，同步到零件清单临时表中，并且处理104特殊重构逻辑开始======================" + new Date());
        System.out.println("==================【201】将接口收到的零件清单，同步到零件清单临时表中，并且处理104特殊重构逻辑开始======================" + new Date());
        String cj = "201";
        componentListJkService.extractComponentListDCJ(cj,null);
        System.out.println("==================【201】将接口收到的零件清单，同步到零件清单临时表中，并且处理104特殊重构逻辑结束======================" + new Date());
        System.out.println("==================【201】将接口收到的零件清单，同步到零件清单临时表中，并且处理104特殊重构逻辑结束======================" + new Date());
    }


    /**
     * 零件清单临时表转正式表；
     */
    //@Scheduled(cron = "0 40 19 * * ?")
    public void tempComponentListToComponentList103() {
        System.out.println("==================【201】零件清单临时表转正式表[中途1.补充零件长，宽，材质等;2.转标准物料]开始======================" + new Date());
        System.out.println("==================【201】零件清单临时表转正式表[中途1.补充零件长，宽，材质等;2.转标准物料]开始======================" + new Date());
        String cj = "201";
        //零件清单临时表转正式表及103车间业务，处理无图问题
        //零件清单正式数据,补充材质，规格，长，宽,零件类别等，并解析出材质，规格，长，宽,零件类别
        dgMomFgmComponentTempService.tempComponentListToComponentList103(cj,null);
        //零件清单转标准产品（物料表）
        dgMomFgmBzComponentService.componentListToBzComponentList(cj,null);
        //获取没有重构的零件清单,把SEQNO字段赋值给UDA2C字段
        dgMomFgmComponentService.zHComponentListWCG(cj);
        System.out.println("==================【201】零件清单临时表转正式表[中途1.补充零件长，宽，材质等;2.转标准物料]结束======================" + new Date());
        System.out.println("==================【201】零件清单临时表转正式表[中途1.补充零件长，宽，材质等;2.转标准物料]结束======================" + new Date());
    }


    /**
     * 零件清单转Bom表
     */
    //@Scheduled(cron = "0 0 20 * * ?")
    public void componentListToBom() {
        System.out.println("==================【201】零件清单转BOM表开始======================" + new Date());
        System.out.println("==================【201】零件清单转BOM表开始======================" + new Date());
        String cj = "201";
        dgMomFgmBomService.componentListToBom(cj,null);
        toUpdateBomType(cj);
        System.out.println("==================【201】零件清单转BOM表结束======================" + new Date());
        System.out.println("==================【201】零件清单转BOM表结束======================" + new Date());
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
        System.out.println("==================【201】根据BOM,生成工艺路线主表开始======================" + new Date());
        System.out.println("==================【201】根据BOM,生成工艺路线主表开始======================" + new Date());
        String cj = "201";
        dgMomFgmProcessRouteService.toGenerateProcessRoute(cj,null);
        System.out.println("==================【201】根据BOM,生成工艺路线主表结束======================" + new Date());
        System.out.println("==================【201】根据BOM,生成工艺路线主表结束======================" + new Date());
    }






}







