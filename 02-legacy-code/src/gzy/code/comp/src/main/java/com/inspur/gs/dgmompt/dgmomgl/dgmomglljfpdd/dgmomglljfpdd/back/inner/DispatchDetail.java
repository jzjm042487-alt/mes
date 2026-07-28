package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: DispatchDetail
 * @projectName code
 * @Description TODO
 * @date 2023年09月16日 17:57
 */
@Data
public class DispatchDetail {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    @Association
    @TypeConversion(association = @Association(propertyName = "dispatchOrderId"))
    private String dispatchOrderId;
    @Association
    @TypeConversion(association = @Association(propertyName = "dispatchWorkerId"))
    private String dispatchWorkerId;
    @LcpIgnore
    @TypeConversion(ignore = true)
    private String batchComponentOrderId;
    @Association
    @TypeConversion(association = @Association(propertyName = "productionLineId"))
    private String productionLineId;
    @LcpIgnore
    @TypeConversion(ignore = true)
    private String processSerialNumber;
    private String reportStatus = "0";
    private String dispatchType = "1";
    private String processRemark;
    @Association
    @TypeConversion(association = @Association(propertyName = "materialSpecification"))
    private String materialSpecification;
    private String centralizedLocking = "1";
    private String apsGenerate = "0";
    private String MomWorkshopld;
    @Association
    @TypeConversion(association = @Association(propertyName = "teamId"))
    private String teamId;
    @Association
    @TypeConversion(association = @Association(propertyName = "teamClasses"))
    private String teamClasses;
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date dispatchDate = new Date();
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date planEndDate;
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date planDate;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer wasteQty = 0;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer RepairQuantity = 0;
    private BigDecimal reportQty;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer dispatchNumber;
}
