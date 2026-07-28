package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo;

import lombok.Data;

/**
 * @Title: GetMaterial103Vo.java
 * @Description:
 * @author: sym
 * @date: 2026/3/23 11:24
 */
@Data
public class GetMaterial103Vo {

    //零件名称
    private String COMPNAME;
    //材质
    private String MRL;
    //规格
    private String PLMGUIGE;
    //数量
    private String QTY;
    //材质类型 0：合金钢 1：非合金钢
    private String MOMMATERIALTYPE;
}
