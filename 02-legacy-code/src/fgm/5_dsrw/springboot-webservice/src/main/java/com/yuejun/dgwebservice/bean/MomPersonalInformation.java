package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
/**
 * MIS人员信息
 */
@TableName(value = "MOM_PERSONAL_INFORMATION")
public class MomPersonalInformation extends BasePL {


    private static final long serialVersionUID = 1L;


    /**
     * 序号；
     */
    @TableField(value = "RN",exist = false)
    private Integer RN;

    @TableField(value = "BIRTHDAY",exist = false)
    private Object BIRTHDAY;

    /**
     * 人员信息ID
     */
    private String ID;

    /**
     * 姓名
     */
    private String NAME;

    /**
     * 性别
     */
    private String SEX;


    /**
     * 员工号
     */
    private String MISID;

    /**
     * 民族
     */
    private String MZ;

    /**
     * 姓全称
     */
    private String XQP;

    /**
     * 名全称1
     */
    private String MQP1;

    /**
     * 名全称2
     */
    private String MQP2;

    /**
     * 名全称3
     */
    private String MQP3;

    /**
     * 照片
     */
    private String ZP;

    /**
     * 政治面貌ID
     */
    private String ZZMMID;

    /**
     * 工作地点ID
     */
    private String GZDDID;

    /**
     * 职务基础ID
     */
    private String ZCID;

    /**
     * 职级ID
     */
    private String ZJID;

    /**
     * 办公室房间号
     */
    private String BGSFJH;

    /**
     * 备注
     */
    private String BZ;

    /**
     * 员工状态（在岗、不在岗）
     */
    private String YGZT;

    /**
     * 内部邮箱
     */
    private String NBYX;

    /**
     * 外部邮箱
     */
    private String WBYX;

    /**
     * 计算机编号
     */
    private String JSJBM;

    /**
     * 员工卡号
     */
    private String YGKH;

    /**
     * ip电话
     */
    private String IPDH;

    /**
     * 手机
     */
    private String SJ;

    /**
     * 住宅电话
     */
    private String ZZDH;

    /**
     * 办公电话1
     */
    private String BGDH;

    /**
     * 办公电话2
     */
    private String BGDH2;

    /**
     * 办公电话3
     */
    private String BGDH3;

    /**
     * 其他邮箱
     */
    private String QTYX;

    /**
     * 没用到的字段
     */
    private String BZID;

    /**
     * 政治面貌代码(弃用)
     */
    private String ZZMMCODE;

    /**
     * 姓名全拼
     */
    private String PYQC;

    /**
     * 姓名简拼
     */
    private String PYJC;

    /**
     * 对应SAP中的员工号
     */
    private String SAPUSERID;

    /**
     * 所属公司
     */
    private String COMPID;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Integer getRN() {
        return RN;
    }

    public void setRN(Integer RN) {
        this.RN = RN;
    }

    public Object getBIRTHDAY() {
        return BIRTHDAY;
    }

    public void setBIRTHDAY(Object BIRTHDAY) {
        this.BIRTHDAY = BIRTHDAY;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getNAME() {
        return NAME;
    }

    public void setNAME(String NAME) {
        this.NAME = NAME;
    }

    public String getSEX() {
        return SEX;
    }

    public void setSEX(String SEX) {
        this.SEX = SEX;
    }

    public String getMISID() {
        return MISID;
    }

    public void setMISID(String MISID) {
        this.MISID = MISID;
    }

    public String getMZ() {
        return MZ;
    }

    public void setMZ(String MZ) {
        this.MZ = MZ;
    }

    public String getXQP() {
        return XQP;
    }

    public void setXQP(String XQP) {
        this.XQP = XQP;
    }

    public String getMQP1() {
        return MQP1;
    }

    public void setMQP1(String MQP1) {
        this.MQP1 = MQP1;
    }

    public String getMQP2() {
        return MQP2;
    }

    public void setMQP2(String MQP2) {
        this.MQP2 = MQP2;
    }

    public String getMQP3() {
        return MQP3;
    }

    public void setMQP3(String MQP3) {
        this.MQP3 = MQP3;
    }

    public String getZP() {
        return ZP;
    }

    public void setZP(String ZP) {
        this.ZP = ZP;
    }

    public String getZZMMID() {
        return ZZMMID;
    }

    public void setZZMMID(String ZZMMID) {
        this.ZZMMID = ZZMMID;
    }

    public String getGZDDID() {
        return GZDDID;
    }

    public void setGZDDID(String GZDDID) {
        this.GZDDID = GZDDID;
    }

    public String getZCID() {
        return ZCID;
    }

    public void setZCID(String ZCID) {
        this.ZCID = ZCID;
    }

    public String getZJID() {
        return ZJID;
    }

    public void setZJID(String ZJID) {
        this.ZJID = ZJID;
    }

    public String getBGSFJH() {
        return BGSFJH;
    }

    public void setBGSFJH(String BGSFJH) {
        this.BGSFJH = BGSFJH;
    }

    public String getBZ() {
        return BZ;
    }

    public void setBZ(String BZ) {
        this.BZ = BZ;
    }

    public String getYGZT() {
        return YGZT;
    }

    public void setYGZT(String YGZT) {
        this.YGZT = YGZT;
    }

    public String getNBYX() {
        return NBYX;
    }

    public void setNBYX(String NBYX) {
        this.NBYX = NBYX;
    }

    public String getWBYX() {
        return WBYX;
    }

    public void setWBYX(String WBYX) {
        this.WBYX = WBYX;
    }

    public String getJSJBM() {
        return JSJBM;
    }

    public void setJSJBM(String JSJBM) {
        this.JSJBM = JSJBM;
    }

    public String getYGKH() {
        return YGKH;
    }

    public void setYGKH(String YGKH) {
        this.YGKH = YGKH;
    }

    public String getIPDH() {
        return IPDH;
    }

    public void setIPDH(String IPDH) {
        this.IPDH = IPDH;
    }

    public String getSJ() {
        return SJ;
    }

    public void setSJ(String SJ) {
        this.SJ = SJ;
    }

    public String getZZDH() {
        return ZZDH;
    }

    public void setZZDH(String ZZDH) {
        this.ZZDH = ZZDH;
    }

    public String getBGDH() {
        return BGDH;
    }

    public void setBGDH(String BGDH) {
        this.BGDH = BGDH;
    }

    public String getBGDH2() {
        return BGDH2;
    }

    public void setBGDH2(String BGDH2) {
        this.BGDH2 = BGDH2;
    }

    public String getBGDH3() {
        return BGDH3;
    }

    public void setBGDH3(String BGDH3) {
        this.BGDH3 = BGDH3;
    }

    public String getQTYX() {
        return QTYX;
    }

    public void setQTYX(String QTYX) {
        this.QTYX = QTYX;
    }

    public String getBZID() {
        return BZID;
    }

    public void setBZID(String BZID) {
        this.BZID = BZID;
    }

    public String getZZMMCODE() {
        return ZZMMCODE;
    }

    public void setZZMMCODE(String ZZMMCODE) {
        this.ZZMMCODE = ZZMMCODE;
    }

    public String getPYQC() {
        return PYQC;
    }

    public void setPYQC(String PYQC) {
        this.PYQC = PYQC;
    }

    public String getPYJC() {
        return PYJC;
    }

    public void setPYJC(String PYJC) {
        this.PYJC = PYJC;
    }

    public String getSAPUSERID() {
        return SAPUSERID;
    }

    public void setSAPUSERID(String SAPUSERID) {
        this.SAPUSERID = SAPUSERID;
    }

    public String getCOMPID() {
        return COMPID;
    }

    public void setCOMPID(String COMPID) {
        this.COMPID = COMPID;
    }
}
