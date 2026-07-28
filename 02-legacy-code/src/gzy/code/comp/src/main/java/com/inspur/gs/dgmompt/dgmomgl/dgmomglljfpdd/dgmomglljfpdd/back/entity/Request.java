package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: Request
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 16:57
 */
@Data
public class Request {
    private List<PartOrder> dgOrderVoList;
    private List<Materials> requiredMaterials;
    private List<IncomingInventoryCapacity> incomingInventoryCapacity;//无值
    private List<ProductionSituation> productionSituation;//无值
    private List<EarliestStartTime> earliestStartTime;
    private LongPipelineAllocation longPipelineAllocationConditions;
}
