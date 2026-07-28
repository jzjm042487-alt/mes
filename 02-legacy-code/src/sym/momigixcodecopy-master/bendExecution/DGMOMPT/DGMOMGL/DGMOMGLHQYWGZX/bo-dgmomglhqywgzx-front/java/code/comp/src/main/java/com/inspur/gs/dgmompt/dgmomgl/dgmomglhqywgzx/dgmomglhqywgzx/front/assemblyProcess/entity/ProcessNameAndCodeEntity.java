package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.entity;

import lombok.Data;

/**
 * @Author sym
 * @name ProcessNameAndCodeEntity
 * @title null.java
 * @Date 2024:05:28 19:04:28
 **/
@Data
public class ProcessNameAndCodeEntity {
    //工序名称
    private String processName;
    //工序编号
    private String processNo;
    //所属部件id
    private String ssbjid;
    //零件图号
    private String componentDrawingNumber;
}
