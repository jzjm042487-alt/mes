package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.entity;

import lombok.Data;

/**
 * @Author sym
 * @Date 2024:01:04 15:30:43
 **/
@Data
public class ChildDataEntity {

    //零件清单id
    private String momPartList;
    //出库数量
    private String momNumber;
    //报表id
    private String bbId;
    //部件guid
    private String momBJGUID;
    //零件编码
    private String momMaterialCode;
}
