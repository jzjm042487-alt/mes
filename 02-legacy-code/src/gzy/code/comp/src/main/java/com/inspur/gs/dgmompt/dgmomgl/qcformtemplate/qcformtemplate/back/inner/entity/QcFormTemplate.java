package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.util.List;

/**
 * 质检表单模板
 * @author guozy
 * @title: QcFormTemplate
 * @date 2023年10月04日 13:59
 */
@Data
public class QcFormTemplate {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 模板名称
     */
    private String name;
    /**
     * 表单执行类型(1:检查,2:探伤,3:生产,4:缺陷,5:评片)
     */
    private String performType;
    /**
     * 审批签名(0:否,1:是)
     */
    private String approvalSignature;
    /**
     * 探伤类型ID
     */
    @Association
    @TypeConversion(association = @Association(propertyName = "flawDetecTypeId"))
    private String flawDetecTypeId;
    /**
     * 探伤类型名称
     */
    private String flawDetecTypeName;
    /**
     * 部件类型ID(多个用逗号隔开)
     */
    private String partTypeId;
    /**
     * 部件类型名称(多个用逗号隔开)
     */
    private String partTypeName;
    /**
     * 备注
     */
    private String remark;
    /**
     * 禁用(0:否,1:是)
     */
    private String hasDisable = "0";
    private String momWorkshopId;
    private String hasDisplay="0";
    private String hasArchive="0";
    private String reportUrl;
    /**
     * 检验标准主表
     */
    @TypeConversion(ignore = true)
    @LcpIgnore
    private List<QcStandardMain> qcStandardMains;
}
