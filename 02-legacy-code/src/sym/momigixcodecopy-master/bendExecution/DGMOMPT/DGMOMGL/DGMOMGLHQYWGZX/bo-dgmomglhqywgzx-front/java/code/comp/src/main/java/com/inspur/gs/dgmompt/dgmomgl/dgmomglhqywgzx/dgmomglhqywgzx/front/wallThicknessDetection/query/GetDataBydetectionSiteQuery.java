package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.query;

import lombok.Data;

/**
 * 检测部位查询（筒身，管子，端盖，异径管，三通，弯管）
 *
 * @Author sym
 * @name GetDataBydetectionSiteQuery
 * @title null.java
 * @Date 2024:11:19 15:04:42
 **/
@Data
public class GetDataBydetectionSiteQuery {
    //工号
    private String momJobnumber;
    //部件号
    private String momPartNumber;
    //零件图号
    private String momComponentNumber;
    //检测位置（筒身，管子，端盖，异径管，三通，弯管）
    private String detectionSite;
    //标识  0：壁厚 2：硬度
    private String flag ;
    // 车间Id
    private String momWorkShopId;
}
