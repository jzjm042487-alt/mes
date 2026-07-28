package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: ProjectModeling
 * @projectName code
 * @Description 部件质检建模关联-标准工序模板-质检模板(子)
 * @date 2023年10月19日 16:41
 */
@Data
public class QpmQptQt {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 标准工序模板ID
     */
    private String processTemplateId;
    /**
     * 标准工序模板名称
     */
    private String processTemplateName;
    /**
     * 质检模板ID
     */
    private String qcTemplateId;
    /**
     * 质检点模板名称
     */
    private String qcTemplateName;
    /**
     * 部件质检建模关联(主)
     */
    private String qcProjectModelId;

}
