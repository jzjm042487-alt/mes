package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;


/**
 * DGMOMPTMOMDGFGMPLMLJQD(PLM零件清单)
 * 字段名与 Oracle 列名一致，需 @TableField 显式指定，避免 MP 将全大写拆成 u_s_e_r_a_t_e 形式
 */
@Data
@TableName(value = "DGMOMPTMOMDGFGMPLMLJQD")
public class DgMomFgmPLMljqd {

    private static final long serialVersionUID = 1L;

    @TableField("DESIGNPRESSURE")
    private String DESIGNPRESSURE;

    @TableField("WORKPRESSURE")
    private String WORKPRESSURE;

    @TableField("WATERPRESSURE")
    private String WATERPRESSURE;

    @TableField("PROCESSPARTOID")
    private String PROCESSPARTOID;

    @TableField("ZJLXH")
    private Integer ZJLXH;

    @TableField("BJTH")
    private String BJTH;

    @TableField("MOMBY1")
    private String MOMBY1;

    @TableField("MOMBY10")
    private String MOMBY10;

    @TableField("MOMBY2")
    private String MOMBY2;

    @TableField("MOMBY3")
    private String MOMBY3;

    @TableField("MOMBY4")
    private String MOMBY4;

    @TableField("MOMBY5")
    private String MOMBY5;

    @TableField("MOMBY6")
    private String MOMBY6;

    @TableField("MOMBY7")
    private String MOMBY7;

    @TableField("MOMBY8")
    private String MOMBY8;

    @TableField("MOMBY9")
    private String MOMBY9;

    @TableField("MOMCREATEEDIT_CREATEDBY")
    private String MOMCREATEEDIT_CREATEDBY;

    @TableField("MOMCREATEEDIT_CREATEDON")
    private Date MOMCREATEEDIT_CREATEDON;

    @TableField("MOMCREATEEDIT_LASTCHANGEDBY")
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    @TableField("MOMCREATEEDIT_LASTCHANGEDON")
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    @TableField("MOMDATASTATE")
    private String MOMDATASTATE;

    @TableField("MOMLSABANDON")
    private String MOMLSABANDON;

    @TableField("SSBJBB")
    private String SSBJBB;

    @TableField("SSBJGUID")
    private String SSBJGUID;

    @TableField("WORKSHOPLD")
    private String WORKSHOPLD;

    @TableId("ID")
    private String ID;

    @TableField("BEPART")
    private String BEPART;

    @TableField("BJID")
    private String BJID;

    @TableField("BJVERSION")
    private String BJVERSION;

    @TableField("BOMEXPENDQUOTAONE")
    private String BOMEXPENDQUOTAONE;

    @TableField("BOMEXPENDQUOTATWO")
    private String BOMEXPENDQUOTATWO;

    @TableField("BOMPARTTYPE")
    private String BOMPARTTYPE;

    @TableField("CADCODE")
    private String CADCODE;

    @TableField("COLLECTWEIGHT")
    private String COLLECTWEIGHT;

    @TableField("DESIGNNUMBER")
    private String DESIGNNUMBER;

    @TableField("DESIGNREMARK")
    private String DESIGNREMARK;

    @TableField("DESIGNSIZE")
    private String DESIGNSIZE;

    @TableField("EXPENDQUOTAONE")
    private String EXPENDQUOTAONE;

    @TableField("EXPENDQUOTATWO")
    private String EXPENDQUOTATWO;

    @TableField("HOTDEAL")
    private String HOTDEAL;

    @TableField("IFVIRTUAL")
    private String IFVIRTUAL;

    @TableField("MATERIALREMARK")
    private String MATERIALREMARK;

    @TableField("MATERIELCODE")
    private String MATERIELCODE;

    @TableField("MATERIELMARK")
    private String MATERIELMARK;

    @TableField("MATERIELNAME")
    private String MATERIELNAME;

    @TableField("MATERIELSIZE")
    private String MATERIELSIZE;

    @TableField("MEASUREUNITONE")
    private String MEASUREUNITONE;

    @TableField("MEASUREUNITTWO")
    private String MEASUREUNITTWO;

    @TableField("NAME")
    private String NAME;

    @TableField("NUM")
    private String NUM;

    @TableField("OUTWORKSHOP")
    private String OUTWORKSHOP;

    @TableField("PARTCODE")
    private String PARTCODE;

    @TableField("PROCESSMARGIN")
    private String PROCESSMARGIN;

    @TableField("PROCESSNUMBER")
    private String PROCESSNUMBER;

    @TableField("PROCESSPARTDETAILOID")
    private String PROCESSPARTDETAILOID;

    @TableField("PROCESSREMARK")
    private String PROCESSREMARK;

    @TableField("PROCESSROUTE")
    private String PROCESSROUTE;

    @TableField("SOURCE")
    private String SOURCE;

    @TableField("TOTALWEIGHT")
    private String TOTALWEIGHT;

    @TableField("USEMATERIALDIAMETER")
    private String USEMATERIALDIAMETER;

    @TableField("USEMATERIALLENGTH")
    private String USEMATERIALLENGTH;

    @TableField("USEMATERIALMERGE")
    private String USEMATERIALMERGE;

    @TableField("USEMATERIALNUM")
    private String USEMATERIALNUM;

    @TableField("USEMATERIALSIZE")
    private String USEMATERIALSIZE;

    @TableField("USEMATERIALTHICKNESS")
    private String USEMATERIALTHICKNESS;

    @TableField("USEMATERIALWIDTH")
    private String USEMATERIALWIDTH;

    @TableField("USERATE")
    private String USERATE;

    @TableField(exist = false)
    private String VERSION;

    @TableField("VERSION")
    private Date LCVERSION;

    @TableField("WEIGHT")
    private String WEIGHT;

    @TableField(exist = false)
    private String WORKSHOP;

}
