package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.dgmomckgl.entity;

import java.sql.Clob;
import java.util.List;

/**
 * @author LJ
 * @date 2023/7/26$
 * @see
 */
public class WarehousingDetail {
    private String id;
    private String parentid;
    private String momproductname;
    private String momproductnumber;
    private String mominspectioncode;
    private String momspecifications;
    private String mommaterialquality;
    private String momdiameter;
    private String momwallthickness;
    private String momunit;
    private String momquantity;
    private String momlength;
    private String momnotes;
    private Clob notes;
    private String momjobnumber;
    private String momcomponentdrawingno;
    private String momredflushstate;
    private List<CodingInventoryData>  codelist;

    public List<CodingInventoryData> getCodelist() {
        return codelist;
    }

    public void setCodelist(List<CodingInventoryData> codelist) {
        this.codelist = codelist;
    }

    public String getMomredflushstate() {
        return momredflushstate;
    }

    public void setMomredflushstate(String momredflushstate) {
        this.momredflushstate = momredflushstate;
    }

    public Clob getNotes() {
        return notes;
    }

    public void setNotes(Clob notes) {
        this.notes = notes;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getParentid() {
        return parentid;
    }

    public void setParentid(String parentid) {
        this.parentid = parentid;
    }

    public String getMomproductname() {
        return momproductname;
    }

    public void setMomproductname(String momproductname) {
        this.momproductname = momproductname;
    }

    public String getMomproductnumber() {
        return momproductnumber;
    }

    public void setMomproductnumber(String momproductnumber) {
        this.momproductnumber = momproductnumber;
    }

    public String getMominspectioncode() {
        return mominspectioncode;
    }

    public void setMominspectioncode(String mominspectioncode) {
        this.mominspectioncode = mominspectioncode;
    }

    public String getMomspecifications() {
        return momspecifications;
    }

    public void setMomspecifications(String momspecifications) {
        this.momspecifications = momspecifications;
    }

    public String getMommaterialquality() {
        return mommaterialquality;
    }

    public void setMommaterialquality(String mommaterialquality) {
        this.mommaterialquality = mommaterialquality;
    }

    public String getMomdiameter() {
        return momdiameter;
    }

    public void setMomdiameter(String momdiameter) {
        this.momdiameter = momdiameter;
    }

    public String getMomwallthickness() {
        return momwallthickness;
    }

    public void setMomwallthickness(String momwallthickness) {
        this.momwallthickness = momwallthickness;
    }

    public String getMomunit() {
        return momunit;
    }

    public void setMomunit(String momunit) {
        this.momunit = momunit;
    }

    public String getMomquantity() {
        return momquantity;
    }

    public void setMomquantity(String momquantity) {
        this.momquantity = momquantity;
    }

    public String getMomlength() {
        return momlength;
    }

    public void setMomlength(String momlength) {
        this.momlength = momlength;
    }

    public String getMomnotes() {
        return momnotes;
    }

    public void setMomnotes(String momnotes) {
        this.momnotes = momnotes;
    }

    public String getMomjobnumber() {
        return momjobnumber;
    }

    public void setMomjobnumber(String momjobnumber) {
        this.momjobnumber = momjobnumber;
    }

    public String getMomcomponentdrawingno() {
        return momcomponentdrawingno;
    }

    public void setMomcomponentdrawingno(String momcomponentdrawingno) {
        this.momcomponentdrawingno = momcomponentdrawingno;
    }
}
