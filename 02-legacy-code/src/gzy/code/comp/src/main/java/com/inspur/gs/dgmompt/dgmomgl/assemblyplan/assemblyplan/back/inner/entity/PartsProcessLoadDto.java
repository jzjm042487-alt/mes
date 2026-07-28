package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @projectName code
 * @date 2023年11月14日 14:38
 */
@Data
public class PartsProcessLoadDto {
    /**
     * 工序名
     */
    private String processName;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 开始时间
     */
    @TypeConversion(source = Timestamp.class, target = Date.class)
    private Date currentDate;
    /**
     * 负荷时间
     */
    @TypeConversion(source = BigDecimal.class, target = Integer.class)
    private Integer loadTime;
    /**
     * 负荷量
     */
    @TypeConversion(source = BigDecimal.class, target = Integer.class)
    private Integer loadCapacity;
}
