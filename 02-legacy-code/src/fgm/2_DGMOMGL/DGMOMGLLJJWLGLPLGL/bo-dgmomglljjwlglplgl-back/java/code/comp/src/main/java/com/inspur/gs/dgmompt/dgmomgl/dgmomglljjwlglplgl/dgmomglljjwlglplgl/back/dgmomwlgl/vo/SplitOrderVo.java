package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.ComponentBatchOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.Order;
import lombok.Data;

import java.util.List;

@Data
public class SplitOrderVo {
    /**
     * 分批订单id
     */
    private String batchOrderIds;
    private List<Order> orderList;
    private List<ComponentBatchOrder> batchOrderList;
    /**
     * 部件计划id
     */
    private String partorderplanid;
}
