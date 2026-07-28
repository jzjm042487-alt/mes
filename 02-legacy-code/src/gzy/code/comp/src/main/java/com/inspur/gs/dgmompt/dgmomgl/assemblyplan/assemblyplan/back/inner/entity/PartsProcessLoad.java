package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description 部件工序负荷
 * @date 2023年11月13日 19:27
 */
@Data
public class PartsProcessLoad {
    private String id;
    private String partsPlanOrderId;
    private String workShopId;
    private String componentDrawingNumber;
    private String processName;
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date currentDate;
    /**
     * 负荷量
     */
    private BigDecimal loadCapacity;
    /**
     * 管圈根数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer pipeCoilsNum;
    /**
     * 负荷时间(秒)
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer loadTime;
    private String bendRadius1;
    private String bendRadius2;
    private BigDecimal bendsNum1;
    private BigDecimal bendsNum2;
    private String material;
    private BigDecimal externalDiameter;
    private BigDecimal wallThickness;
    /**
     * 0:否,1:修改,2:新增
     */
    private String balanceInsert;

}
