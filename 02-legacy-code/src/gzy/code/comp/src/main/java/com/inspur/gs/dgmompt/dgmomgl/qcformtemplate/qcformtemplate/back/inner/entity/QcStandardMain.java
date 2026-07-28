package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.util.List;

/**
 * 质检检验标准主表
 *
 * @author guozy
 * @title: QcFormTemplate
 * @date 2023年10月04日 13:59
 */
@Data
public class QcStandardMain {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 备注
     */
    private String remark;
    /**
     * 质检表单模板ID 前端不用传
     */
    @Association
    @TypeConversion(association = @Association(propertyName = "qcFormTemplateId"))
    private String qcFormTemplateId;
    /**
     * 检验标准(多个以逗号分隔)
     */
    private String qcStandardNames;
    /**
     * 质检表单-检验标准-项次
     */
    @LcpIgnore
    @TypeConversion(ignore = true)
    private List<QcItemForQcFormTemplate> qcItems;
    /**
     * 检验标准列表
     */
    @LcpIgnore
    @TypeConversion(ignore = true)
    private List<QtQsDetail> qtQsDetails;
}
