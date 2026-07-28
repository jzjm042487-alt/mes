package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: AssemblyProcess
 * @projectName code
 * @Description TODO
 * @date 2023年12月05日 16:08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssemblyProcessToJk {
    private String planId;
    private String processName;
    private String jobNumber;
    private String partDrawingNumber;
    private String componentDrawingNumber;
    private String batchNumber;
    private String planStartTime;
    private String planEndTime;

}
