package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplan_frm.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @Date 2023:09:30 17:47:37
 **/
@Data
public class IdsVo {

    //基础数据id
    private String MOMMATERIALID;
    //班次
    private String MOMCLASSESID;
    //单据时间
    private String MOMTIME;
    //烘焙计划明细id
    private String MOMINVENTORY;
    //生产管理id
    private String MOMPRODUCTIONORDERID;
    //仓库id
    private String MOMWAREHOUSE;
    //拼接的规则
    private String JCSJ;
    //烘焙计划明细的净需求量
    private BigDecimal MOMNUMBER;
    //移库任务主表id
    private String MAINID;
    //标准烘焙温度
    private BigDecimal MOMSTANDARDBAKINGTEMP;
    //标准烘焙时间
    private BigDecimal MOMSTANDARDBAKINGTIME;

}
