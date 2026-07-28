package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: User
 * @projectName code
 * @Description TODO
 * @date 2023年10月29日 15:50
 */
@Data
public class BatchOrderVo {
    /**
     * 零件图号
     */
    private List<String> componentDrawingNumbers;
    /**
     * 分批订单
     */
    private List<BatchOrder> batchOrders;
}
