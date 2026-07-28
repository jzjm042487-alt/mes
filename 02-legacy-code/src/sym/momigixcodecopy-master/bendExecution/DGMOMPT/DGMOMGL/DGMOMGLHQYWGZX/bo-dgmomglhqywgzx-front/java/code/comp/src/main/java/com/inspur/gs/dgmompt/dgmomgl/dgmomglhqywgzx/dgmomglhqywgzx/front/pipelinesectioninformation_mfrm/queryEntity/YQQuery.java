package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.queryEntity;

import lombok.Data;

/**
 * @Author sym
 * @name YQQuery
 * @title null.java
 * @Date 2024:09:12 16:25:37
 **/
@Data
public class YQQuery {
    //车间
    private String workshop;
    //检测类型
    private String DetectionType;
    //检测类型
    private String LastDetectionTime;
    //有效期
    private String ValidityPeriod;
    //是否超期
    private String MomIsOverdue;
    //仪器编码
    private String TestingInstrumCode;
    //仪器名称
    private String TestingInstrumName;
    //仪器型号
    private String TestingInstrumType;
    //顺序号
    private String MomSerialNumber;
}
