package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.dto;

import lombok.Data;

import java.util.List;

/**
 * 烘焙计划新增主表参数对象
 */
@Data
public class BakingPlanMainDto {
    //单据编号
    private String MomCode;
    //提报人
    private String MomEmployeeID;
    //提报班组
    private String MomTeamGroup;
    //所属仓库
    private String MomWareHouse;
    //单据时间
    private String MomTime;
    //生产订单id
    private String MomProductionManagement;
    //备注
    private String MomNotes;
    //烘焙状态
    private String MomBakingStatus;
    //班次
    private String MomClassesId;
    //模板id
    private String MomTemplateId;

    private List<BakingPlanChildDto> list;


}
