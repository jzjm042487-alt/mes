package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @name BasicInformationDto
 * @title null.java
 * @Date 2024:08:02 10:30:52
 **/
@Data
public class BasicInformationDto {

    //出入库数据ID
    private String ID;
    //单据编号
    private String codeNumber;
    //仓库ID
    private String ckID;
    //仓库名称
    private String ckName;
    //车间ID
    private String shopId;
    //用户ID
    private String userId;
    //用户名称
    private String userName;
    //班组
    private String teamGroup;
    //备注
    private String momNotes;

    //子表信息
    private List<BasicInformationChildDto> childList;

    //0：更换 1：还回
    private String type;

    //工具类型（0：工具工装 1：劳保）
    private String momTypeNew;


}
