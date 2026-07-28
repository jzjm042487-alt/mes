package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import lombok.Data;

/**
 * 质检数据模板
 * @author guozy
 * @title: QcFormTemplate
 * @date 2023年10月04日 13:59
 */
@Data
public class QcDataTemplateDto {
    /**
     * 表单模板ID
     */
    private String qcFormTemplateId;
    /**
     * 检验标准ID
     */
    private String qcStandardId;
}
