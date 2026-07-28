package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo;

import lombok.Data;

/**
 * 量具检定返回结果实体
 *
 * @Title: MeasuringToolCheckVo.java
 * @Description:
 * @author: sym
 * @date: 2026/1/21 16:03
 */
@Data
public class MeasuringToolCheckVo {
    //库存ID
    private String kcId;
    //库存明细ID
    private String kcmxId;
    //工具ID
    private String toolId;
    //工具名称
    private String momMaterialName;
    //规格
    private String momSpecification;
    //型号
    private String momModelNumber;
    //工具编码
    private String momMaterialCode;
    //工具类型
    private String momMaterialType;
    //唯一编码
    private String momUniqueNumber;
    //是否报废 0：否  1：是
    private String momIsScrapped;
    //借出状态
    private String momLendingStatus;
    //检定时间  yyyy-MM-dd 00:00:00
    private String verificationDate;
    //有效期 yyyy-MM-dd 00:00:00
    private String validityPeriod;
    //借出时间
    private String momDocumentTime;
    //借出人
    private String momApplicant;
    //备注
    private String momNotes;
    //是否已送检（0：未送检 1：已送检）
    private String isSentForInspection;

}
