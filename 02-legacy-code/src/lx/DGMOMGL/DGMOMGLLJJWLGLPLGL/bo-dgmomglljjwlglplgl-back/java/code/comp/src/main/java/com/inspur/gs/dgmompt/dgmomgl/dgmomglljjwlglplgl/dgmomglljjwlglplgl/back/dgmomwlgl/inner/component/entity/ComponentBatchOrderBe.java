package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.inner.component.entity;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.Association;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * @author guozy
 * @title: ComponentOrderParam
 * @projectName code
 * @Description TODO
 * @date 2023年10月10日 14:32
 */
@Data
public class ComponentBatchOrderBe {
    private String id;
    private String material;
    private String specification;
    private String leftPolish;
    private String mergeLength;
    private String leftChamfer;
    private String leftInsideBoring;
    private String leftWeld;
    private String leftNecking;
    private String rightPolish;
    private String rightChamfer;
    private String rightInsideBoring;
    private String rightWeld;
    private String rightNecking;
    private BigDecimal outDiameter;
    private BigDecimal wallThickness;
    private BigDecimal lengthNum;
    private Integer qty;
    private Integer componetOrderQty;
    private String MomWorkshopld;
    private String MomDischargeId;
    private String ljlb;
    private String MomBy4;
    private String MomStockDemand;
    @Association
    private String componentOrderId;
    private String componentOrderIds;
    private String orderStatus = "0";
    private String batchNo = "#1";
    private String beginDate =  LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));


    private String momPartsDrawingName;
    private String momJobNumber;
    private String momPartsDrawingNumber;
    private String momProjectName;
    private String componentDrawingNumber;
    private String componentDrawingName;
    private String momPartOrderPlanId;
    /**
     * 是否整体料单（0:是，1: 否）
     */
    private String importType;
}
