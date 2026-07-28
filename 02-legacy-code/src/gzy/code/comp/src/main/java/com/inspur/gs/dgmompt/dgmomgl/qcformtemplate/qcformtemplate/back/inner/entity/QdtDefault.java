package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 质检数据模板默认值
 * @author guozy
 * @title: QdtDefault
 * @projectName code
 * @date 2023年10月04日 20:55
 */
@Data
public class QdtDefault {
    /**
     * id
     */
    private String id;
    /**
     * 数据模板ID 前端不传
     */
    @Association
    private String qcDataTemplateId;
    /**
     * 项次ID
     */
    @Association
    private String itemId;
    /**
     * 质检模板-检验标准-项次ID
     */
    @Association
    private String qcTemplateItemId;
    /**
     * 默认值(多个用逗号隔开)
     */
    private String defaultValue;
    /**
     * 技术要求
     */
    private String technicalFile;
    /**
     * 上限值
     */
    private BigDecimal upperLimits;
    /**
     * 下限值
     */
    private BigDecimal lowerLimits;
    /**
     * 精度(小数位)
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer precisionNum;
    /**
     * 是否下拉框显示
     */
    private Boolean downBoxDisplay;
    /**
     * 动态值(0:否,1:是)
     */
    private String dynamicValue;
    /**
     * 数据源
     */
    private String sourceDataId;
    /**
     * 过滤条件名称(多个逗号隔开)
     */
    private String referenceNames;
    /**
     * 数据查询SQL
     */
    private String dataSql;
    private String remark;
    private String hasConclusion;
}
