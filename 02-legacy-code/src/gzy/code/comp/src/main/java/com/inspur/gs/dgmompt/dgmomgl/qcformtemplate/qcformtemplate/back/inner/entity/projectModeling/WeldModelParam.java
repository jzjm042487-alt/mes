package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


import lombok.Data;

/**
 * @author guozy
 * @projectName code
 * @date 2023年10月28日 10:55
 */
@Data
public class WeldModelParam {
    /**
     * 部件订单
     */
    private String partOrderId;
    /**
     * 部件名称
     */
    private String partOrderName;
    /**
     * 是否水压
     */
    private String hasHydraulic;
    private Boolean fixedWelding = false;
    /**
     * 是否常规焊缝同步(非备料)
     */
    private Boolean isConventionalWeld = false;
}
