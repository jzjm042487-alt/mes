package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: AssemblyBatchNo
 * @projectName code
 * @Description TODO
 * @date 2023年12月05日 16:08
 */
@Data
public class AssemblyBatchNo {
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
}

