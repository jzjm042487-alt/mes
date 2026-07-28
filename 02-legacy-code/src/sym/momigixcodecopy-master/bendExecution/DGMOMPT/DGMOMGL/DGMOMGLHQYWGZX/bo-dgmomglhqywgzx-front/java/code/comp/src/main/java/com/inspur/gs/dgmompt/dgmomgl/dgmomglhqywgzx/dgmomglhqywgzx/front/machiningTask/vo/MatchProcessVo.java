package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.vo;

import lombok.Data;

@Data
public class MatchProcessVo {
    //部件图号
    private String partNumber;
    //零件Id
    private String ID;
    //零件名称
    private String COMPNAME;
    //零件图号
    private String DRAWING;
    //工序编码
    private String MOMPROCEDURECODE;
    //下一道工序编码
    private String MOMNEXTPROCEDURECODE;
    //工序名称
    private String MOMPROCEDURENAME;
    //工序内容
    private String MOMPROCEDURECONTENT;
    //工序序号
    private String MOMPROCEDURENUMBER;
    //数量
    private String QTY;
    //准结工时
    private String ZJGS;
    //合计工时
    private String HJGS;
    //单件工时
    private String DJGS;
    //合计工时
    private String MOMHJMANHOUR;
    //准结工时
    private String MOMZJMANHOUR;
    //物料Id
    private String WLID;
    //工艺路线明细ID
    private String GYLXMXID;
    //实动单件工时
    private String SDDJ;
    //实动合计工时
    private String SDHJ;
    //实动准结工时
    private String SDZJ;
    //简图url地址ID
    private String SIMPLIFIEDDIAGRAMURLID;
    //质检点
    private String MOMQUALITYPOINT;
    //材质
    private String MRL;
    //规格
    private String PLMGUIGE;
    //壁厚
    private String WALLTHICK;
    //外径
    private String DIAMETER;
    //单重
    private String SINGLEWEIGHT;
    //程序ID
    private String CXID;
    //程序号
    private String MOMPROGRAMNUMBER;
    //附件下载地址url的Id
    private String fileInfoUrlId;
    //附件ID
    private String ATTACHMENTID;
    //文件名
    private String AttachmentName;
    //文件类型后缀
    private String AttachmentSuffixType;
}
