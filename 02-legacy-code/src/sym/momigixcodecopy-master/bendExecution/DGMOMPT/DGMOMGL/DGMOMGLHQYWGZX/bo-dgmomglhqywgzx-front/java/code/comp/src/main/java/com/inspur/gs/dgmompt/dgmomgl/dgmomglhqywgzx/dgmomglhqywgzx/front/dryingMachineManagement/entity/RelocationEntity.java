package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.entity;

import lombok.Data;

/**
 * 移库参数实体
 * @Author sym
 * @name RelocationEntity
 * @title RelocationEntity.java
 * @Date 2024:06:14 11:35:52
 **/
@Data
public class RelocationEntity {
    //仓库名称
    private String ckName;
    //库区名称
    private String kqName;
    //货位名称
    private String hwName;
    //牌号
    private String mark;
    //检验编码
    private String inspectionCode;
    //每页条数
    private Integer pageSize;
    //当前页
    private Integer currentPage;
}
