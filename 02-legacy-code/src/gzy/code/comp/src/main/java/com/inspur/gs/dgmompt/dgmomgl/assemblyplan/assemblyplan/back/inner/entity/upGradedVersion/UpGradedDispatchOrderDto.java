package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.upGradedVersion;

import lombok.Data;

/**
 * 升版参数
 *
 * @author guozy
 * @date 2025年04月02日 15:59
 */
@Data
public class UpGradedDispatchOrderDto {
    /**
     * 部件订单id
     */
    private String orderId;
    /**
     * 分批订单id
     */
    private String batchComponentOrderId;
    /**
     * 文件号
     */
    private String fileNumbers;
    /**
     * 零件id
     */
    private String componentId;
    /**
     * 当前版本
     */
    private String curVersion;
}
