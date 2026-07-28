package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.dgmomglsymhjgl_frm.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name ResultVo
 * @title null.java
 * @Date 2024:03:14 17:14:10
 **/
@Data
public class ResultVo {
    private String ID ;
    //烘焙次数
    private BigDecimal MOMBAKINGCOUNT;
    //最大烘焙次数
    private BigDecimal COUNT;
    //标准烘焙时间（分钟）
    private BigDecimal MOMSTANDARDBAKINGTIME;
    //实物库存
    private BigDecimal MOMPHYSICALLNVENTORY;
    //检验编码
    private String MOMINSPECTIONCODE;
}
