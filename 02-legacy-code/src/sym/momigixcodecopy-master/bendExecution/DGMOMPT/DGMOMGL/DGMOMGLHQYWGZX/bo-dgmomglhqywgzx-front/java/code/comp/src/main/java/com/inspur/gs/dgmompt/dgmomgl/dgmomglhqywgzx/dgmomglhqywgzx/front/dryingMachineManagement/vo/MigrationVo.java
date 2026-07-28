package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.vo;

import lombok.Data;

/**
 * @Author sym
 * @name MigrationVo
 * @title null.java
 * @Date 2024:06:14 14:03:38
 **/
@Data
public class MigrationVo {
    private String id;
    private String ckId;
    private String kqId;
    private String hwId;
    private String wlId;
    private String number;
    //烘焙次数
    private String momBakingCount;
    //检验编码
    private String momInspectionCode;
}
