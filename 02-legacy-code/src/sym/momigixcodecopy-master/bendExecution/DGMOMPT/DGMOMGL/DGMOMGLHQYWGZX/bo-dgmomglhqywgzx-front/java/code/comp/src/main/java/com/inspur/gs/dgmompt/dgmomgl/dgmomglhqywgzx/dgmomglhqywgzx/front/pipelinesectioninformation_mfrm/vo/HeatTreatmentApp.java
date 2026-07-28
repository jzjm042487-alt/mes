package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

/**
 * @Author sym
 * @name HeatTreatmentApp
 * @title null.java
 * @Date 2024:04:08 17:45:34
 **/
@Data
public class HeatTreatmentApp {

    //炉批次
    private String furnaceBatch;
    //执行人员
    private String userName;
    //0：热处理中 1：已完成
    private String flag;
    //炉型
    private String furnaceType;
    //工厂Id
    private String gcId;
}
