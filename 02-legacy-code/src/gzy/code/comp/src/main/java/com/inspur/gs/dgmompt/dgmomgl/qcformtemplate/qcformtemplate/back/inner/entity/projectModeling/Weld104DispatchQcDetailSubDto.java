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
public class Weld104DispatchQcDetailSubDto {
    /**
     * 探伤节点
     */
    private String flawNode;
    /**
     * 探伤方式
     */
    private String flawType;
    /**
     * 抽检比例
     */
    private Integer samplingProportion;
    /**
     * 派工单id
     */
    private String dispatchOrderId;

}
