package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: DispatchDetail
 * @projectName code
 * @Description TODO
 * @date 2023年09月16日 17:57
 */
@Data
public class DispatchDetailForReport {
    private String dispatchOrderId;
    private String batchComponentOrderId;
    private String processSerialNumber;
    private String materialSpecification;
    private String MomWorkshopld;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer dispatchNumber;
    private String batchNo;
    private String processName;
    private String processNo;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
}
