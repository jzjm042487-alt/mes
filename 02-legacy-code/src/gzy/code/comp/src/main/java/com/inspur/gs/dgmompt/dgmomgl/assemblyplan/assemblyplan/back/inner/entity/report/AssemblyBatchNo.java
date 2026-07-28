package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.io.Serializable;

/**
 * @author guozy
 * @title: AssemblyBatchNo
 * @projectName code
 * @Description TODO
 * @date 2023年12月05日 16:08
 */
@Data
public class AssemblyBatchNo implements Serializable {
    /**
     * ID
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 装配计划ID
     */
    private String assemblyPlanId;
    private String partsPlanOrderId;
    private String realBatchNo;
    /**
     * 批次号
     */
    private String batchNo;
    private String hasFinishReport;
    private String decorationFinish;
    private String weldingFinish;
}

