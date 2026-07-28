package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class AssemblyPlan {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    private String momWorkshopId;
    private String productionStatus;
    /**
     * 产线ID
     */
    private String lineId;
    /**
     * 日排产量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer dailyDischargeNum;
    /**
     * 完工量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer reportNum = 0;
    /**
     * 产线名称
     */
    private String lineName;
    /**
     * 零件订单ID
     */
    @Association
    @TypeConversion(association = @Association(propertyName = "componentOrderId"))
    private String componentOrderId;

    private String generateType = "1";
    /**
     * 当天
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date currentDate;
    /**
     * 开始时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date beginDate;
    /**
     * 结束时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date endDate;
}
