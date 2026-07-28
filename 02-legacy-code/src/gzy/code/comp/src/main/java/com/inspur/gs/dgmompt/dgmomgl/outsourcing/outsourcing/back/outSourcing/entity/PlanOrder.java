package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Upsert;
import lombok.Data;

import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: OutSourcingData
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:35
 */
@Data
public class PlanOrder {
    /**
     *
     */
    private String id;
    /**
     *
     */
    @TypeConversion(query = @Query(sourceName = "momOrderStatus"),upsert = @Upsert(ignore = true))
    private String orderStatus;
    @TypeConversion(upsert = @Upsert(ignore = true))
    private String materialParseStatus;
    private String momJobNumber;
    private String momPartsDrawingNumber;
    private String momPartsDrawingName;
    private String momProjectName;
    private String MomWorkshopld;
    private String upGradedLog;
    private String ssbjId;
    /**
     *
     */
    private String MonthlyProduct;

    /**
     *
     */
    private String WorkshopDueDate;

    @TypeConversion(query = @Query(source = Timestamp.class,target = Date.class))
    private Date momTowerDate;
    private String MomBy2;

}
