package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialUnlockingLock.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name ChildListVo
 * @title null.java
 * @Date 2025:06:05 15:56:32
 **/
@Data
public class ChildListVo {
    //库存明细id
    private String ID;
    //物料编码
    private String MOMMATERIALCODE;
    //牌号
    private String MOMMARK;
    //规格
    private String MOMSPECIFICATIONS;
    //检验编码
    private String MOMINSPECTIONCODE;
    //物料名称
    private String MOMMATERIALNAME;
    //有效期
    private String MOMPERIODVALIDITY;
    //烘焙次数
    private BigDecimal MOMBAKINGCOUNT;
    //实物库存
    private BigDecimal MOMPHYSICALLNVENTORY;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMPARTNO;
    //是否专用-0: 否,1: 是,
    private String MOMISSPECIALUSE;
    //是否可下发-0: 否,1: 是,
    private String MOMISGRANT;
    //仓库id
    private String CKID;
    //仓库名称
    private String MOMWAREHOUSENAME;
    //库区id
    private String KQID;
    //库区名称
    private String MOMRESERVOIRAREANAME;
    //库区类型
    private String MOMRESERVOIRAREATYPE;
    //货位id
    private String HWID;
    //货位名称
    private String MOMGOODSALLOCATION;
    //物料ID
    private String wlId;
}
