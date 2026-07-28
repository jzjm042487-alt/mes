package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.fpis;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: FpisProcess
 * @projectName code
 * @Description TODO
 * @date 2023年10月18日 18:29
 */
@Data
public class FpisProcess {
    /**
     * 数据的ID 新增不传 编辑必传
     */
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
     * 序号
     */
    @TypeConversion(dataPropertyName = "serialNumber")
    private String serialNumber;
    /**
     * 质检点类型 0:H/1:W processId_MomControlPoint
     */
    @LcpIgnore
    @TypeConversion(dataPropertyName = "processId",association = @Association(propertyName = "processId_MomControlPoint"))
    private String qcPointType;

    /**
     * 检验标准ID
     */
    private String qcStandardId;
    /**
     * 检验标准名称
     */
    private String qcStandardName;
    /**
     * 制造标准-工序-检验标准ID
     */
    private String fpisId;
    /**
     * 标准工序模板ID
     */
    private String processTemplateId;
    /**
     * 标准工序模板名称
     */
    private String processTemplateName;
    /**
     * 模版-工序变化(1:新增,2:删除,3:正常(前端不显示新增、删除状态))
     */
    @LcpIgnore
    @TypeConversion(ignore = true)
    private Integer dataStatus = 0;
}
