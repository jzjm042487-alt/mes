package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * 质检检验标准子表
 * @author guozy
 * @title: QcFormTemplate
 * @date 2023年10月04日 13:59
 */
@Data
public class QtQsDetail {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 检验标准名称
     */
    private String qcStandardName;
    /**
     * 检验标准名ID
     */
    private String qcStandardId;
    /**
     * 表单模板-检验标准主表ID
     */
    @Association
    @TypeConversion(association = @Association(propertyName = "qcTemplateQcStandardId"))
    private String qcTemplateQcStandardId;

}
