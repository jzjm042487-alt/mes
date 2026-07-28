package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.dto;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.dto.QueryParamsParentDTO;
import lombok.Data;

/**
 * @Author sym
 * @name QueryMainListDto
 * @title null.java
 * @Date 2025:05:07 16:49:44
 **/
@Data
public class QueryMainListDto extends QueryParamsParentDTO {
    //转运单号
    private String zyCode;
    //平衡单号
    private String phCode;
    //工号
    private String JobNumber;
    //部件号
    private String partNumber;
    //零件图号
    private String componentNumber;
    //收货单位
    private String momConsignee;
    //发货单位
    private String momDispatcher;
    //发货人
    private String momShipper;
    //收货人
    private String momConsigneeUser;
    //物流主表ID
    private String mainId;
    //物流状态0：待收货 1：已收货
    private String status;
}
