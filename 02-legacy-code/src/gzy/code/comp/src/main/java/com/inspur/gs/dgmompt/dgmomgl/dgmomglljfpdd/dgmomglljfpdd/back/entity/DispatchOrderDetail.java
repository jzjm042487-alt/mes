package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.Association;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author guozy
 * @title: PartOrder
 * @projectName code
 * @date 2023年07月27日 17:00
 */
@Data
public class DispatchOrderDetail implements Serializable {
    private String id;
    private String reportStatus = "0";
    private Date dispatchDate = new Date();
    private Date planDate;
    private Date planEndDate;
    private Integer dispatchNumber;
    private Integer partQuantity;
    private Integer isPartChange;
    private String groupNo;
    private String rawMaterial;
    private String sequenceNo;
    private String apsGenerate;
    @Association
    private String materialSpecification;
    @Association
    private String teamId;
    @Association
    private String teamClasses;
    @Association
    private String productionLineId;
    private String cuttingWayId;
    private String cuttingWayDetailId;
    private String isChange;
    private String planType;
    private String jhNo;
    @Association
    private String dispatchOrderId;
    private String MomWorkshopld;
}
