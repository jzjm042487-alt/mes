package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @name HeatTreatmentAppMainVo
 * @title null.java
 * @Date 2024:04:09 10:26:22
 **/
@Data
public class HeatTreatmentAppMainVo {
    //热处理炉次主表id
    private String id;

    //工厂ID
    private String gcId;

    //热处理方式  0：正火 1：回火 2：退火 3：淬火
    private String MomHeatTreatmentMethod;

    //炉设备ID
    private String MomEquipmentId;

    //典卡Id
    private String MomCanonicalCardId;

    //质检任务表单ID  自检Id
    private String MomQCTaskID;

    //热处理状态  0：热处理中 1：热处理完成 2：暂存
    private String MomHeatTreatmentStatus;

    //热处理开始时间
    private String MomHeatTreatmentTime;
    //热处理完成时间
    private String MomCompleteTime;

    //0:102 1:103
    private String flag;

    //子表数据集合
    private List<HeatTreatmentAppChildVo> heatTreatmentAppChildVoList;

    //质检任务ID 专检id
    private String MOMQCTASKIDZJ;

    //数据状态 false：不删除 true：删除
    private Boolean momDataState;


}
