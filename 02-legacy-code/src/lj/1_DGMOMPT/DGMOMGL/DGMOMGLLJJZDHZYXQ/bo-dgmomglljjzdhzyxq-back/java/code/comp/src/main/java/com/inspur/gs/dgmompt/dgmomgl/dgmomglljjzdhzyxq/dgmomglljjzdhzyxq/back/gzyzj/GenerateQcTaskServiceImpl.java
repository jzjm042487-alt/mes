package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.gzyzj;



import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.gzyzj.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.gzyzj.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.gzyzj.qcTask.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.Date;
import java.util.Objects;

/**
 * @author guozy
 * @title: GenerateQcTaskServiceImpl
 * @projectName code
 * @date 2023年11月10日 10:38
 */
public class GenerateQcTaskServiceImpl extends BaseServiceImpl {
    private Logger logger = LoggerFactory.getLogger(GenerateQcTaskServiceImpl.class);
    private final String PRODUCTION_FINISH_STATUS = "YWG";
    /**
     * 通过派工单ID,生成普通质检任务
     * @param dispatchOrderId 派工单ID
     */
    public void generateNormalQcTask(String dispatchOrderId) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                DispatchOrder dispatchOrder = getById(dispatchOrderId, NameSpaceEnum.dispatchOrder, new BaseConverter<DispatchOrder>(){});
                if (dispatchOrder == null) {
                    throw new RuntimeException("通过派工单ID["+ dispatchOrderId +"],查询不到派工单数据.");
                }
                String productionStatus = dispatchOrder.getProductionStatus();
                if (!PRODUCTION_FINISH_STATUS.equals(productionStatus)) {
                    throw new RuntimeException("当前派工单还未完工,当前报工状态值为:" +productionStatus);
                }
                //暂只生成专检质检任务
                String specialQcTemplateId = dispatchOrder.getSpecialQcTemplateId();
                String inspectionStandardsId = dispatchOrder.getInspectionStandardsId();
                QcStandard qcStandard = getById(inspectionStandardsId, NameSpaceEnum.DGMOMGLYJYZZJY,new BaseConverter<QcStandard>(){});
                QcFormTemplate qcFormTemplate = getById(specialQcTemplateId, NameSpaceEnum.QcFormTemplate,new BaseConverter<QcFormTemplate>(){});
                if (Objects.isNull(qcStandard) || Objects.isNull(qcFormTemplate)) {
                    logger.error("未生成质检任务,查询出该派工单的专检质检表单或者检验标准配置为空,派工单ID：{},专检质检表单ID：{},检验标准ID：{}",dispatchOrderId,specialQcTemplateId,inspectionStandardsId);
                    return;
                }
                QcTask qcTaskFromDb = getOneByEntityFilter(NameSpaceEnum.WeldQcTask, getEntityFilter(Arrays.asList("dispatchOrderId","qcFormTemplateId","qcStandardId"), Arrays.asList(dispatchOrderId,specialQcTemplateId,inspectionStandardsId)),new BaseConverter<QcTask>(){});
                if (!Objects.isNull(qcTaskFromDb)) {
                    logger.error("该生成质检任务已存在,已忽略生成,派工单ID：{},专检质检表单ID：{},检验标准ID：{}",dispatchOrderId,specialQcTemplateId,inspectionStandardsId);
                    return;
                }
                QcTask qcTask = buildQcTask(dispatchOrder);
                qcTask.setQcStandardName(qcStandard.getName());
                qcTask.setQcFormTemplateName(qcFormTemplate.getName());
                save(qcTask, NameSpaceEnum.WeldQcTask);
            }
        });
    }

    /**
     * 通过派工单ID,生成探伤质检任务
     * @param weldDetailId 焊缝明细ID
     */
    public void generateWeldQcTask(String weldDetailId) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {

            }
        });
    }

    private QcTask buildQcTask(DispatchOrder dispatchOrder) {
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
        qcTask.setQcFormTemplateId(dispatchOrder.getSpecialQcTemplateId());
        qcTask.setQcPointTypeName("0".equals(dispatchOrder.getQcPointType()) ? "H" : "1".equals(dispatchOrder.getQcPointType()) ? "W" : "未知");
        qcTask.setQcStandardId(dispatchOrder.getInspectionStandardsId());
        return qcTask;
    }
}
