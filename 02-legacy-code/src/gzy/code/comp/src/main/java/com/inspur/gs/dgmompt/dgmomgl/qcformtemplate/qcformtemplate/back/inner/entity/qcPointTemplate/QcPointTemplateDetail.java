package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.qcPointTemplate;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: QcPointTemplate
 * @projectName code
 * @Description TODO
 * @date 2023年10月17日 18:25
 */
@Data
public class QcPointTemplateDetail {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 标准工序模板绑定的工序ID
     */
    @TypeConversion(dataPropertyName = "processId",association = @Association(propertyName = "processId"))
    @Association
    private String processId;
    /**
     * 编码
     */
    @LcpIgnore
    @TypeConversion(dataPropertyName = "processId",association = @Association(propertyName = "processId_MomProcessCode"))
    private String processCode;
    /**
     * 名称
     */
    @LcpIgnore
    @TypeConversion(dataPropertyName = "processId",association = @Association(propertyName = "processId_MomProcessName"))
    private String processName;
    /**
     * 质检点类型 0:H/1:W processId_MomControlPoint
     */
    @LcpIgnore
    @TypeConversion(dataPropertyName = "processId",association = @Association(propertyName = "processId_MomControlPoint"))
    private String qcPointType;
    /**
     * 抽检质检表单id
     */
    @TypeConversion(association = @Association)
    @Association
    private String spotQcTemplateId;
    /**
     * 专检质检表单id
     */
    @TypeConversion(association = @Association)
    @Association
    private String specialQcTemplateId;
    /**
     * 自检质检表单id
     */
    @TypeConversion(association = @Association)
    @Association
    private String selfQcTemplateId;
    /**
     * 首检质检表单id
     */
    @TypeConversion(association = @Association)
    @Association
    private String firstQcTemplateId;
    /**
     * 互检质检表单id
     */
    @TypeConversion(association = @Association)
    @Association
    private String mutualQcTemplateId;
    /**
     * 质检点模板id
     */
    private String qcPointTemplateId;
    /**
     * 模版-工序变化(1:新增,2:删除,3:正常(前端不显示新增、删除状态))
     */
    @LcpIgnore
    @TypeConversion(ignore = true)
    private Integer dataStatus = 0;
}
