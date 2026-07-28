package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.grooveFeeding103.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/16$
 * @see
 */
@Data
public class GrooveFeeding {
    private String id;
    private String bid;
    //工号
    private String momJobNumber;
    //部件集合
    private String momPartDrawNos;
    //零件长度
    private BigDecimal momCompLength;
    //产线名称
    private String momLineName;
    //产线id
    private String momLineId;
    //接长形式
    private String momExtendForm;
    //部件图号
    private String momPartDrawNo;
    //长度
    private BigDecimal momLength;
    //材质
    private String momQuality;
    //规格
    private String momSpecification;
    //未完成数
    private BigDecimal momUncompletedQuantity;
    //完成数
    private BigDecimal momCompletedQuantity;
    //计划数
    private BigDecimal momNumber;
    //下发数
    private BigDecimal momIssuedQuantity;
    //    //左倒角
    private String momLeftChamfer;
    //右倒角
    private String momRightChamfer;
    //集控左坡口
    private String broove_1;
    //集控右坡口
    private String broove_2;
    //创建时间
    private String createTime;
    //是否自动
    private String momAuto;
    //目的地
    private Integer destination;
    //总数
    private BigDecimal total;
}
