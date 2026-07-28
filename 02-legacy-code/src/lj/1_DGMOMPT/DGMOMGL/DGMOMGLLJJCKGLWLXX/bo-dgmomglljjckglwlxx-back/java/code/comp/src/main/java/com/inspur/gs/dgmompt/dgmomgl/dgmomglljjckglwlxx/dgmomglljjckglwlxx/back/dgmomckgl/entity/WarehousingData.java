package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.dgmomckgl.entity;

import org.apache.ignite.internal.util.typedef.internal.S;

import java.util.List;

/**
 * @author LJ
 * @date 2023/7/26$
 * @see
 */
public class WarehousingData {
            private String id;
            private String momnumber;
            private String momwarehousingunit;
            private String momwarehousingwarehouse;
            private String mombranch;
            private String momassignmentgroup;
            private String momhandledby;//经手人
            private String momdocumenttime;
            private String momdocumenttype;
            private String momworkorderremarks;
            private List<WarehousingDetail> warehousingDetails;
            private String momdocumentstatus;
            private String momhandledbyid;//经手人id
            private String momtotallength;
            private String momtotalnumber;
            private String momwarehousingtime;
            private String mominspectioncode;
            private String momproductname;
            private String momdatastate;
            private String momproductnumber;

    public String getMomproductnumber() {
        return momproductnumber;
    }

    public void setMomproductnumber(String momproductnumber) {
        this.momproductnumber = momproductnumber;
    }

    public String getMomdatastate() {
        return momdatastate;
    }

    public void setMomdatastate(String momdatastate) {
        this.momdatastate = momdatastate;
    }

    public String getMomproductname() {
        return momproductname;
    }

    public void setMomproductname(String momproductname) {
        this.momproductname = momproductname;
    }

    public String getMominspectioncode() {
        return mominspectioncode;
    }

    public void setMominspectioncode(String mominspectioncode) {
        this.mominspectioncode = mominspectioncode;
    }

    public String getMomtotallength() {
        return momtotallength;
    }

    public void setMomtotallength(String momtotallength) {
        this.momtotallength = momtotallength;
    }

    public String getMomtotalnumber() {
        return momtotalnumber;
    }

    public void setMomtotalnumber(String momtotalnumber) {
        this.momtotalnumber = momtotalnumber;
    }

    public String getMomwarehousingtime() {
        return momwarehousingtime;
    }

    public void setMomwarehousingtime(String momwarehousingtime) {
        this.momwarehousingtime = momwarehousingtime;
    }

    public String getMomhandledbyid() {
        return momhandledbyid;
    }

    public void setMomhandledbyid(String momhandledbyid) {
        this.momhandledbyid = momhandledbyid;
    }

    public String getMomdocumentstatus() {
        return momdocumentstatus;
    }

    public void setMomdocumentstatus(String momdocumentstatus) {
        this.momdocumentstatus = momdocumentstatus;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMomnumber() {
        return momnumber;
    }

    public void setMomnumber(String momnumber) {
        this.momnumber = momnumber;
    }

    public String getMomwarehousingunit() {
        return momwarehousingunit;
    }

    public void setMomwarehousingunit(String momwarehousingunit) {
        this.momwarehousingunit = momwarehousingunit;
    }

    public String getMomwarehousingwarehouse() {
        return momwarehousingwarehouse;
    }

    public void setMomwarehousingwarehouse(String momwarehousingwarehouse) {
        this.momwarehousingwarehouse = momwarehousingwarehouse;
    }

    public String getMombranch() {
        return mombranch;
    }

    public void setMombranch(String mombranch) {
        this.mombranch = mombranch;
    }

    public String getMomassignmentgroup() {
        return momassignmentgroup;
    }

    public void setMomassignmentgroup(String momassignmentgroup) {
        this.momassignmentgroup = momassignmentgroup;
    }

    public String getMomhandledby() {
        return momhandledby;
    }

    public void setMomhandledby(String momhandledby) {
        this.momhandledby = momhandledby;
    }

    public String getMomdocumenttime() {
        return momdocumenttime;
    }

    public void setMomdocumenttime(String momdocumenttime) {
        this.momdocumenttime = momdocumenttime;
    }

    public String getMomdocumenttype() {
        return momdocumenttype;
    }

    public void setMomdocumenttype(String momdocumenttype) {
        this.momdocumenttype = momdocumenttype;
    }

    public String getMomworkorderremarks() {
        return momworkorderremarks;
    }

    public void setMomworkorderremarks(String momworkorderremarks) {
        this.momworkorderremarks = momworkorderremarks;
    }

    public List<WarehousingDetail> getWarehousingDetails() {
        return warehousingDetails;
    }

    public void setWarehousingDetails(List<WarehousingDetail> warehousingDetails) {
        this.warehousingDetails = warehousingDetails;
    }
}
