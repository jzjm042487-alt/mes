package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.dgmomglhqypdmxform_frm;

import lombok.Data;

/**
 * @Author sym 接收前端参数实体
 * @name MainEntity
 * @title null.java
 * @Date 2024:08:26 11:25:51
 **/
@Data
public class MainEntity {
    //子表Id
    private String childId;
    //库存明细Id
    private String kcmxId;
    //盘点数量
    private String momInventoryNumber;
    //实物库存
    private String momPhysicalInventory;
    //盈亏数
    private String profitLossFigures;
    //操作人
    private String momEmployeeId;
    //盘点时间
    private String momInventoryTime;
}
