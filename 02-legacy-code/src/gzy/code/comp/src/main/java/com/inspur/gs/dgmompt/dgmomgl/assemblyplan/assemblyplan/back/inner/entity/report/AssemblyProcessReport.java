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
public class AssemblyProcessReport {
    /**
     * 装配计划工序ID
     */
    private String id;
    /**
     * 派工单ID(多个)
     */
    private String dispatchOrderId;
    /**
     * 物料消耗集合
     */
    private List<AssemblyComponentReport> assemblyComponent;
}
