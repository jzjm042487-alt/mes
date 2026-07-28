package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

@Data
public class UpdateOrderVo {
    private String oldOrder;
    private String updateOrder;
    /**
     * 派工单id
     */
    private String dispatchorderId;
}
