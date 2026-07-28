package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name RelocationVo
 * @title null.java
 * @Date 2024:06:14 11:56:28
 **/
@Data
public class RelocationVo {
    //库存明细id
    private String ID;
    //物料id
    private String WLID;
    //物料名称
    private String MOMMATERIALNAME;
    //牌号
    private String MOMMARK;
    //规格
    private String MOMSPECIFICATIONS;
    //单位
    private String MOMUNIT;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMPARTDRAWNO;
    //检验编码
    private String MOMINSPECTIONCODE;
    //烘焙次数
    private BigDecimal MOMBAKINGCOUNT;
    //实物库存数量
    private BigDecimal MOMPHYSICALLNVENTORY;
    //仓库id
    private String CKID;
    //仓库名称
    private String MOMWAREHOUSENAME;
    //货位id
    private String HWID;
    //货位名称
    private String MOMGOODSALLOCATION;
    //库区id
    private String KQID;
    //库区名称
    private String MOMRESERVOIRAREANAME;
}


