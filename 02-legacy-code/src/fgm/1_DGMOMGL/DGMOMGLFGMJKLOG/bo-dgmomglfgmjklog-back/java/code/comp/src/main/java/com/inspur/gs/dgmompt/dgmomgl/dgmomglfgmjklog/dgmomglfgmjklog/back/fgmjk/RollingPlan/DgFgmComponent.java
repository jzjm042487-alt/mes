package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan;

import java.util.Date;

/**
 * 零件清单表
 */

public class DgFgmComponent {


    private static final long serialVersionUID = 1L;

    /**
     * 修改时间
     */
    private Date MODIFYDATE;

    /**
     * 修改人
     */
    private String MODIFYID;

    /**
     * 不可焊区域
     */
    private String UNWELDABLEAREA;

    /**
     * 零件分类
     */
    private String LJFL;

    /**
     * 是否为虚拟件  0：是，1否
     */
    private String MOMVIRTUALPARTSTATUS;

    /**
     * 弯管回传信息
     */
    private String BENDREGION;

    /**
     * 记录序号整
     */
    private Boolean ZJLXH;

    /**
     * MomCount
     */
    private String MOMCOUNT;

    /**
     * 版本号
     */
    private String MOMVERSION;

    /**
     * 材料
     */
    private String MRL;

    /**
     * Pid
     */
    private String PID;

    /**
     * PLM零件规格
     */
    private String PLMGUIGE;

    /**
     * PLM名称(零件类别)
     */
    private String PLMNAME;

    /**
     * 数量
     */
    private String QTY;

    /**
     * 修改订号
     */
    private String REVISENO;

    /**
     * 工艺路线
     */
    private String ROUTELINE;

    /**
     * 序号
     */
    private String SEQNO;

    /**
     * 单重
     */
    private String SINGLEWEIGHT;

    /**
     * 设计备注
     */
    private String SJBZ;

    /**
     * 所属部件版本
     */
    private String SSBJBB;

    /**
     * 所属部件代号
     */
    private String SSBJDH;

    /**
     * 所属部件GUID
     */
    private String SSBJGUID;

    /**
     * 所属零件GUID
     */
    private String SSLIGUID;

    /**
     * 所属零件版本
     */
    private String SSLJBB;

    /**
     * 所属零件代号
     */
    private String SSLJDH;

    /**
     * 总重
     */
    private String SUMWEIGHT;

    /**
     * 零件代号
     */
    private String T5LJDH;

    /**
     * 厚度
     */
    private String THICK;

    /**
     * Uda1
     */
    private String UDA1;

    /**
     * Uda10（状态）
     */
    private String UDA10;

    /**
     * Uda1C（状态）
     */
    private String UDA1C;

    /**
     * Uda1N
     */
    private String UDA1N;

    /**
     * Uda2
     */
    private String UDA2;

    /**
     * Uda2C
     */
    private String UDA2C;

    /**
     * Uda2N
     */
    private String UDA2N;

    /**
     * Uda3
     */
    private String UDA3;

    /**
     * Uda3C
     */
    private String UDA3C;

    /**
     * Uda3N
     */
    private String UDA3N;

    /**
     * Uda4
     */
    private String UDA4;

    /**
     * Uda4C
     */
    private String UDA4C;

    /**
     * Uda4N
     */
    private String UDA4N;

    /**
     * Uda5
     */
    private String UDA5;

    /**
     * Uda5C
     */
    private String UDA5C;

    /**
     * Uda5N
     */
    private String UDA5N;

    /**
     * Uda6
     */
    private String UDA6;

    /**
     * Uda7
     */
    private String UDA7;

    /**
     * Uda8
     */
    private String UDA8;

    /**
     * Uda9    （状态）
     */
    private String UDA9;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 壁厚
     */
    private String WALLTHICK;

    /**
     * 宽度
     */
    private String WIDTH;

    /**
     * 物料
     */
    private String WL;

    /**
     * 物料类别GID
     */
    private String WLLBGID;

    /**
     * 主键
     */
    private String ID;

    /**
     * 部件GUID
     */
    private String BJGUID;

    /**
     * 下料尺寸
     */
    private String BLANKSIZE;

    /**
     * 材料备注
     */
    private String CLBZ;

    /**
     * CAPP工艺文件代号
     */
    private String CODE;

    /**
     * 零件编码
     */
    private String COMPCODE;

    /**
     * 零件名称
     */
    private String COMPNAME;

    /**
     * 创建时间
     */
    private Date CREATEDATE;

    /**
     * 创建人
     */
    private String CREATEID;

    /**
     * 工厂GID
     */
    private String DATAROLE;

    /**
     * 工作中心 GID
     */
    private String DATAROLE1;

    /**
     * 工作中心层级权值
     */
    private String DATAROLE2;

    /**
     * 定额
     */
    private String DE;

    /**
     * 直径
     */
    private String DIAMETER;

    /**
     * 图号(零件图)
     */
    private String DRAWING;

    /**
     * 出产车间
     */
    private String FARM;

    /**
     * CAPP工艺文件GUID
     */
    private String FILEGUID;

    /**
     * CAPP工艺文件ID
     */
    private String FILELD;

    /**
     * 文件号1
     */
    private String FILENO;

    /**
     * 工艺备注
     */
    private String GYBZ;

    /**
     * 工艺数量
     */
    private String GYSL;

    /**
     * 高度
     */
    private String HEIGHT;

    /**
     * 同步标识(0未同步，1已同步)
     */
    private String ISACTIVE;

    /**
     * 删除标识(0未删除1删除)
     */
    private String ISDELETE;

    /**
     * 记录序号
     */
    private String JLXH;

    /**
     * 长度
     */
    private String LEN;

    /**
     * 零件类别
     */
    private String LJLB;

    public Date getMODIFYDATE() {
        return MODIFYDATE;
    }

    public void setMODIFYDATE(Date MODIFYDATE) {
        this.MODIFYDATE = MODIFYDATE;
    }

    public String getMODIFYID() {
        return MODIFYID;
    }

    public void setMODIFYID(String MODIFYID) {
        this.MODIFYID = MODIFYID;
    }

    public String getUNWELDABLEAREA() {
        return UNWELDABLEAREA;
    }

    public void setUNWELDABLEAREA(String UNWELDABLEAREA) {
        this.UNWELDABLEAREA = UNWELDABLEAREA;
    }

    public String getLJFL() {
        return LJFL;
    }

    public void setLJFL(String LJFL) {
        this.LJFL = LJFL;
    }

    public String getMOMVIRTUALPARTSTATUS() {
        return MOMVIRTUALPARTSTATUS;
    }

    public void setMOMVIRTUALPARTSTATUS(String MOMVIRTUALPARTSTATUS) {
        this.MOMVIRTUALPARTSTATUS = MOMVIRTUALPARTSTATUS;
    }

    public String getBENDREGION() {
        return BENDREGION;
    }

    public void setBENDREGION(String BENDREGION) {
        this.BENDREGION = BENDREGION;
    }

    public Boolean getZJLXH() {
        return ZJLXH;
    }

    public void setZJLXH(Boolean ZJLXH) {
        this.ZJLXH = ZJLXH;
    }

    public String getMOMCOUNT() {
        return MOMCOUNT;
    }

    public void setMOMCOUNT(String MOMCOUNT) {
        this.MOMCOUNT = MOMCOUNT;
    }

    public String getMOMVERSION() {
        return MOMVERSION;
    }

    public void setMOMVERSION(String MOMVERSION) {
        this.MOMVERSION = MOMVERSION;
    }

    public String getMRL() {
        return MRL;
    }

    public void setMRL(String MRL) {
        this.MRL = MRL;
    }

    public String getPID() {
        return PID;
    }

    public void setPID(String PID) {
        this.PID = PID;
    }

    public String getPLMGUIGE() {
        return PLMGUIGE;
    }

    public void setPLMGUIGE(String PLMGUIGE) {
        this.PLMGUIGE = PLMGUIGE;
    }

    public String getPLMNAME() {
        return PLMNAME;
    }

    public void setPLMNAME(String PLMNAME) {
        this.PLMNAME = PLMNAME;
    }

    public String getQTY() {
        return QTY;
    }

    public void setQTY(String QTY) {
        this.QTY = QTY;
    }

    public String getREVISENO() {
        return REVISENO;
    }

    public void setREVISENO(String REVISENO) {
        this.REVISENO = REVISENO;
    }

    public String getROUTELINE() {
        return ROUTELINE;
    }

    public void setROUTELINE(String ROUTELINE) {
        this.ROUTELINE = ROUTELINE;
    }

    public String getSEQNO() {
        return SEQNO;
    }

    public void setSEQNO(String SEQNO) {
        this.SEQNO = SEQNO;
    }

    public String getSINGLEWEIGHT() {
        return SINGLEWEIGHT;
    }

    public void setSINGLEWEIGHT(String SINGLEWEIGHT) {
        this.SINGLEWEIGHT = SINGLEWEIGHT;
    }

    public String getSJBZ() {
        return SJBZ;
    }

    public void setSJBZ(String SJBZ) {
        this.SJBZ = SJBZ;
    }

    public String getSSBJBB() {
        return SSBJBB;
    }

    public void setSSBJBB(String SSBJBB) {
        this.SSBJBB = SSBJBB;
    }

    public String getSSBJDH() {
        return SSBJDH;
    }

    public void setSSBJDH(String SSBJDH) {
        this.SSBJDH = SSBJDH;
    }

    public String getSSBJGUID() {
        return SSBJGUID;
    }

    public void setSSBJGUID(String SSBJGUID) {
        this.SSBJGUID = SSBJGUID;
    }

    public String getSSLIGUID() {
        return SSLIGUID;
    }

    public void setSSLIGUID(String SSLIGUID) {
        this.SSLIGUID = SSLIGUID;
    }

    public String getSSLJBB() {
        return SSLJBB;
    }

    public void setSSLJBB(String SSLJBB) {
        this.SSLJBB = SSLJBB;
    }

    public String getSSLJDH() {
        return SSLJDH;
    }

    public void setSSLJDH(String SSLJDH) {
        this.SSLJDH = SSLJDH;
    }

    public String getSUMWEIGHT() {
        return SUMWEIGHT;
    }

    public void setSUMWEIGHT(String SUMWEIGHT) {
        this.SUMWEIGHT = SUMWEIGHT;
    }

    public String getT5LJDH() {
        return T5LJDH;
    }

    public void setT5LJDH(String t5LJDH) {
        T5LJDH = t5LJDH;
    }

    public String getTHICK() {
        return THICK;
    }

    public void setTHICK(String THICK) {
        this.THICK = THICK;
    }

    public String getUDA1() {
        return UDA1;
    }

    public void setUDA1(String UDA1) {
        this.UDA1 = UDA1;
    }

    public String getUDA10() {
        return UDA10;
    }

    public void setUDA10(String UDA10) {
        this.UDA10 = UDA10;
    }

    public String getUDA1C() {
        return UDA1C;
    }

    public void setUDA1C(String UDA1C) {
        this.UDA1C = UDA1C;
    }

    public String getUDA1N() {
        return UDA1N;
    }

    public void setUDA1N(String UDA1N) {
        this.UDA1N = UDA1N;
    }

    public String getUDA2() {
        return UDA2;
    }

    public void setUDA2(String UDA2) {
        this.UDA2 = UDA2;
    }

    public String getUDA2C() {
        return UDA2C;
    }

    public void setUDA2C(String UDA2C) {
        this.UDA2C = UDA2C;
    }

    public String getUDA2N() {
        return UDA2N;
    }

    public void setUDA2N(String UDA2N) {
        this.UDA2N = UDA2N;
    }

    public String getUDA3() {
        return UDA3;
    }

    public void setUDA3(String UDA3) {
        this.UDA3 = UDA3;
    }

    public String getUDA3C() {
        return UDA3C;
    }

    public void setUDA3C(String UDA3C) {
        this.UDA3C = UDA3C;
    }

    public String getUDA3N() {
        return UDA3N;
    }

    public void setUDA3N(String UDA3N) {
        this.UDA3N = UDA3N;
    }

    public String getUDA4() {
        return UDA4;
    }

    public void setUDA4(String UDA4) {
        this.UDA4 = UDA4;
    }

    public String getUDA4C() {
        return UDA4C;
    }

    public void setUDA4C(String UDA4C) {
        this.UDA4C = UDA4C;
    }

    public String getUDA4N() {
        return UDA4N;
    }

    public void setUDA4N(String UDA4N) {
        this.UDA4N = UDA4N;
    }

    public String getUDA5() {
        return UDA5;
    }

    public void setUDA5(String UDA5) {
        this.UDA5 = UDA5;
    }

    public String getUDA5C() {
        return UDA5C;
    }

    public void setUDA5C(String UDA5C) {
        this.UDA5C = UDA5C;
    }

    public String getUDA5N() {
        return UDA5N;
    }

    public void setUDA5N(String UDA5N) {
        this.UDA5N = UDA5N;
    }

    public String getUDA6() {
        return UDA6;
    }

    public void setUDA6(String UDA6) {
        this.UDA6 = UDA6;
    }

    public String getUDA7() {
        return UDA7;
    }

    public void setUDA7(String UDA7) {
        this.UDA7 = UDA7;
    }

    public String getUDA8() {
        return UDA8;
    }

    public void setUDA8(String UDA8) {
        this.UDA8 = UDA8;
    }

    public String getUDA9() {
        return UDA9;
    }

    public void setUDA9(String UDA9) {
        this.UDA9 = UDA9;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public String getWALLTHICK() {
        return WALLTHICK;
    }

    public void setWALLTHICK(String WALLTHICK) {
        this.WALLTHICK = WALLTHICK;
    }

    public String getWIDTH() {
        return WIDTH;
    }

    public void setWIDTH(String WIDTH) {
        this.WIDTH = WIDTH;
    }

    public String getWL() {
        return WL;
    }

    public void setWL(String WL) {
        this.WL = WL;
    }

    public String getWLLBGID() {
        return WLLBGID;
    }

    public void setWLLBGID(String WLLBGID) {
        this.WLLBGID = WLLBGID;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getBJGUID() {
        return BJGUID;
    }

    public void setBJGUID(String BJGUID) {
        this.BJGUID = BJGUID;
    }

    public String getBLANKSIZE() {
        return BLANKSIZE;
    }

    public void setBLANKSIZE(String BLANKSIZE) {
        this.BLANKSIZE = BLANKSIZE;
    }

    public String getCLBZ() {
        return CLBZ;
    }

    public void setCLBZ(String CLBZ) {
        this.CLBZ = CLBZ;
    }

    public String getCODE() {
        return CODE;
    }

    public void setCODE(String CODE) {
        this.CODE = CODE;
    }

    public String getCOMPCODE() {
        return COMPCODE;
    }

    public void setCOMPCODE(String COMPCODE) {
        this.COMPCODE = COMPCODE;
    }

    public String getCOMPNAME() {
        return COMPNAME;
    }

    public void setCOMPNAME(String COMPNAME) {
        this.COMPNAME = COMPNAME;
    }

    public Date getCREATEDATE() {
        return CREATEDATE;
    }

    public void setCREATEDATE(Date CREATEDATE) {
        this.CREATEDATE = CREATEDATE;
    }

    public String getCREATEID() {
        return CREATEID;
    }

    public void setCREATEID(String CREATEID) {
        this.CREATEID = CREATEID;
    }

    public String getDATAROLE() {
        return DATAROLE;
    }

    public void setDATAROLE(String DATAROLE) {
        this.DATAROLE = DATAROLE;
    }

    public String getDATAROLE1() {
        return DATAROLE1;
    }

    public void setDATAROLE1(String DATAROLE1) {
        this.DATAROLE1 = DATAROLE1;
    }

    public String getDATAROLE2() {
        return DATAROLE2;
    }

    public void setDATAROLE2(String DATAROLE2) {
        this.DATAROLE2 = DATAROLE2;
    }

    public String getDE() {
        return DE;
    }

    public void setDE(String DE) {
        this.DE = DE;
    }

    public String getDIAMETER() {
        return DIAMETER;
    }

    public void setDIAMETER(String DIAMETER) {
        this.DIAMETER = DIAMETER;
    }

    public String getDRAWING() {
        return DRAWING;
    }

    public void setDRAWING(String DRAWING) {
        this.DRAWING = DRAWING;
    }

    public String getFARM() {
        return FARM;
    }

    public void setFARM(String FARM) {
        this.FARM = FARM;
    }

    public String getFILEGUID() {
        return FILEGUID;
    }

    public void setFILEGUID(String FILEGUID) {
        this.FILEGUID = FILEGUID;
    }

    public String getFILELD() {
        return FILELD;
    }

    public void setFILELD(String FILELD) {
        this.FILELD = FILELD;
    }

    public String getFILENO() {
        return FILENO;
    }

    public void setFILENO(String FILENO) {
        this.FILENO = FILENO;
    }

    public String getGYBZ() {
        return GYBZ;
    }

    public void setGYBZ(String GYBZ) {
        this.GYBZ = GYBZ;
    }

    public String getGYSL() {
        return GYSL;
    }

    public void setGYSL(String GYSL) {
        this.GYSL = GYSL;
    }

    public String getHEIGHT() {
        return HEIGHT;
    }

    public void setHEIGHT(String HEIGHT) {
        this.HEIGHT = HEIGHT;
    }

    public String getISACTIVE() {
        return ISACTIVE;
    }

    public void setISACTIVE(String ISACTIVE) {
        this.ISACTIVE = ISACTIVE;
    }

    public String getISDELETE() {
        return ISDELETE;
    }

    public void setISDELETE(String ISDELETE) {
        this.ISDELETE = ISDELETE;
    }

    public String getJLXH() {
        return JLXH;
    }

    public void setJLXH(String JLXH) {
        this.JLXH = JLXH;
    }

    public String getLEN() {
        return LEN;
    }

    public void setLEN(String LEN) {
        this.LEN = LEN;
    }

    public String getLJLB() {
        return LJLB;
    }

    public void setLJLB(String LJLB) {
        this.LJLB = LJLB;
    }
}
