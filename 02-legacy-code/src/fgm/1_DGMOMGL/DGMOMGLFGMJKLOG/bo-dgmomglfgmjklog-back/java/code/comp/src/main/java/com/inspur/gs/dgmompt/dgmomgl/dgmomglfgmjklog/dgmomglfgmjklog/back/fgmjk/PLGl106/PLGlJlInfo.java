package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PLGl106;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 排料记录表
 */
public class PLGlJlInfo {


    /**
     * 部件订单ID
     */
    private String PARTORDERPLANID;


    /**
     * 排料记录组
     */
    private String PLJL;

    /**
     * 文件名称1
     */
    private String WJMC1;
    /**
     * 文件ID1
     */
    private String WJID1;
    /**
     * 文件名称2
     */
    private String WJMC2;
    /**
     * 文件ID2
     */
    private String WJID2;





    /**
     * 排版次数
     */
    private Integer PBCS;

    /**
     * 原材料信息
     * 长宽高
     */
    private String YCLXX;

    /**
     * 原材料编号
     */
    private String YCLBH;


    /**
     * 排料记录ID
     */
    private String ID;

    /**
     * 备用字段1
     */
    private String MOMBY1;

    /**
     * 备用字段2
     */
    private String MOMBY2;
    /**
     * 备用字段3
     */
    private String MOMBY3;
    /**
     * 备用字段4
     */
    private String MOMBY4;
    /**
     * 备用字段5
     */
    private String MOMBY5;
    /**
     * 备用字段6
     */
    private String MOMBY6;
    /**
     * 备用字段7
     */
    private String MOMBY7;
    /**
     * 备用字段8
     */
    private String MOMBY8;
    /**
     * 备用字段9
     */
    private String MOMBY9;
    /**
     * 备用字段10
     */
    private String MOMBY10;


    /**
     * 数据状态(0:有效，1:无效)-0: 有效,1: 无效
     */
    private String MOMDATASTATE;

    /**
     * 零件订单分批ID
     */
    private String COMPONENTORDERBATCHID;

    /**
     * 零件ID(关联DgFgmComponent : 零件清单实体 的ID)
     */
    private String COMPONENTGID;

    /**
     * 设计数量
     */
    private BigDecimal QTY;

    /**
     * 已排料数量
     */
    private BigDecimal YPQTY;

    /**
     * 本次排料数量
     */
    private BigDecimal BCQTY;

    /**
     * 排料编号
     */
    private String PLNUMBER;

    /**
     * 排版方式（0：分体排版  1：整体排版）
     */
    private String PBSTYLE;

    /**
     * 排版比例
     */
    private String PBBL;

    /**
     * 备注
     */
    private String BZ;

    /**
     *
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     *
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     *
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     *
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;



    /**
     * 工号
     */

    private String JOBNUMBER;
    /**
     * 部件图号
     */
    private String PARTSDRAWINGNUMBER;
    /**
     * 部件名称
     */
    private String PARTSDRAWINGNAME;



    /**
     * 零件图号
     */
    private String COMPONENTDRAWINGNUMBER;
    /**
     * 零件名称
     */
    private String COMPONENTDRAWINGNAME;
    /**
     * 材质
     */
    private String MRL;
    /**
     * 壁厚
     */
    private String THICK;
    /**
     * 序号
     */
    private String SEQNO;


    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getPARTSDRAWINGNAME() {
        return PARTSDRAWINGNAME;
    }

    public void setPARTSDRAWINGNAME(String PARTSDRAWINGNAME) {
        this.PARTSDRAWINGNAME = PARTSDRAWINGNAME;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public String getCOMPONENTDRAWINGNAME() {
        return COMPONENTDRAWINGNAME;
    }

    public void setCOMPONENTDRAWINGNAME(String COMPONENTDRAWINGNAME) {
        this.COMPONENTDRAWINGNAME = COMPONENTDRAWINGNAME;
    }

    public String getMRL() {
        return MRL;
    }

    public void setMRL(String MRL) {
        this.MRL = MRL;
    }

    public String getTHICK() {
        return THICK;
    }

    public void setTHICK(String THICK) {
        this.THICK = THICK;
    }

    public String getSEQNO() {
        return SEQNO;
    }

    public void setSEQNO(String SEQNO) {
        this.SEQNO = SEQNO;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMBY1() {
        return MOMBY1;
    }

    public void setMOMBY1(String MOMBY1) {
        this.MOMBY1 = MOMBY1;
    }

    public String getMOMBY2() {
        return MOMBY2;
    }

    public void setMOMBY2(String MOMBY2) {
        this.MOMBY2 = MOMBY2;
    }

    public String getMOMBY3() {
        return MOMBY3;
    }

    public void setMOMBY3(String MOMBY3) {
        this.MOMBY3 = MOMBY3;
    }

    public String getMOMBY4() {
        return MOMBY4;
    }

    public void setMOMBY4(String MOMBY4) {
        this.MOMBY4 = MOMBY4;
    }

    public String getMOMBY5() {
        return MOMBY5;
    }

    public void setMOMBY5(String MOMBY5) {
        this.MOMBY5 = MOMBY5;
    }

    public String getMOMBY6() {
        return MOMBY6;
    }

    public void setMOMBY6(String MOMBY6) {
        this.MOMBY6 = MOMBY6;
    }

    public String getMOMBY7() {
        return MOMBY7;
    }

    public void setMOMBY7(String MOMBY7) {
        this.MOMBY7 = MOMBY7;
    }

    public String getMOMBY8() {
        return MOMBY8;
    }

    public void setMOMBY8(String MOMBY8) {
        this.MOMBY8 = MOMBY8;
    }

    public String getMOMBY9() {
        return MOMBY9;
    }

    public void setMOMBY9(String MOMBY9) {
        this.MOMBY9 = MOMBY9;
    }

    public String getMOMBY10() {
        return MOMBY10;
    }

    public void setMOMBY10(String MOMBY10) {
        this.MOMBY10 = MOMBY10;
    }

    public String getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(String MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }

    public String getCOMPONENTORDERBATCHID() {
        return COMPONENTORDERBATCHID;
    }

    public void setCOMPONENTORDERBATCHID(String COMPONENTORDERBATCHID) {
        this.COMPONENTORDERBATCHID = COMPONENTORDERBATCHID;
    }

    public String getCOMPONENTGID() {
        return COMPONENTGID;
    }

    public void setCOMPONENTGID(String COMPONENTGID) {
        this.COMPONENTGID = COMPONENTGID;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public BigDecimal getYPQTY() {
        return YPQTY;
    }

    public void setYPQTY(BigDecimal YPQTY) {
        this.YPQTY = YPQTY;
    }

    public BigDecimal getBCQTY() {
        return BCQTY;
    }

    public void setBCQTY(BigDecimal BCQTY) {
        this.BCQTY = BCQTY;
    }

    public String getPLNUMBER() {
        return PLNUMBER;
    }

    public void setPLNUMBER(String PLNUMBER) {
        this.PLNUMBER = PLNUMBER;
    }

    public String getPBSTYLE() {
        return PBSTYLE;
    }

    public void setPBSTYLE(String PBSTYLE) {
        this.PBSTYLE = PBSTYLE;
    }

    public String getPBBL() {
        return PBBL;
    }

    public void setPBBL(String PBBL) {
        this.PBBL = PBBL;
    }

    public String getBZ() {
        return BZ;
    }

    public void setBZ(String BZ) {
        this.BZ = BZ;
    }

    public String getMOMCREATEEDIT_CREATEDBY() {
        return MOMCREATEEDIT_CREATEDBY;
    }

    public void setMOMCREATEEDIT_CREATEDBY(String MOMCREATEEDIT_CREATEDBY) {
        this.MOMCREATEEDIT_CREATEDBY = MOMCREATEEDIT_CREATEDBY;
    }

    public Date getMOMCREATEEDIT_CREATEDON() {
        return MOMCREATEEDIT_CREATEDON;
    }

    public void setMOMCREATEEDIT_CREATEDON(Date MOMCREATEEDIT_CREATEDON) {
        this.MOMCREATEEDIT_CREATEDON = MOMCREATEEDIT_CREATEDON;
    }

    public String getMOMCREATEEDIT_LASTCHANGEDBY() {
        return MOMCREATEEDIT_LASTCHANGEDBY;
    }

    public void setMOMCREATEEDIT_LASTCHANGEDBY(String MOMCREATEEDIT_LASTCHANGEDBY) {
        this.MOMCREATEEDIT_LASTCHANGEDBY = MOMCREATEEDIT_LASTCHANGEDBY;
    }

    public Date getMOMCREATEEDIT_LASTCHANGEDON() {
        return MOMCREATEEDIT_LASTCHANGEDON;
    }

    public void setMOMCREATEEDIT_LASTCHANGEDON(Date MOMCREATEEDIT_LASTCHANGEDON) {
        this.MOMCREATEEDIT_LASTCHANGEDON = MOMCREATEEDIT_LASTCHANGEDON;
    }

    public String getYCLXX() {
        return YCLXX;
    }

    public void setYCLXX(String YCLXX) {
        this.YCLXX = YCLXX;
    }

    public String getYCLBH() {
        return YCLBH;
    }

    public void setYCLBH(String YCLBH) {
        this.YCLBH = YCLBH;
    }

    public Integer getPBCS() {
        return PBCS;
    }

    public void setPBCS(Integer PBCS) {
        this.PBCS = PBCS;
    }

    public String getPARTORDERPLANID() {
        return PARTORDERPLANID;
    }

    public void setPARTORDERPLANID(String PARTORDERPLANID) {
        this.PARTORDERPLANID = PARTORDERPLANID;
    }

    public String getWJMC1() {
        return WJMC1;
    }

    public void setWJMC1(String WJMC1) {
        this.WJMC1 = WJMC1;
    }

    public String getWJID1() {
        return WJID1;
    }

    public void setWJID1(String WJID1) {
        this.WJID1 = WJID1;
    }

    public String getWJMC2() {
        return WJMC2;
    }

    public void setWJMC2(String WJMC2) {
        this.WJMC2 = WJMC2;
    }

    public String getWJID2() {
        return WJID2;
    }

    public void setWJID2(String WJID2) {
        this.WJID2 = WJID2;
    }

    public String getPLJL() {
        return PLJL;
    }

    public void setPLJL(String PLJL) {
        this.PLJL = PLJL;
    }


}
