package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commoncmps.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name JudgingCompletenessVo
 * @title null.java
 * @Date 2024:04:17 15:18:39
 **/
@Data
public class JudgingCompletenessVo {

    //齐套id
    private String ID;
    //材料编码
    private String MRLCODE;
    //材料名称
    private String MOMMATERIAL;
    //材质
    private String MOMMRL;
    //规格
    private String MOMSPECIFICATION;
    //单位
    private String MOMUNIT;
    //规格
    private String MOMRATEDCONSUMPTION;
    //部件订单id
    private String PARTORDERPLANID;
    //WMS库存
    private String MOMWMSINSTOCK;
    //领料车间
    private String MOMREQWORKSHOPLD;
    //领料量
    private String MOMPICKINGQUANTITY;

}
