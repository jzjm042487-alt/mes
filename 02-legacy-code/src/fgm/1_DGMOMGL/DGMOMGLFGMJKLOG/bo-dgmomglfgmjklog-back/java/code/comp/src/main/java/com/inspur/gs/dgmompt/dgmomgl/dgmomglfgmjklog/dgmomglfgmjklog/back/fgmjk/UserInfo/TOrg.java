package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.UserInfo;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 临时组织表 T_ORG 实体
 */
public class TOrg {

    /** 组织ID(主键) */
    private String C_ORG_ID;
    /** 组织顺序 */
    private BigDecimal C_ORG_SEQUENCE;
    /** 数据版本号 */
    private BigDecimal VERSION;
    /** 状态:1-有效 0-无效 */
    private BigDecimal STATUS;
    /** 组织简称 */
    private String C_ORG_SIMPLECNAME;
    /** 组织全称 */
    private String C_ORG_FULLCNAME;
    /** 组织层级 */
    private String C_ORG_LEVEL;
    /** 上级组织ID及名称 */
    private String C_ORG_PARENTID;
    /** 组织类别代码 */
    private String C_ORG_CATECODE;
    /** 主要负责人 */
    private String C_MAIN_FZR;
    /** 其他负责人 */
    private String C_OTHER_FZR;
    /** 对应核算/关联单位 */
    private String C_ORG_DC_GL;
    /** 组织成立日期 */
    private Date C_ORG_STARTDATE;
    /** 组织解散/失效日期 */
    private Date C_ORG_ENDDATE;
    /** 是否机构配置:是/否 */
    private String C_ORG_JGPZ;
    /** 是否虚拟组织:是/否 */
    private String C_ORG_FICTITIOUS;
    /** 是否联合组织:是/否 */
    private String C_ORG_JOINTORG;
    /** 是否已同步到浪潮库: 0-未同步 1-已同步，已同步的不会二次同步 */
    private BigDecimal C_LANGCHAO_SYNCED;
    private String CREATEUSER;
    private Date CREATETIME;
    private String MODIFYUSER;
    private Date MODIFYDATE;

    public String getC_ORG_ID() {
        return C_ORG_ID;
    }

    public void setC_ORG_ID(String c_ORG_ID) {
        C_ORG_ID = c_ORG_ID;
    }

    public BigDecimal getC_ORG_SEQUENCE() {
        return C_ORG_SEQUENCE;
    }

    public void setC_ORG_SEQUENCE(BigDecimal c_ORG_SEQUENCE) {
        C_ORG_SEQUENCE = c_ORG_SEQUENCE;
    }

    public BigDecimal getVERSION() {
        return VERSION;
    }

    public void setVERSION(BigDecimal VERSION) {
        this.VERSION = VERSION;
    }

    public BigDecimal getSTATUS() {
        return STATUS;
    }

    public void setSTATUS(BigDecimal STATUS) {
        this.STATUS = STATUS;
    }

    public String getC_ORG_SIMPLECNAME() {
        return C_ORG_SIMPLECNAME;
    }

    public void setC_ORG_SIMPLECNAME(String c_ORG_SIMPLECNAME) {
        C_ORG_SIMPLECNAME = c_ORG_SIMPLECNAME;
    }

    public String getC_ORG_FULLCNAME() {
        return C_ORG_FULLCNAME;
    }

    public void setC_ORG_FULLCNAME(String c_ORG_FULLCNAME) {
        C_ORG_FULLCNAME = c_ORG_FULLCNAME;
    }

    public String getC_ORG_LEVEL() {
        return C_ORG_LEVEL;
    }

    public void setC_ORG_LEVEL(String c_ORG_LEVEL) {
        C_ORG_LEVEL = c_ORG_LEVEL;
    }

    public String getC_ORG_PARENTID() {
        return C_ORG_PARENTID;
    }

    public void setC_ORG_PARENTID(String c_ORG_PARENTID) {
        C_ORG_PARENTID = c_ORG_PARENTID;
    }

    public String getC_ORG_CATECODE() {
        return C_ORG_CATECODE;
    }

    public void setC_ORG_CATECODE(String c_ORG_CATECODE) {
        C_ORG_CATECODE = c_ORG_CATECODE;
    }

    public String getC_MAIN_FZR() {
        return C_MAIN_FZR;
    }

    public void setC_MAIN_FZR(String c_MAIN_FZR) {
        C_MAIN_FZR = c_MAIN_FZR;
    }

    public String getC_OTHER_FZR() {
        return C_OTHER_FZR;
    }

    public void setC_OTHER_FZR(String c_OTHER_FZR) {
        C_OTHER_FZR = c_OTHER_FZR;
    }

    public String getC_ORG_DC_GL() {
        return C_ORG_DC_GL;
    }

    public void setC_ORG_DC_GL(String c_ORG_DC_GL) {
        C_ORG_DC_GL = c_ORG_DC_GL;
    }

    public Date getC_ORG_STARTDATE() {
        return C_ORG_STARTDATE;
    }

    public void setC_ORG_STARTDATE(Date c_ORG_STARTDATE) {
        C_ORG_STARTDATE = c_ORG_STARTDATE;
    }

    public Date getC_ORG_ENDDATE() {
        return C_ORG_ENDDATE;
    }

    public void setC_ORG_ENDDATE(Date c_ORG_ENDDATE) {
        C_ORG_ENDDATE = c_ORG_ENDDATE;
    }

    public String getC_ORG_JGPZ() {
        return C_ORG_JGPZ;
    }

    public void setC_ORG_JGPZ(String c_ORG_JGPZ) {
        C_ORG_JGPZ = c_ORG_JGPZ;
    }

    public String getC_ORG_FICTITIOUS() {
        return C_ORG_FICTITIOUS;
    }

    public void setC_ORG_FICTITIOUS(String c_ORG_FICTITIOUS) {
        C_ORG_FICTITIOUS = c_ORG_FICTITIOUS;
    }

    public String getC_ORG_JOINTORG() {
        return C_ORG_JOINTORG;
    }

    public void setC_ORG_JOINTORG(String c_ORG_JOINTORG) {
        C_ORG_JOINTORG = c_ORG_JOINTORG;
    }

    public BigDecimal getC_LANGCHAO_SYNCED() {
        return C_LANGCHAO_SYNCED;
    }

    public void setC_LANGCHAO_SYNCED(BigDecimal c_LANGCHAO_SYNCED) {
        C_LANGCHAO_SYNCED = c_LANGCHAO_SYNCED;
    }

    public String getCREATEUSER() {
        return CREATEUSER;
    }

    public void setCREATEUSER(String CREATEUSER) {
        this.CREATEUSER = CREATEUSER;
    }

    public Date getCREATETIME() {
        return CREATETIME;
    }

    public void setCREATETIME(Date CREATETIME) {
        this.CREATETIME = CREATETIME;
    }

    public String getMODIFYUSER() {
        return MODIFYUSER;
    }

    public void setMODIFYUSER(String MODIFYUSER) {
        this.MODIFYUSER = MODIFYUSER;
    }

    public Date getMODIFYDATE() {
        return MODIFYDATE;
    }

    public void setMODIFYDATE(Date MODIFYDATE) {
        this.MODIFYDATE = MODIFYDATE;
    }
}
