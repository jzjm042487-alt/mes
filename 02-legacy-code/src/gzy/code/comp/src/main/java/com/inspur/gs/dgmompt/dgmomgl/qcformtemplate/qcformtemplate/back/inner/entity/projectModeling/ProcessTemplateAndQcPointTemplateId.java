package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;

import lombok.Data;

/**
 * @author guozy
 * @title: ComponentGroup
 * @projectName code
 * @Description TODO
 * @date 2023年10月19日 19:11
 */
@Data
public class ProcessTemplateAndQcPointTemplateId {
    /**
     * 标准工序模板ID
     */
    private String processTemplateId;
    /**
     * 质检点模板ID
     */
    private String qcPointTemplateId;
}
