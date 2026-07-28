package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author sym
 * @name BasicInformationChildDto
 * @title null.java
 * @Date 2024:08:02 11:11:07
 **/
@Data
public class BasicInformationChildDto {
    //入库数量
    private BigDecimal momNumber;
    //基础数据ID
    private String wlID;

    //统一编号
    private String momUniqueNumber;
    //统一编号对应的Id（库存明细Id）
    private List<String> kcmxIds;
    //库区ID
    private String kqID;
    //库存明细
    private String kcmxId;
    //货位
    private String hwID;
    //出库库区ID
    private String ckKqID;
    //出库库存ID
    private String ckKcID;
    //出库货位
    private String ckHwID;
    //备注
    private String momNotes;
    //库存ID（出库用）
    private String kcId;
    //预计还回时间（app申领用）
    private String momReturnTime;
    //申领原因（app申领用）
    private String momApplicationReason;
    //申请人
    private String momApplicant;
    //作业组
    private String teamGroup;
    //更换人
    private String momReplacement;
    //更换原因
    private String replaceReason;
    //明细ID
    private String childId;

    //借用状态（1：长借 2：临借）
    private String momBorrowingStatus;
}
