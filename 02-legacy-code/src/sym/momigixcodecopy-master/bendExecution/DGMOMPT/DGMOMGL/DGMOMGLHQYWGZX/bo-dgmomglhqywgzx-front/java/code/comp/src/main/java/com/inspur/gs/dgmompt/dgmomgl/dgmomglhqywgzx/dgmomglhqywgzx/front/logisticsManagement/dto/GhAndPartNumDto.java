package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.dto;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.dto.QueryParamsParentDTO;
import lombok.Data;

/**
 * @Title: GhAndPartNumDto.java
 * @Description:
 * @author: sym
 * @date: 2026/3/23 14:24
 */
@Data
public class GhAndPartNumDto extends QueryParamsParentDTO {

    //主表
    private String id;
    //工号
    private String jobNumber;
    //部件号
    private String partNumber;
    //转运单号
    private String momTransferNumber;
    //零件图号
    private String MomComponentDrawing;

}
