package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PassOrNotPassNewDto {

    //出入库明细ID
    private String MXID;
    //库存明细ID
    private String kcmxID;
    //库存ID
    private String kcID;
    //出入主表Id
    private String mainId;
    //工具id
    private String wlId;
    //借用还回ID
    private String ID;
    //是否通过 0：通过 1：不通过
    private String flag;
    //类型（0：更换 1：还回 2：报废 3：维修 4：续借）
    private String type;
    //换入换出类型（0：换入 1：换出 ）
    private String hrhcType;
    //是否更换后报废（0：更换后入库 1：更换后报废  ）
    private String isGhBf;
    //数量
    private BigDecimal momNumber;
    //库区id
    private String kqId;
    //货位id
    private String hwId;
    //车间id
    private String shopId;

}
