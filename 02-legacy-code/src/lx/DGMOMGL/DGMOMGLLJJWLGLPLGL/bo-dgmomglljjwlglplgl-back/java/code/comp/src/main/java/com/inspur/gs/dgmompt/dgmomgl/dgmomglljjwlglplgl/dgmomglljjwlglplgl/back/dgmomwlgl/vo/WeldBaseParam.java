package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 焊接基础参数
 */
@Data
public class WeldBaseParam {
    /** 焊接基础参数ID */
    private String id;
    /** 父ID（关联报工焊接主表） */
    private String parentId;

//    /** 焊接基础参数对应的实际焊接参数记录列表 */
//    private List<WeldActualParam> weldActualParamList;

    /** 母材1材质规格 */
    private String baseMetal1Spec;
    /** 母材2材质规格 */
    private String baseMetal2Spec;
    /** 焊丝/带，牌号规格 */
    private String weldWireMarkSpec;
    /** 焊丝/带，试验号 */
    private String weldWireTestNo;
    /** 焊剂牌号 */
    private String fluxMark;
    /** 焊剂编号 */
    private String fluxNo;
    /** 焊缝部位 */
    private String weldSeamPosition;
    /** 坡口形式 */
    private String grooveType;
    /** 焊接工艺 */
    private String momwps;
    /** 焊工签名(焊工钢印) */
    private String welderStampSign;
    /** 零、组件图号 */
    private String partAssemblyDrawNo;
    /** 焊接头数 */
    private BigDecimal weldJointNum;
    /** 焊材牌号、规格 */
    private String weldMaterialSpec;
    /** 焊材检验编号 */
    private String weldMaterialCheckNo;
    /** 焊接日期 */
    private String weldDate;
    /** 焊接类型（0：自动焊  1：手工焊） */
    private String weldType;
    /** 实际预热温度 °C */
    private BigDecimal actualPreheatTemp;
    /** 实际焊接电流 A */
    private BigDecimal actualWeldCurrent;
    /** 实际焊接电压 V */
    private BigDecimal actualWeldVoltage;
    /** 表面质量（0：符合  1：不符合） */
    private String surfaceQuality;
}
