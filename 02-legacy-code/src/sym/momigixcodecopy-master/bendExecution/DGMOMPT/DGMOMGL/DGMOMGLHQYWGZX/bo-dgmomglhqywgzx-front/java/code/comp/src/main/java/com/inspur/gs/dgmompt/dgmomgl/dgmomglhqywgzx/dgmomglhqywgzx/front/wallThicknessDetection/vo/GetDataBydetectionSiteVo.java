package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wallThicknessDetection.vo;

import lombok.Data;

/**
 * @Author sym
 * @name GetDataBydetectionSiteVo
 * @title null.java
 * @Date 2024:11:20 16:34:17
 **/
@Data
public class GetDataBydetectionSiteVo {
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMPARTSDRAWINGNUMBER;
    //零件清单ID
    private String ID;
    //序号
    private String SEQNO;
    //零件图号
    private String DRAWING;
    //零件名称
    private String COMPNAME;
    //零件编码
    private String COMPCODE;
    //长度
    private String LEN;
    //材料
    private String MRL;
    //壁厚
    private String WALLTHICK;
    //外径
    private String DIAMETER;
    //零件类别
    private String LJLB;
    //不可拼接区域
    private String UNWELDABLEAREA;
    //版本号
    private String MOMVERSION;
    //所属部件版本
    private String SSBJBB;
    //默认值(比例)
    private String MRBL;
    //上限值
    private String JCSX;
    //下限值
    private String JCXX ;
    //补偿值
    private String BCZ ;
    //车间Id
    private String MomWorkShopId ;

}