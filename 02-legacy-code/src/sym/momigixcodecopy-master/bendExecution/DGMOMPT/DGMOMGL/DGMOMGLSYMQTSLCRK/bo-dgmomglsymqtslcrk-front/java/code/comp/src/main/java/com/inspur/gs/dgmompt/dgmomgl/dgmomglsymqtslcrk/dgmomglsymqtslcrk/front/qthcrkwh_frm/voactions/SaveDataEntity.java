package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.qthcrkwh_frm.voactions;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @name SaveDataEntity
 * @title SaveDataEntity.java.java
 * @Date 2024:07:03 11:12:24
 **/
@Data
public class SaveDataEntity {
    //生成的主表ID
    private String ID;
    //仓库ID
    private String ckId;
    private String ckName;
    //经手人
    private String employeeId;
    //班组ID
    private String bzId;
    //单据状态 （0：存草稿 1：已完成 2：已红冲）
    private String momDocumentStatus;
    //单据类型  7：其它入库 8：其它出库 9：转运
    private String type;
    //备注
    private String notes;
    //单据时间
    private String docTime;
    //子表数据集合
    private List<SaveDataChildEntity> childEntityList;
}
