package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo;

import lombok.Data;

/**
 * @Author sym
 * @name BasicInformationVo
 * @title null.java
 * @Date 2024:08:02 09:47:05
 **/
@Data
public class BasicInformationVo {

    //工具工装ID
    private String ID;
    //工具编号
    private String MOMMATERIALCODE;
    //工具名称
    private String MOMMATERIALNAME;
    //工具类型
    private String MOMMATERIALTYPE;
    //工具型号
    private String MOMMODELNUMBER;
    //规格
    private String MOMSPECIFICATION;
    //分类
    private String MOMTYPE;
    //单位
    private String MOMUNIT;
    //备注
    private String MOMREMARK;
}
