package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.util.List;

/**
 * 默认值模板展示
 * @author guozy
 * @title: QcItemGroup
 * @projectName code
 * @date 2023年10月04日 11:29
 */
@Data
public class QcDefaultTemplateVo {
    /**
     * 数据模板ID
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 表单执行类型(1:检查,2:探伤,3:生产,4:缺陷,5:评片)
     */
    private String performType;
    /**
     * 部件类型名称
     */
    private String partTypeName;
    /**
     * 质检表单模板名称
     */
    private String qcFormTemplateName;
    /**
     * 数据模板名称
     */
    private String qcDataTemplateName;
    /**
     * 检验标准(多个以逗号分隔)
     */
    private String qcStandardNames;
    private String qcsId;
    /**
     * 备注
     */
    private String remark;
    private String reportUrl;
    /**
     * 默认值列表
     */
    private List<DefaultQcItemVo> qcItemVoList;

}
