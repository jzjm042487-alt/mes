package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.majorprocessesmanagevo.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.zj.conver.ConversionRule;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.zj.conver.TypeConversion;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @Author sym
 * @name MajorProcessManagementVo
 * @title null.java
 * @Date 2024:02:26 16:37:11
 **/
public class MajorProcessManagementVo {
    //
    private String BATCHID;
    @TypeConversion(source = Date.class ,target = String.class,conversionRule = @ConversionRule(type = "date",regular = "yyyy-MM-dd HH:mm:ss"))
    private String BEGINDATE;
    //工号
    private String MOMJOBNUMBER;
    //部件图号
    private String MOMPARTSDRAWINGNUMBER;
    //零件图号
    private String COMPONENTDRAWINGNUMBER;
    //流程号
    private String MOMCODENUMBER;
    //厂区
    private String MOMPLANTNAME;
    //工序数量
    private BigDecimal PROCESSESCOUNT;
    //总工时
    private BigDecimal TOTALMANHOUR;
    //提交工时
    private BigDecimal SUBMITWORKINGHOURS;
    //已下发数量
    private BigDecimal ISSUEDCOUNT;
    //当前工序明细
    private String CURRENTDETAILEDPROCESS;


    public String getBATCHID() {
        return BATCHID;
    }

    public void setBATCHID(String BATCHID) {
        this.BATCHID = BATCHID;
    }

    public String getBEGINDATE() {
        return BEGINDATE;
    }

    public void setBEGINDATE(String BEGINDATE) {
        this.BEGINDATE = BEGINDATE;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPARTSDRAWINGNUMBER() {
        return MOMPARTSDRAWINGNUMBER;
    }

    public void setMOMPARTSDRAWINGNUMBER(String MOMPARTSDRAWINGNUMBER) {
        this.MOMPARTSDRAWINGNUMBER = MOMPARTSDRAWINGNUMBER;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public String getMOMCODENUMBER() {
        return MOMCODENUMBER;
    }

    public void setMOMCODENUMBER(String MOMCODENUMBER) {
        this.MOMCODENUMBER = MOMCODENUMBER;
    }

    public String getMOMPLANTNAME() {
        return MOMPLANTNAME;
    }

    public void setMOMPLANTNAME(String MOMPLANTNAME) {
        this.MOMPLANTNAME = MOMPLANTNAME;
    }

    public BigDecimal getPROCESSESCOUNT() {
        return PROCESSESCOUNT;
    }

    public void setPROCESSESCOUNT(BigDecimal PROCESSESCOUNT) {
        this.PROCESSESCOUNT = PROCESSESCOUNT;
    }

    public BigDecimal getTOTALMANHOUR() {
        return TOTALMANHOUR;
    }

    public void setTOTALMANHOUR(BigDecimal TOTALMANHOUR) {
        this.TOTALMANHOUR = TOTALMANHOUR;
    }

    public BigDecimal getISSUEDCOUNT() {
        return ISSUEDCOUNT;
    }

    public void setISSUEDCOUNT(BigDecimal ISSUEDCOUNT) {
        this.ISSUEDCOUNT = ISSUEDCOUNT;
    }

    public String getCURRENTDETAILEDPROCESS() {
        return CURRENTDETAILEDPROCESS;
    }

    public void setCURRENTDETAILEDPROCESS(String CURRENTDETAILEDPROCESS) {
        this.CURRENTDETAILEDPROCESS = CURRENTDETAILEDPROCESS;
    }

    public BigDecimal getSUBMITWORKINGHOURS() {
        return SUBMITWORKINGHOURS;
    }

    public void setSUBMITWORKINGHOURS(BigDecimal SUBMITWORKINGHOURS) {
        this.SUBMITWORKINGHOURS = SUBMITWORKINGHOURS;
    }
}
