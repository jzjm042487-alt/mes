package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.dgmomckgl.entity;

import org.apache.ignite.internal.util.typedef.internal.S;
import org.apache.kafka.common.protocol.types.Field;

/**
 * @author LJ
 * @date 2023/7/24$
 * @see
 */
//物料基础信息
public class MatterMangement {
        private String id;
        private String  mommaterialname;//物料名称
        private String  mommaterialcode;//物料编码
        private String  mommaterialtype;//物料类型
        private String  mommaterialstatus;//物料状态
        private String  momdiameter;//外径
        private String  momwallthickness;//壁厚
        private String  mommaterialquality;//材质
        private String  momunit;//计量单位
        private String  momnotes;//备注
        private String momcreateedit_createdon;//新增时间
        private String momcreateedit_lastchangedon;//上次修改时间

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMommaterialname() {
        return mommaterialname;
    }

    public void setMommaterialname(String mommaterialname) {
        this.mommaterialname = mommaterialname;
    }

    public String getMommaterialcode() {
        return mommaterialcode;
    }

    public void setMommaterialcode(String mommaterialcode) {
        this.mommaterialcode = mommaterialcode;
    }

    public String getMommaterialtype() {
        return mommaterialtype;
    }

    public void setMommaterialtype(String mommaterialtype) {
        this.mommaterialtype = mommaterialtype;
    }

    public String getMommaterialstatus() {
        return mommaterialstatus;
    }

    public void setMommaterialstatus(String mommaterialstatus) {
        this.mommaterialstatus = mommaterialstatus;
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

    public String getMommaterialquality() {
        return mommaterialquality;
    }

    public void setMommaterialquality(String mommaterialquality) {
        this.mommaterialquality = mommaterialquality;
    }

    public String getMomunit() {
        return momunit;
    }

    public void setMomunit(String momunit) {
        this.momunit = momunit;
    }

    public String getMomnotes() {
        return momnotes;
    }

    public void setMomnotes(String momnotes) {
        this.momnotes = momnotes;
    }

    public String getMomcreateedit_createdon() {
        return momcreateedit_createdon;
    }

    public void setMomcreateedit_createdon(String momcreateedit_createdon) {
        this.momcreateedit_createdon = momcreateedit_createdon;
    }

    public String getMomcreateedit_lastchangedon() {
        return momcreateedit_lastchangedon;
    }

    public void setMomcreateedit_lastchangedon(String momcreateedit_lastchangedon) {
        this.momcreateedit_lastchangedon = momcreateedit_lastchangedon;
    }
}
