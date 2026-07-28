package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @date 2023年11月13日 19:27
 */
@Data
public class ReportRecord {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    @Association
    @TypeConversion(dataPropertyName = "MomClassesId",association = @Association(associationBe = false))
    private String MomClassesId;
    private String momCompletedQuantNo;
    @Association
    @TypeConversion(dataPropertyName = "MomDispatchOrder",association = @Association(associationBe = false))
    private String MomDispatchOrder;
    @Association
    @TypeConversion(dataPropertyName = "MomDispatchOrderDetail",association = @Association(associationBe = false))
    private String MomDispatchOrderDetail;
    @Association
    @TypeConversion(dataPropertyName = "MomProductionLine",association = @Association(associationBe = false))
    private String MomProductionLine;
    @Association
    @TypeConversion(dataPropertyName = "MomComponentOrderId",association = @Association(associationBe = false))
    private String MomComponentOrderId;
    private String momHeaderCode;
    private String momTailCode;
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date momEndTime;

}
