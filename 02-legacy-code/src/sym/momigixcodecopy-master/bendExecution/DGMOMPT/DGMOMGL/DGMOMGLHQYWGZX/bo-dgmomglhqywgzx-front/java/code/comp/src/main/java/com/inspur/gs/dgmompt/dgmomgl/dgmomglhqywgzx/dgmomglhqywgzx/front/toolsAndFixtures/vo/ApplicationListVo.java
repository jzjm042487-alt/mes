package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name ApplicationListVo
 * @title null.java
 * @Date 2024:08:06 14:01:59
 **/
@Data
public class ApplicationListVo {
    //入库明细ID
    private String MXID;
    //入库ID
    private String MAINID;
    //库存明细ID
    private String KCID;
    //单据编号
    private String MOMCODENUMBER;
    //工具名称
    private String MOMMATERIALNAME;
    //工具类型
    private String MOMMATERIALTYPE;
    //工具编号
    private String MOMMATERIALCODE;
    //规格
    private String MOMSPECIFICATION;
    //型号
    private String MOMMODELNUMBER;
    //单位
    private String MOMUNIT;
    //下发状态（0：待发放 1：部分发放 2：已发放）
    private String MOMDISTRIBUTIONSTATUS;
    //申请人
    private String MOMAPPLICANT;
    //班组
    private String MOMASSIGNMENTGROUP;
    //单据时间
    private String MOMDOCUMENTTIME;
    //申请数量
    private BigDecimal MOMNUMBER;
    //已下发数量
    private BigDecimal MOMDISTRIBUTIONNUMBER;
    //库存
    private BigDecimal MOMPHYSICALINVENTORY;
    //备注
    private String MOMNOTES;
    //预计还回时间
    private String MOMRETURNTIME;
    //申请原因
    private String MOMAPPLICATIONREASON;
    //类型（0：工具工装，1：劳保）
    private String MOMTYPENEW;
    //经手人
    private String HANDLEDBY;
    //1：长借 2：临借
    private String MOMBORROWINGSTATUS;
    //库存明细ID
    private String KCMXID;
    //唯一编号
    private String MOMUNIQUENUMBER;
    //已还回数量
    private BigDecimal MOMLENDRETURNNUMBER;
    //已报废数量
    private BigDecimal MOMSCRAPQUANTITY;
    //已更换数量
    private BigDecimal MOMREPLACENUMBER;
    //申请更换数量
    private BigDecimal APPLYREPLACEMENTNUMBER;
    //申请还回数量
    private BigDecimal APPLYRETURNNUMBER;
    //申请还回总数量
    private BigDecimal APPLYRETURNNUMBERTOTAL;
    //申请报废数量
    private BigDecimal APPLYSCRAPPINGNUMBER;

}
