package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.entity;

import java.util.Date;

/**
 * 焊缝明细表（子表）
 * <p>与 {@link DGMOMPTDGMOMGLLXHFB} 为一对多主子关系；与 {@link DGMOMPTWELDQCTASK} 为平级一一对应，见 {@link WeldingTaskTableRelation}</p>
 * <p>对应表：{@value #TABLE_NAME}</p>
 */
public class DGMOMPTDGMOMGLLXHFMXB {

    public static final String TABLE_NAME = "DGMOMPTDGMOMGLLXHFMXB";

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String ID;

    /**
     * 备用字段1
     */
    private String MOMBY1;

    /**
     * 备用字段10
     */
    private String MOMBY10;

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

    private String MOMCREATEEDIT_CREATEDBY;

    private Date MOMCREATEEDIT_CREATEDON;

    private String MOMCREATEEDIT_LASTCHANGEDBY;

    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态(0:有效，1:无效)-0: 有效,1: 无效,
     */
    private String MOMDATASTATE;

    /**
     * 是否弃用(0:否，1: 是)-0: 否,1: 是,
     */
    private String MOMLSABANDON;

    /**
     * 报工记录id
     */
    private String MOMREPORTID;

    /**
     * 焊缝编号
     */
    private String MOMWELDCODE;

    /**
     * 上级对象主键，主子关联 DGMOMPTDGMOMGLLXHFB.ID
     */
    private String PARENTID;

    /**
     * 数据所属车间
     */
    private String WORKSHOPID;

    /**
     * 是否占用(0:否，1: 是)
     */
    private String MOMISOCCUPY;

    /**
     * 派工单id
     */
    private String DISPATCHORDERID;

    private String QCSYNCWELD;

    /**
     * 根在制品ID
     */
    private String GZZPID;

    /**
     * 焊缝位置序号
     */
    private String HKWZXH;

    /**
     * 当前在制品ID
     */
    private String ZZPID;

    /**
     * 流程号编制明细id
     */
    private String MOMBHBZMXID;

    /**
     * 流程号
     */
    private String MOMPROCESSNO;

    /**
     * 拼法主表id
     */
    private String MOMSPELLINGID;

    private String GATHER_TIME;

    private String LOWER_I;

    private String LOWER_V;

    private String REMARKS;

    private String UPPER_I;

    private String UPPER_V;

    private String WELDINGTORCH_NO;

    private String WELDING_ENDTIME;

    private String WELDING_ORDER;

    private String WELDING_STARTTIME;

    private String WELDING_TYPE;

    /**
     * 是否占用(0:否，1: 是) 虚拟占用
     */
    private String MOMISOCCUPYXN;

    /**
     * 虚拟根在制品ID
     */
    private String GZZPIDXN;

    /**
     * 虚拟焊缝位置序号
     */
    private String HKWZXHXN;

    /**
     * 虚拟当前在制品ID
     */
    private String ZZPIDXN;

    /**
     * 虚拟1
     */
    private String GATHER_TIMEXN;

    /**
     * 虚拟2
     */
    private String WELDING_ORDERXN;

    /**
     * 虚拟3
     */
    private String WELDING_TYPEXN;

    /**
     * 虚拟4
     */
    private String REMARKSX;

    /**
     * 虚拟5
     */
    private String WELDING_ENDTIMEXN;

    /**
     * 虚拟6
     */
    private String WELDING_STARTTIMEXN;

    /**
     * 虚拟7
     */
    private String LOWER_IXN;

    /**
     * 虚拟8
     */
    private String LOWER_VXN;

    /**
     * 虚拟9
     */
    private String UPPER_IXN;

    /**
     * 虚拟10
     */
    private String UPPER_VXN;

    /**
     * 虚拟11
     */
    private String WELDINGTORCH_NOXN;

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

    public String getMOMBY10() {
        return MOMBY10;
    }

    public void setMOMBY10(String MOMBY10) {
        this.MOMBY10 = MOMBY10;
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

    public String getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(String MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public String getMOMREPORTID() {
        return MOMREPORTID;
    }

    public void setMOMREPORTID(String MOMREPORTID) {
        this.MOMREPORTID = MOMREPORTID;
    }

    public String getMOMWELDCODE() {
        return MOMWELDCODE;
    }

    public void setMOMWELDCODE(String MOMWELDCODE) {
        this.MOMWELDCODE = MOMWELDCODE;
    }

    public String getPARENTID() {
        return PARENTID;
    }

    public void setPARENTID(String PARENTID) {
        this.PARENTID = PARENTID;
    }

    public String getWORKSHOPID() {
        return WORKSHOPID;
    }

    public void setWORKSHOPID(String WORKSHOPID) {
        this.WORKSHOPID = WORKSHOPID;
    }

    public String getMOMISOCCUPY() {
        return MOMISOCCUPY;
    }

    public void setMOMISOCCUPY(String MOMISOCCUPY) {
        this.MOMISOCCUPY = MOMISOCCUPY;
    }

    public String getDISPATCHORDERID() {
        return DISPATCHORDERID;
    }

    public void setDISPATCHORDERID(String DISPATCHORDERID) {
        this.DISPATCHORDERID = DISPATCHORDERID;
    }

    public String getQCSYNCWELD() {
        return QCSYNCWELD;
    }

    public void setQCSYNCWELD(String QCSYNCWELD) {
        this.QCSYNCWELD = QCSYNCWELD;
    }

    public String getGZZPID() {
        return GZZPID;
    }

    public void setGZZPID(String GZZPID) {
        this.GZZPID = GZZPID;
    }

    public String getHKWZXH() {
        return HKWZXH;
    }

    public void setHKWZXH(String HKWZXH) {
        this.HKWZXH = HKWZXH;
    }

    public String getZZPID() {
        return ZZPID;
    }

    public void setZZPID(String ZZPID) {
        this.ZZPID = ZZPID;
    }

    public String getMOMBHBZMXID() {
        return MOMBHBZMXID;
    }

    public void setMOMBHBZMXID(String MOMBHBZMXID) {
        this.MOMBHBZMXID = MOMBHBZMXID;
    }

    public String getMOMPROCESSNO() {
        return MOMPROCESSNO;
    }

    public void setMOMPROCESSNO(String MOMPROCESSNO) {
        this.MOMPROCESSNO = MOMPROCESSNO;
    }

    public String getMOMSPELLINGID() {
        return MOMSPELLINGID;
    }

    public void setMOMSPELLINGID(String MOMSPELLINGID) {
        this.MOMSPELLINGID = MOMSPELLINGID;
    }

    public String getGATHER_TIME() {
        return GATHER_TIME;
    }

    public void setGATHER_TIME(String GATHER_TIME) {
        this.GATHER_TIME = GATHER_TIME;
    }

    public String getLOWER_I() {
        return LOWER_I;
    }

    public void setLOWER_I(String LOWER_I) {
        this.LOWER_I = LOWER_I;
    }

    public String getLOWER_V() {
        return LOWER_V;
    }

    public void setLOWER_V(String LOWER_V) {
        this.LOWER_V = LOWER_V;
    }

    public String getREMARKS() {
        return REMARKS;
    }

    public void setREMARKS(String REMARKS) {
        this.REMARKS = REMARKS;
    }

    public String getUPPER_I() {
        return UPPER_I;
    }

    public void setUPPER_I(String UPPER_I) {
        this.UPPER_I = UPPER_I;
    }

    public String getUPPER_V() {
        return UPPER_V;
    }

    public void setUPPER_V(String UPPER_V) {
        this.UPPER_V = UPPER_V;
    }

    public String getWELDINGTORCH_NO() {
        return WELDINGTORCH_NO;
    }

    public void setWELDINGTORCH_NO(String WELDINGTORCH_NO) {
        this.WELDINGTORCH_NO = WELDINGTORCH_NO;
    }

    public String getWELDING_ENDTIME() {
        return WELDING_ENDTIME;
    }

    public void setWELDING_ENDTIME(String WELDING_ENDTIME) {
        this.WELDING_ENDTIME = WELDING_ENDTIME;
    }

    public String getWELDING_ORDER() {
        return WELDING_ORDER;
    }

    public void setWELDING_ORDER(String WELDING_ORDER) {
        this.WELDING_ORDER = WELDING_ORDER;
    }

    public String getWELDING_STARTTIME() {
        return WELDING_STARTTIME;
    }

    public void setWELDING_STARTTIME(String WELDING_STARTTIME) {
        this.WELDING_STARTTIME = WELDING_STARTTIME;
    }

    public String getWELDING_TYPE() {
        return WELDING_TYPE;
    }

    public void setWELDING_TYPE(String WELDING_TYPE) {
        this.WELDING_TYPE = WELDING_TYPE;
    }

    public String getMOMISOCCUPYXN() {
        return MOMISOCCUPYXN;
    }

    public void setMOMISOCCUPYXN(String MOMISOCCUPYXN) {
        this.MOMISOCCUPYXN = MOMISOCCUPYXN;
    }

    public String getGZZPIDXN() {
        return GZZPIDXN;
    }

    public void setGZZPIDXN(String GZZPIDXN) {
        this.GZZPIDXN = GZZPIDXN;
    }

    public String getHKWZXHXN() {
        return HKWZXHXN;
    }

    public void setHKWZXHXN(String HKWZXHXN) {
        this.HKWZXHXN = HKWZXHXN;
    }

    public String getZZPIDXN() {
        return ZZPIDXN;
    }

    public void setZZPIDXN(String ZZPIDXN) {
        this.ZZPIDXN = ZZPIDXN;
    }

    public String getGATHER_TIMEXN() {
        return GATHER_TIMEXN;
    }

    public void setGATHER_TIMEXN(String GATHER_TIMEXN) {
        this.GATHER_TIMEXN = GATHER_TIMEXN;
    }

    public String getWELDING_ORDERXN() {
        return WELDING_ORDERXN;
    }

    public void setWELDING_ORDERXN(String WELDING_ORDERXN) {
        this.WELDING_ORDERXN = WELDING_ORDERXN;
    }

    public String getWELDING_TYPEXN() {
        return WELDING_TYPEXN;
    }

    public void setWELDING_TYPEXN(String WELDING_TYPEXN) {
        this.WELDING_TYPEXN = WELDING_TYPEXN;
    }

    public String getREMARKSX() {
        return REMARKSX;
    }

    public void setREMARKSX(String REMARKSX) {
        this.REMARKSX = REMARKSX;
    }

    public String getWELDING_ENDTIMEXN() {
        return WELDING_ENDTIMEXN;
    }

    public void setWELDING_ENDTIMEXN(String WELDING_ENDTIMEXN) {
        this.WELDING_ENDTIMEXN = WELDING_ENDTIMEXN;
    }

    public String getWELDING_STARTTIMEXN() {
        return WELDING_STARTTIMEXN;
    }

    public void setWELDING_STARTTIMEXN(String WELDING_STARTTIMEXN) {
        this.WELDING_STARTTIMEXN = WELDING_STARTTIMEXN;
    }

    public String getLOWER_IXN() {
        return LOWER_IXN;
    }

    public void setLOWER_IXN(String LOWER_IXN) {
        this.LOWER_IXN = LOWER_IXN;
    }

    public String getLOWER_VXN() {
        return LOWER_VXN;
    }

    public void setLOWER_VXN(String LOWER_VXN) {
        this.LOWER_VXN = LOWER_VXN;
    }

    public String getUPPER_IXN() {
        return UPPER_IXN;
    }

    public void setUPPER_IXN(String UPPER_IXN) {
        this.UPPER_IXN = UPPER_IXN;
    }

    public String getUPPER_VXN() {
        return UPPER_VXN;
    }

    public void setUPPER_VXN(String UPPER_VXN) {
        this.UPPER_VXN = UPPER_VXN;
    }

    public String getWELDINGTORCH_NOXN() {
        return WELDINGTORCH_NOXN;
    }

    public void setWELDINGTORCH_NOXN(String WELDINGTORCH_NOXN) {
        this.WELDINGTORCH_NOXN = WELDINGTORCH_NOXN;
    }

}
