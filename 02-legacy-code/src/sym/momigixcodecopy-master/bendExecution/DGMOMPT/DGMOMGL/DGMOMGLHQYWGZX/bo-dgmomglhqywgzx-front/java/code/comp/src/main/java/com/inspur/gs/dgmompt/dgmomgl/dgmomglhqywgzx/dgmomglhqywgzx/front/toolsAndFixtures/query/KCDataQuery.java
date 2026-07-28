package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.query;

import lombok.Data;

/**
 * @Author sym
 * @name KCDataQuery
 * @title null.java
 * @Date 2024:08:02 14:51:26
 **/
@Data
public class KCDataQuery {
    //工具名称
    private String momMaterialName;
    //工具编码
    private String momMaterialCode;
    //工具类型
    private String momMaterialType;
    //型号
    private String momModelNumber;
    //分类
    private String momType;
    //入库开始时间
    private String rkStartTime;
    //入库结束时间
    private String rkEndTime;
    //货位
    private String hwName;
    //库存是否为0 （0：否 1： 是）
    private String isZero;
    //出库用
    private String type;
    //当前页
    private Integer currentPage;
    //每页条数
    private Integer pageSize;
    //类型（0：工具工装，1：劳保）
    private String momTypeNew;
    //车间ID
    private String cjId;
    //仓库id
    private String ckId;
    //是否需要排序
    private Boolean isSort;
    //最新入库时间排序 降序：DESC  升序：ASC
    private String lastRKTimeSort;
    //最新出库时间排序 降序：DESC  升序：ASC
    private String lastCKTimeSort;
}
