package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: ProjectModeling
 * @projectName code
 * @Description 部件质检建模关联-派工单-质检模板(子)
 * @date 2023年10月19日 16:41
 */
@Data
public class QpmDoQt {
    /**
     * id
     */
    private String id;
    /**
     * 派工单ID
     */
    @Association
    @TypeConversion(dataPropertyName = "dispatchOrderId",association = @Association(propertyName = "dispatchOrderId"))
    private String dispatchOrderId;
    /**
     * 工序序号
     */
    @LcpIgnore
    @TypeConversion(dataPropertyName = "dispatchOrderId",association = @Association(propertyName = "dispatchOrderId_processSerialNumber"))
    private String serialNumber;
    /**
     * 零件图号
     */
    @LcpIgnore
    @TypeConversion(dataPropertyName = "dispatchOrderId",association = @Association(propertyName = "dispatchOrderId_componentDrawingNumber"))
    private String componentDrawingNumber;
    /**
     * 批次号
     */
    @LcpIgnore
    @TypeConversion(dataPropertyName = "dispatchOrderId",association = @Association(propertyName = "dispatchOrderId_batchNo"))
    private String batchNo;
    /**
     * 工序编码
     */
    @LcpIgnore
    @TypeConversion(dataPropertyName = "dispatchOrderId",association = @Association(propertyName = "dispatchOrderId_processNo"))
    private String processCode;
    /**
     * 工序名称
     */
    @LcpIgnore
    @TypeConversion(dataPropertyName = "dispatchOrderId",association = @Association(propertyName = "dispatchOrderId_processName"))
    private String processName;
    /**
     * 质检点类型 0:H/1:W
     */
    @LcpIgnore
    @TypeConversion(dataPropertyName = "dispatchOrderId",association = @Association(propertyName = "dispatchOrderId_qcPointType"))
    private String qcPointType;
    /**
     * 是否匹配(0:未匹配;1:匹配)
     */
    private String hasMatch;
    /**
     * 检验标准ID
     */
    private String qcStandardId;
    /**
     * 专检质检表单id
     */
    private String specialQcTemplateId;
    /**
     * 互检质检表单id
     */
    private String mutualQcTemplateId;
    /**
     * 抽检质检表单id
     */
    private String spotQcTemplateId;
    /**
     * 自检质检表单id
     */
    private String selfQcTemplateId;
    /**
     * 首检质检表单id
     */
    private String firstQcTemplateId;

    /**
     * 部件质检建模关联(主)ID
     */
    private String qcProjectModelId;

}
