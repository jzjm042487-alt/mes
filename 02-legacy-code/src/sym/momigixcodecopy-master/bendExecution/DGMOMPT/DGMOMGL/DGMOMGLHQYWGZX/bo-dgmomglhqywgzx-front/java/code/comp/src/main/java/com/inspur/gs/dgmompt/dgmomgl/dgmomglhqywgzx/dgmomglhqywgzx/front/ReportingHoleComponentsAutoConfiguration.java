package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.service.AssemblyProcessService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.service.impl.AssemblyProcessServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.attachmentWeld.service.AttachmentWeldService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.attachmentWeld.service.impl.AttachmentWeldServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.service.IBakingPlanService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.service.impl.BakingPlanServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.service.CodeFormationService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.service.impl.CodeFormationServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.service.ICommonInterfaceService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.service.impl.CommonInterfaceServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commoncmps.JudgingCompleteness;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.service.IDischargeService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.service.impl.IDischargeServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.service.IDryingMachineManagementService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.service.impl.DryingMachineManagementServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.inventoryTask.service.IInventoryTaskService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.inventoryTask.service.impl.IInventoryTaskImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.service.IlogisticsManagementService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.service.impl.LogisticsManagementServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.service.IMachiningTaskService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.service.impl.IMachiningTaskServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.PartsOutboundService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.impl.PartsOutboundServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service.impl.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.service.IQualityNavigationService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.service.impl.IQualityNavigationServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.service.IQuestionBankService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.questionBank.service.impl.QuestionBankServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.sendMessage.SendMessageService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.service.TaskCancelService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.service.impl.TaskCancelServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.teamAndGroup.service.ITeamAndGroupService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.teamAndGroup.service.impl.TeamAndGroupServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.service.ToolsAndFixturesService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.service.impl.ToolsAndFixturesServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.service.IWallThicknessService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.service.impl.IWallThicknessServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialCraft.service.WeldingMaterialCraftService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialCraft.service.impl.WeldingMaterialCraftImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.service.IWeldingMaterialUnlockingLockSetvice;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.service.impl.WeldingMaterialUnlockingLockImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.reportLossreportoverflow.ReportLossReportOverflowNewService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.reportLossreportoverflow.ReportLossReportOverflowServiceNewImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wtqdfkwh104_frm.ApprovalConfirmationReplyService;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration(proxyBeanMethods = false)
public class ReportingHoleComponentsAutoConfiguration {
    /**
     * 发送消息
     *
     * @return
     */
    @Bean
    public SendMessageService SendMessageService() {
        return new SendMessageService();
    }

    /**
     * 104问题清单车间确认审批回写
     *
     * @return
     */
    @Bean
    public ApprovalConfirmationReplyService ApprovalConfirmationReplyService() {
        return new ApprovalConfirmationReplyService();
    }


    /**
     * 孔组件
     *
     * @return
     */
    @Bean
    public RESTEndpoint ReportingHoleComponentsPoint() {
        ReportingHoleComponentsService holeComponentsService = new ReportingHoleComponentsImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/holeComponents", holeComponentsService);
    }

    /**
     * 弯管
     *
     * @return
     */
    @Bean
    public RESTEndpoint BendReportingServicePoint() {
        BendReportingService bendReportingService = new BendReportingServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/bendReporting", bendReportingService);
    }

    /**
     * 系统集成
     *
     * @return
     */
    @Bean
    public RESTEndpoint SystemIntegrationServicePoint() {
        SystemIntegrationService systemIntegrationService = new SystemIntegrationServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/systemIntegration", systemIntegrationService);
    }

    /**
     * 装配大工序派工报工
     *
     * @return
     */
    @Bean
    public RESTEndpoint AssemblyProcessServicePoint() {
        AssemblyProcessService assemblyProcessService = new AssemblyProcessServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/assemblyProcessService", assemblyProcessService);
    }

    /**
     * 零件出库
     *
     * @return
     */
    @Bean
    public RESTEndpoint PartsOutboundServicePoint() {
        PartsOutboundService partsOutboundService = new PartsOutboundServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/partsOutbound", partsOutboundService);
    }

    /**
     * 任务取消
     *
     * @return
     */
    @Bean
    public RESTEndpoint TaskCancelServicePoint() {
        TaskCancelService taskCancelService = new TaskCancelServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/taskCancel", taskCancelService);
    }

    /**
     * 编码编制
     *
     * @return
     */
    @Bean
    public RESTEndpoint CodeFormationServicePoint() {
        CodeFormationService codeFormationService = new CodeFormationServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/codeFormation", codeFormationService);
    }

    /**
     * 龙门焊
     *
     * @return
     */
    @Bean
    public RESTEndpoint GantryWeldingServicePoint() {
        GantryWeldingService gantryWeldingService = new GantryWeldingServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/gantryWelding", gantryWeldingService);
    }

    /**
     * 热处理
     *
     * @return
     */
    @Bean
    public RESTEndpoint HeatTreatmentServicePoint() {
        HeatTreatmentService heatTreatmentService = new HeatTreatmentServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/heatTreatment", heatTreatmentService);
    }

    /**
     * 烘机管理
     *
     * @return
     */
    @Bean
    public RESTEndpoint DryingMachineManagementServicePoint() {
        IDryingMachineManagementService dryingMachineManagementService = new DryingMachineManagementServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/dryingMachineManagement", dryingMachineManagementService);
    }

    /**
     * 班组小组
     *
     * @return
     */
    @Bean
    public RESTEndpoint TeamAndGroupServicePoint() {
        ITeamAndGroupService teamAndGroupService = new TeamAndGroupServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/teamAndGroup", teamAndGroupService);
    }

    /**
     * 硬度检测
     *
     * @return
     */
    @Bean
    public RESTEndpoint HardnessCheckServicePoint() {
        HardnessCheckService hardnessCheckService = new HardnessCheckServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/hardnessCheck", hardnessCheckService);
    }

    /**
     * 报损报溢
     *
     * @return
     */
    @Bean
    public RESTEndpoint ReportLossReportOverflowServiceNewPoint() {
        ReportLossReportOverflowNewService reportLossReportOverflowServiceNew = new ReportLossReportOverflowServiceNewImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/reportLossReportOverflowServiceNew", reportLossReportOverflowServiceNew);
    }

    /**
     * 工具工装
     *
     * @return
     */
    @Bean
    public RESTEndpoint ToolsAndFixturesServicePoint() {
        ToolsAndFixturesService toolsAndFixturesService = new ToolsAndFixturesServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/toolsAndFixtures", toolsAndFixturesService);
    }

    /**
     * 盘点任务
     *
     * @return
     */
    @Bean
    public RESTEndpoint InventoryTaskImplServicePoint() {
        IInventoryTaskService inventoryTask = new IInventoryTaskImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/inventoryTask", inventoryTask);
    }

    /**
     * 质量导航
     *
     * @return
     */
    @Bean
    public RESTEndpoint QualityNavigationServicePoint() {
        IQualityNavigationService qualityNavigationService = new IQualityNavigationServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/qualityNavigation", qualityNavigationService);
    }

    /**
     * 101壁厚检测
     *
     * @return
     */
    @Bean
    public RESTEndpoint WallThicknessServicePoint() {
        IWallThicknessService wallThicknessService = new IWallThicknessServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/wallThickness", wallThicknessService);
    }

    /**
     * 104排料记录
     *
     * @return
     */
    @Bean
    public RESTEndpoint DischargeServicePoint() {
        IDischargeService dischargeService = new IDischargeServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/discharge", dischargeService);
    }

    /**
     * 物流管理
     *
     * @return
     */
    @Bean
    public RESTEndpoint LogisticsManagementPoint() {
        IlogisticsManagementService logisticsManagementService = new LogisticsManagementServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/logisticsManagement", logisticsManagementService);
    }

    /**
     * 焊材解锁锁定
     *
     * @return
     */
    @Bean
    public RESTEndpoint WeldingMaterialUnlockingLockPoint() {
        IWeldingMaterialUnlockingLockSetvice weldingMaterialUnlockingLock = new WeldingMaterialUnlockingLockImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/weldingMaterialUnlockingLock", weldingMaterialUnlockingLock);
    }

    /**
     * 通用接口
     *
     * @return
     */
    @Bean
    public RESTEndpoint CommonInterfaceServicePoint() {
        ICommonInterfaceService commonInterfaceService = new CommonInterfaceServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/commonInterface", commonInterfaceService);
    }

    /**
     * 题库
     *
     * @return
     */
    @Bean
    public RESTEndpoint QuestionBankServicePoint() {
        IQuestionBankService questionBankService = new QuestionBankServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/questionBankService", questionBankService);
    }

    /**
     * 烘焙计划
     *
     * @return
     */
    @Bean
    public RESTEndpoint BakingPlanServicePoint() {
        IBakingPlanService bakingPlanService = new BakingPlanServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/bakingPlan", bakingPlanService);
    }

    /**
     * 机加任务
     *
     * @return
     */
    @Bean
    public RESTEndpoint MachiningTaskServicePoint() {
        IMachiningTaskService machiningTaskService = new IMachiningTaskServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/machiningTask", machiningTaskService);
    }

    /**
     * 焊材工艺表
     *
     * @return
     */
    @Bean
    public RESTEndpoint WeldingMaterialCraftServicePoint() {
        WeldingMaterialCraftService weldingMaterialCraft = new WeldingMaterialCraftImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/weldingMaterialCraft", weldingMaterialCraft);
    }
    /**
     * 焊材工艺表
     *
     * @return
     */
    @Bean
    public RESTEndpoint AttachmentWeldServicePoint() {
        AttachmentWeldService attachmentWeldService = new AttachmentWeldServiceImpl();
        return new RESTEndpoint("/dgmompt/dgmomgl/v1.0/attachmentWeld", attachmentWeldService);
    }

    /**
     * 判断原材料齐套定时任务构件
     *
     * @return
     */
    @Bean("864ceaf1-e3e3-4e11-8f73-7261908f61da")
    @Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
    public JudgingCompleteness getJudgingCompleteness() {
        return new JudgingCompleteness();
    }


}
