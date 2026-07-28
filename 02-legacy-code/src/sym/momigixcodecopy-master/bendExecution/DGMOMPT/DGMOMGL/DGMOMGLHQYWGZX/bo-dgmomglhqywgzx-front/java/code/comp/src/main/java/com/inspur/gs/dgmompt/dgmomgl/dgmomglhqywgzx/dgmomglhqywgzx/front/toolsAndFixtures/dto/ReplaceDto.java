package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 更换
 *
 * @Author sym
 * @name ReplaceDto
 * @title null.java
 * @Date 2024:08:07 16:59:26
 **/
@Data
public class ReplaceDto {
    //主表ID
    private String mainId;
    //明细ID
    private String childId;
    //更换原因
    private String replaceReason;
    //原库存ID
    private String oldKcId;
    //原工具基础数据Id
    private String oldToolId;
    //更换后的库存ID
    private String newKcId;
    //更换后的工具基础数据Id
    private String newToolId;
    //更换后的数量（原申请数量）
    private BigDecimal number;
    //还回备注
    private String momNotes;
    //更换人
    private String momReplacement;
    //预计归还时间/实际还回时间
    private String momReturnTime;
    //库区ID
    private String kqId;
    //货位ID
    private String hwId;
    //仓库ID
    private String ckId;
}
