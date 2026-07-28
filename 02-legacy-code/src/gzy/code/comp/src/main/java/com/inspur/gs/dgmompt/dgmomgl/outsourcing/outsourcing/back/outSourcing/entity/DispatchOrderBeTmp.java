package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import lombok.Data;

/**
 * 派工单列表
 *
 * @author guozy
 * @title: DispatchOrder
 * @date 2023年07月04日 11:56
 */
@Data
public class DispatchOrderBeTmp extends BaseDispatchOrderBe {
    /**
     * 工序序号
     */
    private String processSerialNumber;
    private String processNo;

}
