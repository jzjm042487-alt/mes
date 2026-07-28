package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: AssemblyComponent
 * @projectName code
 * @Description TODO
 * @date 2023年12月05日 16:08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssemblyComponentReport {
    /**
     * 物料消耗ID
     */
    private String id;
    /**
     * 是否匹配
     */
    private String hasMatch = "0";
    /**
     * 需求量(消耗量)
     */
    private Integer consumptionQty;
    /**
     * 线边库条码
     */
    private String xbkQrCode;
    /**
     * 线边库IDs
     */
    private String xbkIds;
}
