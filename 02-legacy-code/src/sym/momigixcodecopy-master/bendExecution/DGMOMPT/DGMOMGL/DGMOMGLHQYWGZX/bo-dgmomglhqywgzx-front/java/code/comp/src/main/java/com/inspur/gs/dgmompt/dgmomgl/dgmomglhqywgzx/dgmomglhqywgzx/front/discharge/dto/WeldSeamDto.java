package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.dto;

import lombok.Data;

/**
 * 焊缝
 *
 * @Author sym
 * @name WeldSeamDto
 * @title null.java
 * @Date 2025:02:28 14:09:04
 **/
@Data
public class WeldSeamDto {
    //母材id
    private String mcId;
    //母材零件类别
    private String mcLJLB;
    //母材材质
    private String mcMRL;
    //母材规格
    private String mcSPEC;
    //子材id
    private String zcId;
    //子材零件类别
    private String zcLJLB;
    //子材材质
    private String zcMRL;
    //子材规格
    private String zcSPEC;
    //焊缝编号
    private String hfCode;
}
