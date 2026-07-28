package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author guozy
 * @title: AssemblyBatchNo
 * @projectName code
 * @Description TODO
 * @date 2023年12月05日 16:08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssemblyBatchNoReport {
    /**
     * 装配计划管屏ID
     */
    private String id;
    /**
     * 装配工序集合
     */
    private List<AssemblyProcessReport> assemblyProcess;
}

