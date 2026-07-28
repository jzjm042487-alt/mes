package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * 项次
 * @author guozy
 * @title: QcItemGroup
 * @projectName code
 * @date 2023年10月04日 11:29
 */
@Data
public class QcItemForQcFormTemplate {
    /**
     * Id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 项次ID
     */
    @Association
    @TypeConversion(association = @Association(propertyName = "itemId"))
    private String itemId;
    /**
     * 排序号
     */
    private Integer sortNo;
    /**
     * 结果组数
     */
    private Integer resultSetsNum;
    /**
     * 表单模板-检验标准主表ID 前端不用传
     */
    @Association
    @TypeConversion(association = @Association(propertyName = "qcTemplateQcStandardId"))
    private String qcTemplateQcStandardId;
    /**
     * 项次
     */
    @TypeConversion(dataPropertyName = "itemId",association = @Association(propertyName = "itemId",isInstance = true))
    @LcpIgnore
    private QcItem qcItem;
}
