package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: ComponentGroup
 * @projectName code
 * @Description TODO
 * @date 2023年10月19日 19:11
 */
@Data
public class ComponentGroupParam {
    /**
     * 部件订单ID
     */
    private String partOrderId;
    /**
     * 制造标准ID
     */
    private String facStandardId;
    /**
     * 工序标准模板ID、质检点模板ID
     */
    private List<ProcessTemplateAndQcPointTemplateId> ptqptIds;
}
