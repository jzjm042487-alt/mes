package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.entity;

import lombok.Data;

/**
 * @Author sym
 * @Date 2024:01:04 14:35:21
 **/
@Data
public class ComponentQueryEntity {

    //仓库id
    private String ckId;
    //生产订单id
    private String productionOrderId;
    //零件图号
    private String partDrawingNumber;
    //零件名称
    private String compName;
    //工艺路线
    private String processRoute;


}
