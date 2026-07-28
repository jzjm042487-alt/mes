package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name QueryMainListVo
 * @title null.java
 * @Date 2025:05:08 10:15:57
 **/
@Data
public class QueryMainListVo {
    //主表ID
    private String MAINID;
    //子表ID
    private String CHILDID;
    //平衡单号
    private String BALANCEORDERNO;
    //转运单号
    private String MOMTRANSFERNUMBER;
    //零件图号
    private String MOMCOMPONENTDRAWING;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMPARTDRAWINGNUMBER;
    //零件名称
    private String MOMPARTNAME;
    //数量
    private BigDecimal MOMNUMBER;
    //关联工序
    private String MOMRELATEDPROCESSES;
    //收货数量
    private BigDecimal MOMRECEIVEDQUANTITY;
    //收货单位
    private String MOMCONSIGNEE;
    //收货单位
    private String MOMCONSIGNEEID;
    //收货时间
    private String MOMCONSIGNEETIME;
    //收货人
    private String MOMCONSIGNEEUSER;
    //发货时间
    private String MOMDELIVERYTIME;
    //发货单位
    private String MOMDISPATCHER;
    //发货单位
    private String MOMDISPATCHERID;
    //物流状态
    private String MOMLOGISTICSSTATUS;
    //发货人
    private String MOMSHIPPER;
    //发货数量
    private BigDecimal MOMSHIPMENTQUANTITY;
    //外协线边库ID
    private String MOMXBKID;
    //工厂ID
    private String WORKSHOPID;
    //工厂名称
    private String MOMFACTORYSHORTNAME;
    //零件ID
    private String COMPONENTGID;
    //订单分批Id
    private String BATCHID;
    //部件订单Id
    private String PARTORDERPLANID;
    //质检检测状态（0：未检测 1：已检测）
    private String QUALITYINSPECTIONSTATUS;
    //派工单Id
    private String DISPATCHERORDERID;
    //发货人签名url
    private String MomShipperUrl;
    //收货人签名url
    private String MomConsigneeUserUrl;
    //检查人
    private String physicalcheckuser;
    //检查人人签名url
    private String checkesignature;
    //是否作废:   0(否),1(是)
    private String SUDDENCHANGEDEL;

}
