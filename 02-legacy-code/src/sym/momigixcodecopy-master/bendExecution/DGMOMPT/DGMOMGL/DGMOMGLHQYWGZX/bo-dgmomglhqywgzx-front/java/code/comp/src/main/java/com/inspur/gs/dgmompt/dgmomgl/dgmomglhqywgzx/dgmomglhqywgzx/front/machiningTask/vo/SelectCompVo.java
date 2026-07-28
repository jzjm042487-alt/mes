package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.vo;

import lombok.Data;

@Data
public class SelectCompVo {
    //零件Id
    private String ID;
    //零件图号
    private String DRAWING;
    //零件名称
    private String COMPNAME;
    //零件编码
    private String COMPCODE;
    //工序路线
    private String ROUTELINE;
    //数量
    private String QTY;
    //文件号
    private String CARDNAMEHZ;
    //文件号id（有值=有工艺文件，null=无工艺文件）
    private String MOMFILENUMBERS;
}
