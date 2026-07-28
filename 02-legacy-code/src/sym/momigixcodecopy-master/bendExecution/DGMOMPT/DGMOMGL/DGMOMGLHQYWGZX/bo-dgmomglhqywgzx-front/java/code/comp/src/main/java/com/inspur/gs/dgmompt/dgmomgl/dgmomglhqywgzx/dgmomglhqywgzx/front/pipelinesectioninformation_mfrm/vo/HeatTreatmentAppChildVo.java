package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

/**
 * @Author sym
 * @name HeatTreatmentAppChildVo
 * @title null.java
 * @Date 2024:04:09 11:00:29
 **/
@Data
public class HeatTreatmentAppChildVo {
    //热处理炉次明细表id
    private String id;
    //热处理层号
    private String MomLayerNumber;
    //在制品Id
    private String MomXBKId;
    //热处理数量
    private String MomHeatTreatmentNum;
    //派工单Id
    private String MomDispatcherOrderId;
    //派工单详情id
    private String MomDispatcherDetailId;
    //样式编号
    private String MomStyleNumber;
    //工号
    private String MomJobNumber;
    //部件号
    private String partNumber;
    //零件图号
    private String compNumber;
    //抽检管屏
    private String momSpotCheckScreen;
    //位置
    private String momPosition;
    //材质
    private String momMaterial;
    //规格
    private String momSpecifications;
    //数据状态 false：不删除 true：删除
    private Boolean momDataState;
    //批次号
    private String batchNo;
    //物料形式
    private String materialForm;
    //是否合格（0：不合格 1：合格）
    private String isQualified;

}
