package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.entity;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @Date 2024:01:04 15:30:26
 **/
@Data
public class MainDataEntity {

    //出库单据编号
    private String momOutCode;
    //仓库id
    private String ckId;
    //申请人id
    private String momHandledBy;
    //生产计划id
    private String momProductionPlan;
    //班组id
    private String momTeamId;
    //工号
    private String momJobNumber;
    //部件号
    private String momPartDrawingNo;
    //子表数据
    private List<ChildDataEntity> childDataList;
}
