package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.thirdPartyApi.entity;

import lombok.Data;

/**
 * @author LJ
 * @DESC
 * @date 2026/2/4$
 * @see
 */
@Data
public class ShipmentInformation {
    private String part_info_id;//基础部件ID
    private String product_order_number;//部件生产订单号
    private String comp_dispatch_date;//部件发运日期
    private String output_unit;//出产单位
    private String report_ship_status;//报交发运状态
}
