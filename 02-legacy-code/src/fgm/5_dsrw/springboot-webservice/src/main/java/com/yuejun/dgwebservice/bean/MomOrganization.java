package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;

/**
 * 组织机构表
 */
@TableName(value = "MOM_ORGANIZATION")
public class MomOrganization extends BasePL {
    private static final long serialVersionUID = 1L;
    /**
     * 序号；
     */
    @TableField(value = "RN",exist = false)
    private Integer RN;

    /**
     * ID
     */
    private Integer ID;
    /**
     * 上级ID
     */
    private Integer FID;
    /**
     * (没用到的字段)
     */
    private String LB;
    /**
     * 机构简称
     */
    private String FQC;
    /**
     * 机构全称
     */
    private String FJC;
    /**
     * 拼音缩写
     */
    private String FPYSX;
    /**
     * 英文全称
     */
    private String FYWQC;
    /**
     * 英文简称
     */
    private String FYWJC;
    /**
     * 机构编码
     */
    private String FBM;
    /**
     * 序号
     */
    private Integer XH;
    /**
     * (没用到的字段)
     */
    private Integer BZID;
    /**
     * 负责人
     */
    private String FZR;
    /**
     * 所属公司
     */
    private String COMPID;
    /**
     * 所属工厂
     */
    private String FACTORY;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Integer getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
    }

    public Integer getFID() {
        return FID;
    }

    public void setFID(Integer FID) {
        this.FID = FID;
    }

    public String getLB() {
        return LB;
    }

    public void setLB(String LB) {
        this.LB = LB;
    }

    public String getFQC() {
        return FQC;
    }

    public void setFQC(String FQC) {
        this.FQC = FQC;
    }

    public String getFJC() {
        return FJC;
    }

    public void setFJC(String FJC) {
        this.FJC = FJC;
    }

    public String getFPYSX() {
        return FPYSX;
    }

    public void setFPYSX(String FPYSX) {
        this.FPYSX = FPYSX;
    }

    public String getFYWQC() {
        return FYWQC;
    }

    public void setFYWQC(String FYWQC) {
        this.FYWQC = FYWQC;
    }

    public String getFYWJC() {
        return FYWJC;
    }

    public void setFYWJC(String FYWJC) {
        this.FYWJC = FYWJC;
    }

    public String getFBM() {
        return FBM;
    }

    public void setFBM(String FBM) {
        this.FBM = FBM;
    }

    public Integer getXH() {
        return XH;
    }

    public void setXH(Integer XH) {
        this.XH = XH;
    }

    public Integer getBZID() {
        return BZID;
    }

    public void setBZID(Integer BZID) {
        this.BZID = BZID;
    }

    public String getFZR() {
        return FZR;
    }

    public void setFZR(String FZR) {
        this.FZR = FZR;
    }

    public String getCOMPID() {
        return COMPID;
    }

    public void setCOMPID(String COMPID) {
        this.COMPID = COMPID;
    }

    public String getFACTORY() {
        return FACTORY;
    }

    public void setFACTORY(String FACTORY) {
        this.FACTORY = FACTORY;
    }

    public Integer getRN() {
        return RN;
    }

    public void setRN(Integer RN) {
        this.RN = RN;
    }
}
