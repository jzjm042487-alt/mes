package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.query;

import lombok.Data;

/**
 * 壁厚检测子列表查询条件
 * @Author sym
 * @name WallThicknessMainQuery
 * @title null.java
 * @Date 2024:11:18 11:29:42
 **/
@Data
public class WallThicknessMainQuery{
    //工号
    private String jobNumber;
    //部件号
    private String partsDrawingNumber;
    //流程号
    private String processNumber;
    //执行状态（0：待执行 1：已执行）
    private String momExecutionStatus;
    //当前页
    private Integer currentPage;
    //每页条数
    private Integer pageSize;
    //  材质/规格
    private String mrl;
    // 0:壁厚 1：硬度
    private String type;
    // 车间Id
    private String momWorkShopId;
}
