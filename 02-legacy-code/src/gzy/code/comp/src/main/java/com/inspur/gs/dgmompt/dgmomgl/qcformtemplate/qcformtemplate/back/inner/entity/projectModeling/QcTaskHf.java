package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTaskHf {
    /**
     * 焊缝ID
     */
    private String weldId;
    private String pDrawingNumber;
    private String sDrawingNumber;
    /**
     * 母材零件名称
     */
    private String pDrawingName;
    /**
     * 子材零件名称
     */
    private String sDrawingName;
    /**
     * 焊缝明细ID
     */
    private String weldDetailId;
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
    private String assemblyBatchNo;
    /**
     * 焊缝条数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer weldTotalNum;

    /**
     * 母材ID(零件清单)
     */
    private String baseMetalId;

    /**
     * 子材ID(零件清单)
     */
    private String sonMetalId;
    /**
     * 是否已同步
     */
    private String qcSyncWeld;
    /**
     * 是否已删除
     */
    private String hasDeleted;
    private String processSeqNumber;

}
