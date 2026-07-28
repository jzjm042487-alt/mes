package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.qcTask.*;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

/**
 * @author guozy
 * @title: GenerateQcTaskServiceImpl
 * @projectName code
 * @date 2023年11月10日 10:38
 */
public class GenerateQcTaskServiceImpl extends BaseServiceImpl {
    private Logger logger = LoggerFactory.getLogger(GenerateQcTaskServiceImpl.class);
    private final String PRODUCTION_FINISH_STATUS = "YWG";
    private final String FACTORY_SHORT_NAME = "103";
    private String samplingRatioBql = "select cj.id id,cj.MOMPROCESSNAME processName,cj.MOMPROCESSCODE processCode,cj.MOMSAMPLINGRATIO samplingRatio from DGMOMGLLXCJBL.DGMOMGLLXCJBL cj,GCJMSYMGCGL.GCJMSYMGCGL gc where cj.MOMFACTORYID = gc.id and cj.MOMSAMPLINGRATIO is not null and gc.MOMFACTORYSHORTNAME = @factoryShortName and (cj.MOMDATASTATE = '0' or cj.MOMDATASTATE is null) and cj.MOMPROCESSCODE = @processCode and cj.MOMPROCESSNAME = @processName";

    /**
     * 通过派工单ID,生成普通质检任务
     *
     * @param dispatchOrderId 派工单ID
     * @param reportQuantity  报工数量
     */
    public void generateQcTask(String dispatchOrderId, int reportQuantity) throws Exception {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                logger.error("generateQcTask begin...");
                DispatchOrder dispatchOrder = getDispatchOrderById(dispatchOrderId);
                if (dispatchOrder == null) {
                    return;
                }
                String inspectionStandardsId = dispatchOrder.getInspectionStandardsId();
                QcStandard qcStandard = getById(inspectionStandardsId, NameSpaceEnum.DGMOMGLYJYZZJY, new BaseConverter<QcStandard>() {
                });
                if (Objects.isNull(qcStandard)) {
                    logger.error("未生成质检任务,查询出该派工单的检验标准配置为空,派工单ID：{},检验标准ID：{}", dispatchOrderId, inspectionStandardsId);
                    return;
                }
                List<QcTask> qcTasks = new ArrayList<>();
                //专检
                specialQcTaskGenerate(dispatchOrder, qcStandard, qcTasks);
                //抽检
                samplingQcTaskGenerate(dispatchOrder, qcStandard, reportQuantity, qcTasks);
                if (!qcTasks.isEmpty()) {
                    batchSave(qcTasks, NameSpaceEnum.WeldQcTask);
                }
                logger.error("generateQcTask end...");
            }
        });
    }

    public void samplingQcTaskGenerate(DispatchOrder dispatchOrder, QcStandard qcStandard, int reportQuantity, List<QcTask> qts) {
        if (reportQuantity < 1) {
            logger.error("reportQuantity小于1.");
            return;
        }
        String spotQcTemplateId = dispatchOrder.getSpotQcTemplateId();
        QcFormTemplate spotQcFormTemplate = getById(spotQcTemplateId, NameSpaceEnum.QcFormTemplate, new BaseConverter<QcFormTemplate>() {
        });
        if (Objects.isNull(spotQcFormTemplate)) {
            logger.error("抽检表单为空.");
            return;
        }
        List<SamplingQcRatio> samplingQcRatios = bqlQuery(samplingRatioBql, Arrays.asList(NameSpaceEnum.GCJMSYMGCGL, NameSpaceEnum.DGMOMGLLXCJBL), new BaseConvertToList<SamplingQcRatio>(), Arrays.asList("factoryShortName", "processCode", "processName"), Arrays.asList(FACTORY_SHORT_NAME, dispatchOrder.getProcessNo(), dispatchOrder.getProcessName()));
        if (samplingQcRatios.isEmpty()) {
            logger.error("抽检比例查询结果为空.");
            return;
        }
        SamplingQcRatio samplingQcRatio = samplingQcRatios.get(0);
        int samplingRatio = samplingQcRatio.getSamplingRatio();
        List<QcTask> qcTaskFromDbs = getManyByEntityFilter(NameSpaceEnum.WeldQcTask, getEntityFilter(Arrays.asList("dispatchOrderId", "qcFormTemplateId", "qcStandardId"), Arrays.asList(dispatchOrder.getId(), spotQcTemplateId, qcStandard.getId())), new BaseConverter<QcTask>() {
        });
        int remainQcTaskNum = samplingRatio - qcTaskFromDbs.size();
        int realQcTaskNum = reportQuantity > remainQcTaskNum ? remainQcTaskNum : reportQuantity;
        if (realQcTaskNum > 0) {
            for (int i = 0; i < realQcTaskNum; i++) {
                qts.add(getQcTask(dispatchOrder, qcStandard, spotQcFormTemplate));
            }
        }
    }

    public void specialQcTaskGenerate(DispatchOrder dispatchOrder, QcStandard qcStandard, List<QcTask> qcTasks) {
        String specialQcTemplateId = dispatchOrder.getSpecialQcTemplateId();
        QcFormTemplate specialQcFormTemplate = getById(specialQcTemplateId, NameSpaceEnum.QcFormTemplate, new BaseConverter<QcFormTemplate>() {
        });
        if (Objects.isNull(specialQcFormTemplate) || !PRODUCTION_FINISH_STATUS.equals(dispatchOrder.getProductionStatus())) {
            logger.error("未生成质检任务,派工单状态-{},专检-{}.", dispatchOrder.getProductionStatus(), specialQcFormTemplate == null ? "空" : specialQcFormTemplate.getName());
        }
        QcTask qcTaskFromDb = getOneByEntityFilter(NameSpaceEnum.WeldQcTask, getEntityFilter(Arrays.asList("dispatchOrderId", "qcFormTemplateId", "qcStandardId"), Arrays.asList(dispatchOrder.getId(), specialQcTemplateId, qcStandard.getId())), new BaseConverter<QcTask>() {
        });
        if (!Objects.isNull(qcTaskFromDb)) {
            logger.error("该生成质检任务已存在,已忽略生成,派工单ID：{},专检质检表单ID：{},检验标准ID：{}", dispatchOrder.getId(), specialQcTemplateId, qcStandard.getId());
        } else {
            qcTasks.add(getQcTask(dispatchOrder, qcStandard, specialQcFormTemplate));
        }
    }

    @NotNull
    private QcTask getQcTask(DispatchOrder dispatchOrder, QcStandard qcStandard, QcFormTemplate specialQcFormTemplate) {
        QcTask qcTask = buildQcTask(dispatchOrder, specialQcFormTemplate.getId());
        qcTask.setQcStandardName(qcStandard.getName());
        qcTask.setQcFormTemplateName(specialQcFormTemplate.getName());
        return qcTask;
    }

    @NotNull
    public DispatchOrder getDispatchOrderById(String dispatchOrderId) {
        DispatchOrder dispatchOrder = getById(dispatchOrderId, NameSpaceEnum.dispatchOrder, new BaseConverter<DispatchOrder>() {
        });
        return dispatchOrder;
    }


    /**
     * 通过派工单ID,生成探伤质检任务
     *
     * @param weldDetailId 焊缝明细ID
     */
    public void generateWeldQcTask(String weldDetailId) throws Exception {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {

            }
        });
    }

    private QcTask buildQcTask(DispatchOrder dispatchOrder, String templateId) {
        QcTask qcTask = new QcTask();
        qcTask.setReportTime(new Date());
        qcTask.setDispatchOrderId(dispatchOrder.getId());
        qcTask.setQcTaskType(QcTaskTypeRecord.NORMAL.status);
        qcTask.setTaskStatus(QcTaskStatus.DBJ.status);
        qcTask.setJobNumber(dispatchOrder.getJobNumber());
        qcTask.setPartDrawingName(dispatchOrder.getPartsDrawingName());
        qcTask.setPartDrawingNumber(dispatchOrder.getPartsDrawingNumber());
        qcTask.setPDrawingName(dispatchOrder.getComponentDrawingName());
        qcTask.setPDrawingNumber(dispatchOrder.getComponentDrawingNumber());
        qcTask.setProjectName(dispatchOrder.getProjectName());
        qcTask.setQcFormTemplateId(templateId);
        qcTask.setQcPointTypeName("0".equals(dispatchOrder.getQcPointType()) ? "H" : "1".equals(dispatchOrder.getQcPointType()) ? "W" : "未知");
        qcTask.setQcStandardId(dispatchOrder.getInspectionStandardsId());
        return qcTask;
    }
}
