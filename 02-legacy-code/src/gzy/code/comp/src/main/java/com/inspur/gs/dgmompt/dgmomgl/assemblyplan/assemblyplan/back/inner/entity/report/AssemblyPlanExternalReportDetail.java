package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 *
 * {
 *   "planId": "PROD-20241222-001",
 *   "jobNumber": "119127",
 *   "partDrawingNumber": "60S215MX",
 *   "componentDrawingNumber": "60S215-1-0",
 *   "batchNumber": "BATCH-001",
 *   "processName": "装点",
 *   "reportWorker": "张三",
 *   "reportTime": "2025/12/22 09:05",
 *   "reportParameters": [
 *     {
 *       "attachmentDrawingNumber": "60S215-1-1",
 *       "weldingStartTime": "2025/12/22 08:10",
 *       "weldingEndTime": "2025/12/22 08:25",
 *       "weldingCurrentMax": 125.5,
 *       "weldingCurrentMin": 110.2,
 *       "weldingVoltageMax": 24.8,
 *       "weldingVoltageMin": 22.1,
 *       "weldingSpeedMax": 1.2,
 *       "weldingSpeedMin": 0.8,
 *       "protectiveGasFlowMax": 18.5,
 *       "protectiveGasFlowMin": 15.2,
 *       "weldingMaterialInspectionNumber": "M20241222001"
 *     }
 *   ]
 * }
 *
 * @author guozy
 * @title: AssemblyProcess
 * @projectName code
 * @Description TODO
 * @date 2023年12月05日 16:08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssemblyPlanExternalReportDetail {
    private String id;
    private String attachmentDrawingNumber;
    private String weldingStartTime;
    private String weldingEndTime;
    private String weldingMaterialInspectionNumber;
    private BigDecimal weldingCurrentMax;
    private BigDecimal weldingCurrentMin;
    private BigDecimal weldingVoltageMax;
    private BigDecimal weldingVoltageMin;
    private BigDecimal weldingSpeedMax;
    private BigDecimal weldingSpeedMin;
    private BigDecimal protectiveGasFlowMax;
    private BigDecimal protectiveGasFlowMin;
}
