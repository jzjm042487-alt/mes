package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name JYHHListVo
 * @title null.java
 * @Date 2024:08:07 16:40:29
 **/
@Data
public class JYHHListVo {
    //明细ID
    private String MXID;
    //主表ID
    private String MAINID;
    //库存ID
    private String KCID;
    //更换后的库存ID
    private String KCIDGH;
    //基础信息ID
    private String JID;
    //工具名称
    private String MOMMATERIALNAME;
    //规格
    private String MOMSPECIFICATION;
    //型号
    private String MOMMODELNUMBER;
    //工具编码
    private String MOMMATERIALCODE;
    //工具类型
    private String MOMMATERIALTYPE;
    //单位
    private String MOMUNIT;
    //分类
    private String MOMTYPE;
    //更换基础信息ID
    private String JIDGH;
    //更换工具名称
    private String MOMMATERIALNAMEGH;
    //
    private String MOMSPECIFICATIONGH;
    //
    private String MOMMODELNUMBERGH;
    //
    private String MOMUNITGH;
    //申请数量
    private BigDecimal MOMNUMBER;
    //申请时间
    private String MOMDOCUMENTTIME;
    //预计还回时间
    private String MOMRETURNTIME;
    //实际还回时间
    private String REALITYRETURNTIME;
    //出库人
    private String MOMAPPLICANT;
    //出库班组
    private String MOMASSIGNMENTGROUP;
    //经手人
    private String MOMHANDLEDBY;
    //更换时间
    private String MOMREPLACEMENTTIME;
    //更换原因
    private String MOMREPLACEREASON;
    //库存
    private BigDecimal MOMPHYSICALINVENTORY;
    //已还回数量
    private BigDecimal MOMLENDRETURNNUMBER;
    //已报废数量
    private BigDecimal MOMSCRAPQUANTITY;
    //已更换数量
    private BigDecimal MOMREPLACENUMBER;
    //申请更换数量
    private BigDecimal APPLYREPLACEMENTNUMBER;
    //申请归还数量
    private BigDecimal APPLYRETURNNUMBER;
    //申请归还总数量
    private BigDecimal APPLYRETURNNUMBERTOTAL;
    //申请报废数量
    private BigDecimal APPLYSCRAPPINGNUMBER;
    //申请原因
    private String MOMAPPLICATIONREASON;
    //借用还回状态（0：待还回 1：部分还回，2：已还回）
    private String MOMREPLACERETURNSTATE;
    //库区id
    private String MomReservoirAreaId;
    //货位id
    private String MomGoodSalLocationId;
    //备注
    private String MOMNOTES;
    //唯一编号
    private String MOMUNIQUENUMBER;
    //借用状态（1：长借 2：临借）
    private String MOMBORROWINGSTATUS;
    //库存明细ID
    private String KCMXID;
    //申请续借数量
    private BigDecimal APPLYXJNUMBER;
    //已处理的续借数量
    private BigDecimal XJHANDLENUMBER;

}
