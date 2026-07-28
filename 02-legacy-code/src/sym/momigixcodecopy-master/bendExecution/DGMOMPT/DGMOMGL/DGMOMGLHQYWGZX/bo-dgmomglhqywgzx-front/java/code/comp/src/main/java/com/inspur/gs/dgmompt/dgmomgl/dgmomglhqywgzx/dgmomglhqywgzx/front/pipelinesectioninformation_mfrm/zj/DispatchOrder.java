package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.BaseCommonEntity;
import lombok.Data;

/**
 * @author guozy
 * @title: DispatchOrder
 * @date 2023年11月10日 10:43
 */
@Data
public class DispatchOrder extends BaseCommonEntity {
    /**
     * 派工单生产状态(0:未开工,1:已开工,2:已完工,11:已暂停)
     */
    private String productionStatus;
    /**
     * 质检点类型
     *
     */
    private String qcPointType;
    private String processName;
    private String processNo;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 部件订单ID
     */
    private String partOrderPlanId;
    /**
     * 数据所属车间ID
     */
    private String momWorkshopld;
    /**
     * 检验标准ID
     */
    private String inspectionStandardsId;
    /**
     * 抽检质检表单id
     */
    private String spotQcTemplateId;
    /**
     * 专检质检表单id
     */
    private String specialQcTemplateId;
    /**
     * 自检质检表单id
     */
    private String selfQcTemplateId;
    /**
     * 首检质检表单id
     */
    private String firstQcTemplateId;
    /**
     * 互检质检表单id
     */
    private String mutualQcTemplateId;

}
