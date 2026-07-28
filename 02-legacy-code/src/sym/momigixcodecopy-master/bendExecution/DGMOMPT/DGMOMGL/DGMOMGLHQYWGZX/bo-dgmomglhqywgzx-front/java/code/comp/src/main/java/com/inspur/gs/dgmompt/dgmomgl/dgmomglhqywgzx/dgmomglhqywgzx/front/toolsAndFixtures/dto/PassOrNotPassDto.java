package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name PassOrNotPassDto
 * @title null.java
 * @Date 2024:09:02 15:12:52
 **/
@Data
public class PassOrNotPassDto {

    //更换前唯一标识（库存明细Id）
    private String BeforeReplacementBS;
    //更换后唯一标识（库存明细Id）
    private String AfterReplacementBS;
    //明细ID
    private String MXID;
    //出入主表Id
    private String mainId;
    //借用还回ID
    private String ID;
    //是否通过 0：通过 1：不通过
    private String flag;
    //类型（0：更换 1：还回 2：报废 3：维修 4：续借）
    private String type;
    //是否更换后报废（0：更换后入库 1：更换后报废  ）
    private String isGhBf;
    //数量
    private BigDecimal momNumber;
    //出库库存ID
    private String ckKcID;
    //是否需要生成（0：不需要 1：需要）
    private String isProduct;

    //库区id
    private String kqId;
    //货位id
    private String hwId;
    //车间id
    private String shopId;
    //工具id
    private String wlId;

}
