package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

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
public class AssemblyProcessToJkDto {
    private String api_id = "AttachmentWeldingTaskIssued";
    private String mineName = "东锅孪生102";
    private List<AssemblyProcessToJk> data;
}
