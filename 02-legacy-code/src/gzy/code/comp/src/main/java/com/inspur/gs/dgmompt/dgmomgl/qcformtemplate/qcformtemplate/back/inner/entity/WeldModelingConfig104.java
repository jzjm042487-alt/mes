package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling.QcTask;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

/**
 * @author guozy
 * @date 2023年11月10日 10:43
 */
@Data
public class WeldModelingConfig104 {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 部件订单ID
     */
    private String partsOrderId;
    private String pName;
    private String sName;
    private String weldMethod;
    private String pkxs;

    /**
     * 焊缝编号
     */
    private String weldNo;

    /**
     * 母材图号
     */
    private String pDrawing;

    /**
     * 母材材质
     */
    private String pMrl;

    /**
     * 母材规格
     */
    private String pSpec;

    /**
     * 子材图号
     */
    private String sDrawing;

    /**
     * 子材材质
     */
    private String sMrl;

    /**
     * 子材规格
     */
    private String sSpec;

    /**
     * 焊缝数量
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer weldsNumber;

    /**
     * 热处理前UT
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer beforeHtUt;

    /**
     * 热处理前RT
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer beforeHtRt;

    /**
     * 热处理前MT
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer beforeHtMt;
    /**
     * 热处理前PT
     */
    private Integer beforeHtPt;
    /**
     * 热处理前TOFD
     */
    private Integer beforeHtTofd;
    /**
     * 热处理后UT
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer afterHtUt;
    private BigDecimal momLength;
    /**
     * 热处理后RT
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer afterHtRt;
    /**
     * 热处理后MT
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer afterHtMt;
    /**
     * 热处理后PT
     */
    private Integer afterHtPt;
    /**
     * 热处理后TOFD
     */
    private Integer afterHtTofd;
    /**
     * 水压后UT
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer afterWpUt;
    /**
     * 水压后RT
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer afterWpRt;
    /**
     * 水压后PT
     */
    private Integer afterWpPt;
    /**
     * 水压后TOFD
     */
    private Integer afterWpTofd;
    /**
     * 水压后MT
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer afterWpMt;
    /**
     * 备用1
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer spare1;
    /**
     * 备用2
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer spare2;
    /**
     * 备用3
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer spare3;
    /**
     * 备用4
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer spare4;
    /**
     * 焊缝类型
     */
    private String weldTypeName;
    /**
     * 焊缝明细ID
     */
    private String weldDetailId;
    /**
     * 热处理前比例配置
     */
    private String beforeHtDesc;
    /**
     * 热处理后1比例配置
     */
    private String afterHt1Desc;
    /**
     * 热处理后2比例配置
     */
    private String afterHt2Desc;
    /**
     * 热处理后3比例配置
     */
    private String afterHt3Desc;
    /**
     * 热处理后4比例配置
     */
    private String afterHt4Desc;
    /**
     * 热处理后5比例配置
     */
    private String afterHt5Desc;
    /**
     * 水压后比例配置
     */
    private String afterWpDesc;
    /**
     * 母材序号
     */
    private String pSeqNo;
    /**
     * 子材序号
     */
    private String sSeqNo;
    /**
     * 焊缝内容
     */
    private String weldContext;
    /**
     * 提报计划状态(0:未提报,1:已提报)
     */
    private String planStatus;

    /**
     * 热处理前json
     */
    private String beforeHtDescJson;
    /**
     * 热处理后1json
     */
    private String afterHt1DescJson;
    /**
     * 热处理后2json
     */
    private String afterHt2DescJson;
    /**
     * 热处理后3json
     */
    private String afterHt3DescJson;
    /**
     * 热处理后4json
     */
    private String afterHt4DescJson;
    /**
     * 热处理后5json
     */
    private String afterHt5DescJson;
    /**
     * 水压后json
     */
    private String afterWpDescJson;

   public void setPropertyQcTask(List<QcTask> qcTasks){
       qcTasks.forEach(x->{
           x.setBaseMetal(this.pMrl);
           x.setSonMetal(this.sMrl);
           x.setPDrawingNumber(this.pDrawing);
           x.setSDrawinglNumber(this.sDrawing);
           x.setTaskStatus(QcTaskStatus.YPG.status);
           x.setQcTaskType(QcTaskTypeRecord.WELD.status);
           x.setWeldCode(this.weldNo);
           x.setWeldDetailId(this.weldDetailId);
           x.setWeldTypeName(this.weldTypeName);
           x.setWeldProcessName(this.weldContext);
           x.setWeldingMethod(this.weldMethod);
           x.setGroove(this.pkxs);
           if (StringUtils.isNotBlank(this.pName)) {
               x.setPDrawingName(this.pName);
           }
           if (Objects.nonNull(this.momLength)) {
               x.setWeldLength(this.momLength.intValue());
           }
           if (StringUtils.isNotBlank(this.sName)) {
               x.setSDrawingName(this.sName);
           }
           if (StringUtils.isNotBlank(this.sSpec)) {
               parseAndSetBaseMetal(x,this.sSpec,false);
           }
           if (StringUtils.isNotBlank(this.pSpec)) {
               parseAndSetBaseMetal(x,this.pSpec,true);
           }
       });

   }

    private void parseAndSetBaseMetal(QcTask target, String input,boolean base) {
        if (target == null) return;
        if (input == null) input = "";
        String sourceInput = input;
        input = input.trim();

        if (input.equals("/") || input.isEmpty()) {
            return;
        }

        input = input.replaceAll("^[Φφδ]", "").trim();

        String diameter = null;
        String thickness = null;

        if (input.contains("×")) {
            String[] arr = input.split("×");
            if (arr.length == 2) {
                diameter = arr[0].trim();
                thickness = arr[1].trim();
            }
        } else {
            thickness = sourceInput;
        }
        if (base) {
            target.setBaseMetalDiameter(diameter);
            target.setBaseMetalThickness(thickness);
        } else {
            target.setSonMetalDiameter(diameter);
            target.setSonMetalThickness(thickness);
        }
    }
}
