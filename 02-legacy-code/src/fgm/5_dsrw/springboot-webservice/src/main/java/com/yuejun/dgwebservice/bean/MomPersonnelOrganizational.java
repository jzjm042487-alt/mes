package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 人员组织关系表
 */
@TableName(value = "MOM_PERSONNEL_ORGANIZATIONAL")
public class MomPersonnelOrganizational extends BasePL {

    private static final long serialVersionUID = 1L;


    /**
     * 序号；
     */
    @TableField(value = "RN",exist = false)
    private Integer RN;

    /**
     * 序列号
     */
    private String ID;
    /**
     * 人员ID
     */
    private String RYID;
    /**
     * 部门ID(可能多个,逗号分隔)
     */
    private String BMID;
    /**
     * 子部门ID(可能多个,逗号分隔)
     */
    private String GDID;
    /**
     * 班组ID(可能多个,逗号分隔)
     */
    private String BZID;
    /**
     * 所属公司
     */
    private String COMPID;


    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getRYID() {
        return RYID;
    }

    public void setRYID(String RYID) {
        this.RYID = RYID;
    }

    public String getBMID() {
        return BMID;
    }

    public void setBMID(String BMID) {
        this.BMID = BMID;
    }

    public String getGDID() {
        return GDID;
    }

    public void setGDID(String GDID) {
        this.GDID = GDID;
    }

    public String getBZID() {
        return BZID;
    }

    public void setBZID(String BZID) {
        this.BZID = BZID;
    }

    public String getCOMPID() {
        return COMPID;
    }

    public void setCOMPID(String COMPID) {
        this.COMPID = COMPID;
    }

    public Integer getRN() {
        return RN;
    }

    public void setRN(Integer RN) {
        this.RN = RN;
    }
}
