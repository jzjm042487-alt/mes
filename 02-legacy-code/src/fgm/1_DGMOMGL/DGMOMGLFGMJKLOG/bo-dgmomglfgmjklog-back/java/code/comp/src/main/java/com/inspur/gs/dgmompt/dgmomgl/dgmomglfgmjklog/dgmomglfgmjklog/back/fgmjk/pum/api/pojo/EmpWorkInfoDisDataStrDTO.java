package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @program: jtgk-dfdq-pum
 * @description: EmpWorkInfoDisDataStrDTO
 * @author: LiuXu
 * @create: 2022-04-06 16:43
 **/
public class EmpWorkInfoDisDataStrDTO {

    /**
     *  状态
     *  1-标识活动 0-标识冻结
     */
    @JsonProperty(value = "_STATUS")
    String STATUS;
    /**
     * 人员代码
     */
    @JsonProperty(value = "EMP_ID")
    String EMP_ID;
    /**
     * 人员名称
     */
    @JsonProperty(value = "EMP_NAME")
    String EMP_NAME;

    /**
     * 所属组织
     */
    @JsonProperty(value = "ORG_ID")
    String ORG_ID;

    /**
     * 兼岗部门
     */
    @JsonProperty(value = "JG_ORG")
    String JG_ORG;
    /**
     * 兼岗位
     */
    @JsonProperty(value = "P_POST")
    String P_POST;

    /**
     *类型
     */
    @JsonProperty(value = "TYPE")
    String TYPE;

    /**
     *实际变动日期
     */
    @JsonProperty(value = "AC_DATE")
    String AC_DATE;

    /**
     *变动结束日期
     */
    @JsonProperty(value = "F_DATE")
    String F_DATE;



    public String getEMP_ID() {
        return EMP_ID;
    }

    public void setEMP_ID(String EMP_ID) {
        this.EMP_ID = EMP_ID;
    }

    public String getEMP_NAME() {
        return EMP_NAME;
    }

    public void setEMP_NAME(String EMP_NAME) {
        this.EMP_NAME = EMP_NAME;
    }

    public String getORG_ID() {
        return ORG_ID;
    }

    public void setORG_ID(String ORG_ID) {
        this.ORG_ID = ORG_ID;
    }

    public String getJG_ORG() {
        return JG_ORG;
    }

    public void setJG_ORG(String JG_ORG) {
        this.JG_ORG = JG_ORG;
    }

    public String getP_POST() {
        return P_POST;
    }

    public void setP_POST(String p_POST) {
        P_POST = p_POST;
    }

    public String getTYPE() {
        return TYPE;
    }

    public void setTYPE(String TYPE) {
        this.TYPE = TYPE;
    }

    public String getAC_DATE() {
        return AC_DATE;
    }

    public void setAC_DATE(String AC_DATE) {
        this.AC_DATE = AC_DATE;
    }

    public String getF_DATE() {
        return F_DATE;
    }

    public void setF_DATE(String f_DATE) {
        F_DATE = f_DATE;
    }

    public String getSTATUS() {
        return STATUS;
    }

    public void setSTATUS(String STATUS) {
        this.STATUS = STATUS;
    }

    @Override
    public String toString() {
        return "EmpWorkInfoDisDataStrDTO{" +
                "EMP_ID='" + EMP_ID + '\'' +
                ", EMP_NAME='" + EMP_NAME + '\'' +
                ", ORG_ID='" + ORG_ID + '\'' +
                ", JG_ORG=" + JG_ORG +
                ", P_POST='" + P_POST + '\'' +
                ", TYPE='" + TYPE + '\'' +
                ", AC_DATE='" + AC_DATE + '\'' +
                ", F_DATE='" + F_DATE + '\'' +
                ", STATUS='" + STATUS + '\'' +
                '}';
    }
}
