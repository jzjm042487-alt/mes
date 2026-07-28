package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name Ids
 * @title null.java
 * @Date 2024:03:25 12:54:13
 **/
@Data
public class Ids {
    //派工单明细id
    private String ID;
    //部件订单id
    private String PARTORDERPLANID;
    //派工单id
    private String DISPATCHERORDERID;
    //零件订单分批id
    private String BATCHCOMPONENTID;
    //零件订单id
    private String COMPONENTID;
    //派工单详情已报数量
    private BigDecimal REPORTQTY;
    //派工单详情派发数量
    private BigDecimal DISPATCHNUMBER;
}
