package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

/**
 * 零件清单
 *
 * @Author sym
 * @Date 2023:10:24 19:41:56
 **/
@Data
public class PartListDto {

    //零件清单ID
    private String ID;
    //序号
    private String SEQNO;
    //零件图号
    private String DRAWING;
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
}
