package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @Author sym
 * @name SaveWlDto
 * @title null.java
 * @Date 2025:05:08 14:27:45
 **/
@Data
public class SaveWlDto {
    //标识 0：保存 1：发货
    private String flag;
    //物流主表Id
    private String mainId;
    //转运单号
    private String momTransferNumber;
    //发货单位 ----工厂名称
    private String momDispatcher;
    //发货时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime  momDeliveryTime;
    //发货人 当前登录人
    private String momShipper;
    //发货人ID 当前登录人Id
    private String momShipperID;
    //发货单位ID 外协厂商对应的workShopId---工厂Id
    private String momDispatcherID;
    //收货单位
    private String momConsignee;
    //收货单位ID
    private String momConsigneeID;
    //收货时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime momConsigneeTime;
    //收货人
    private String momConsigneeUser;
    //收货人ID
    private String momConsigneeUserId;
    //发货人签名url
    private String MomShipperUrl;

    //子表明细数据
    private List<SaveWlChildDto> childDtoList;
}
