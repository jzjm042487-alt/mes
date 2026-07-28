package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author sym
 * @name GantryWeldingVo
 * @title null.java
 * @Date 2024:03:18 19:15:06
 **/
@Data
public class GantryWeldingVo {

    //零件订单id
    private String ID;

    //完成数
    private String MOMCOMPLETEQTY;

    //工号
    private String JOBNUMBER;

    //部件号
    private String PARTSDRAWINGNUMBER;

    //零件图号
    private String COMPONENTDRAWINGNUMBER;

    //孔组件编号
    private String HOLEASSEMBLY;

    //生产状态(0:未开始 1：生产中)
    private BigDecimal PRODUCTSTATE;

    //总孔数
    private String TOTALMETERS;

    private String COMPLETEMETERS;

    //孔组数
    private Integer COUNT;

    private List<ReportUsers> childList;
}
