package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: User
 * @projectName code
 * @Description TODO
 * @date 2023年10月29日 15:50
 */
@Data
public class BatchOrder {
    /**
     * ID
     */
    private String id;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 材质
     */
    private String material;
    /**
     * 规格
     */
    private String spec;
    /**
     * 弯管信息(json串)
     */
    private String bendContent;
    /**
     * 外径
     */
    @TypeConversion(source = BigDecimal.class,target = String.class)
    private String outDiameter;
    /**
     * 壁厚
     */
    @TypeConversion(source = BigDecimal.class,target = String.class)
    private String wallThickness;

    /**
     * 左磨光
     */
    private String leftPolish;
    /**
     * 左坡口
     */
    private String leftChamfer;
    /**
     * 左内镗
     */
    private String leftInsideBoring;
    /**
     * 右磨光
     */
    private String rightPolish;
    /**
     * 右坡口
     */
    private String rightChamfer;
    /**
     * 右内镗
     */
    private String rightInsideBoring;
}
