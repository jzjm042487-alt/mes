package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name DryingMachineManagement
 * @title null.java
 * @Date 2024:05:09 13:34:39
 **/
@Data
public class DryingMachineManagement {

    //    烘机ID
    private String ID;
    //    烘机编号
    private String MOMDRYINGMACHINENUMBER;
    //    烘机名称
    private String MOMDRYINGMACHINENAME;
    //    烘机类型
    private String MOMDRYINGMACHINETYPE;
    //    烘机状态
    private String MOMDRYINGMACHINESTATUS;
    //    仓库ID
    private String CKID;
    //    仓库名称
    private String MOMWAREHOUSENAME;
    //    库区ID
    private String KQID;
    //    库区名称
    private String MOMRESERVOIRAREANAME;
    //    开始烘焙时间
    private String MOMBAKINGSTARTTIME;
    //    标准烘焙时间 ----分钟
    private BigDecimal STANDARDBAKINGTIME;
    //    结束烘焙时间
    private String MOMBAKINGENDTIME;
    //    库存明细ID
    private String MOMINVENTORYID;
    //    保温时间
    private String MomMaxBWTime;
    //    最大装炉量
    private BigDecimal MOMMAXFURNACESNUM;
    //    实际装炉量
    private BigDecimal MOMACTUALFURNACESNUM;


}
