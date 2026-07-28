package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.*;
import lombok.Data;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

/**
 * @author guozy
 * @title: OutSourcingData
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:35
 */
@Data
public class OutSourcingPlan {
    private String id;
    private String balanceOrderNo;
    private String drawingMsg;
    private String execStatus;
    private String planType;
    private String recipient;
    private String recipientNames;
    private String remark;
    private String workshopld;
    private String preBillStatus;
    private String partsOrderId;
    private String suddenChange = "0";
    private String outSourcingFactory;
    @TypeConversion(query = @Query(source = Timestamp.class,target = Date.class))
    private Date createOnTime;
    @TypeConversion(upsert = @Upsert(association = @Association(sourceName = "OutsourcingData",nodeCode = "OutsourcingData"))
    ,query = @Query(association = @Association(propertyType = PropertyType.COLLECTION,associationBe = true,sourceName = "OutsourcingData",nodeCode = "OutsourcingData"))
    )
    private List<OutSourcingData> outSourcingDataList;
}
