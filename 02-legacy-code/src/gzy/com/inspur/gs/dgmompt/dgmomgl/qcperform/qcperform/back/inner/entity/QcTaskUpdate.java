package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTaskUpdate {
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
     * 探伤节点
     */
    private String flawNode;
    /**
     * 探伤方式
     */
    private String flawType;
    /**
     * 实际探伤方式
     */
    private String actualFlawType;
    /**
     * 母材材质
     */
    private String baseMetal;
    /**
     * 母材外径
     */
    private String baseMetalDiameter;
    /**
     * 母材壁厚
     */
    private String baseMetalThickness;
    /**
     * 子材材质
     */
    private String sonMetal;
    /**
     * 子材外径
     */
    private String sonMetalDiameter;
    /**
     * 子材壁厚
     */
    private String sonMetalThickness;
    /**
     * 坡口形式
     */
    private String groove;
    /**
     * 焊接方法
     */
    private String weldingMethod;
    /**
     * 检验标准ID
     */
    private String qcStandardId;
    /**
     * 检验标准名称
     */
    private String qcStandardName;
    /**
     * 质检表单ID
     */
    private String qcFormTemplateId;
    /**
     * 质检表单名称
     */
    private String qcFormTemplateName;
    /**
     * 抽检比例
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer samplingProportion;
    /**
     * 派工单报工时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date reportTime;
    /**
     * 录入时间
     */
    private Date typeInDate;
    /**
     * 焊缝类型名称
     */
    private String weldTypeName;
    /**
     * 焊缝类型ID
     */
    private String weldTypeId;
    /**
     * 焊缝编号
     */
    private String weldCode;
    /**
     * 焊缝编号合集
     */
    private String weldCodes;
    /**
     * 焊缝条数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer weldTotalNum;
    /**
     * 母材零件图号
     */
    private String pDrawingNumber;
    /**
     * 子材零件图号
     */
    private String sDrawinglNumber;
    /**
     * 母材零件名称
     */
    private String pDrawingName;
    /**
     * 子材零件名称
     */
    private String sDrawingName;
    /**
     * 是否合格(0: 未检,1: 不合格,2: 合格,)
     */
    private String qualified;
}
