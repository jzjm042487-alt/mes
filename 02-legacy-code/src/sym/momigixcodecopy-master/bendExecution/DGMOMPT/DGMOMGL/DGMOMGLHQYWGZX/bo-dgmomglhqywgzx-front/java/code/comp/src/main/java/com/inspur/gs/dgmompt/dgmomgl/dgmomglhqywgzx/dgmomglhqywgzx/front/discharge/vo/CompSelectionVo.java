package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.vo;

import lombok.Data;

/**
 * 零件选择vo
 *
 * @Author sym
 * @name CompSelectionVo
 * @title null.java
 * @Date 2024:12:04 11:07:33
 **/
@Data
public class CompSelectionVo {

    //零件分批ID
    private String BATCHID;
    //生产管理ID
    private String SCID;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMPARTSDRAWINGNUMBER;
    //部件名称
    private String MOMPARTSDRAWINGNAME;
    //零件ID
    private String LJID;
    //零件图号
    private String DRAWING;
    //零件名称
    private String COMPNAME;
    //材质
    private String MRL;
    //壁厚
    private String WALLTHICK;
    //外径
    private String DIAMETER;
    //单重
    private String SINGLEWEIGHT;
    //零件类别
    private String LJLB;
}
