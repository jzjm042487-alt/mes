package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.layout;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author guozy
 * @title: DispatchOrderBe
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 20:37
 */
@Data
public class DispatchOrderBe {
    /**
     * 项目名称
     */
    private String projectName;
    private String xfjk;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 部件名称
     */
    private String partsDrawingName;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    private String id;
    private String batchComponentOrderId;
    private Integer qty;

    private String processName;
    private String processContent;
    private String processNo;
    private BigDecimal singleManHour;
    private BigDecimal quasiManHour;
    private BigDecimal baseTotalManHour;

    private String MomWorkshopld;
    private String planStatus = "0";
    private Date beginDate = new Date();
    private BigDecimal finishedNum = BigDecimal.ZERO;
    private String productionStatus = "0";
    //质检点类型 H、W
    private String qcPointType;
    private Integer wasteQty = 0;

    private String processSerialNumber;;
    private String mrl;
    private String wallthick;
    private String diameter;
    private String partOrderPlanId;
}
