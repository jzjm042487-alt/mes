package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.momglgzypgdsc.entity;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author guozy
 * @title: BlDispatchOrder
 * @projectName code
 * @Description TODO
 * @date 2023年12月21日 19:00
 */
@Data
public class BlDispatchOrder {
    private String id;
    private String partOrderPlanId;
    private String batchComponentOrderId;
    @TypeConversion(source = BigDecimal.class, target = Integer.class)
    private Integer qty;

    /**
     * 项目名称
     */
    private String projectName;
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


    private String processName;
    private String processContent;
    private String processNo;
    private String batchNo;
    @TypeConversion(source = BigDecimal.class,target = String.class)
    private String wallthick;
    @TypeConversion(source = BigDecimal.class,target = String.class)
    private String diameter;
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
    private String processSerialNumber;
    private String mrl;
    private String xfjk;
    private Integer wasteQty = 0;
}
