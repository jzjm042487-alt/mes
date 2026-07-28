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
public class Weld104DispatchQcDto {
    /**
     * 派工单id
     */
    private String dispatchOrderId;
    /**
     * 部件订单ID
     */
    private String partOrderPlanId;
    /**
     * 104焊缝配置比例id
     */
    private String weldModelConfigId;
    /**
     * 节点下的派工单
     */
    private List<Weld104DispatchQcDetailSubDto> subDispatchOrders;
}
