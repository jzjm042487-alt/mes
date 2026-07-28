package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import com.alibaba.fastjson.annotation.JSONField;

import java.sql.Timestamp;

/**
 * @program: jtgk-dfdq-pum
 * @description: 跨组织报账-设置到人
 * @author: LiuXu
 * @create: 2022-04-25 10:43
 **/
public class ReimburseDTO {

    /**
     * 报账组织内码
     */
    @JSONField(name = "MASTERORGANIZATIONID")
    private String masterorganizationid ;

    /**
     * 行政单位内码
     */
    @JSONField(name = "ADMINORGANIZATIONID")
    private String adminorganizationid;

    /**
     * 行政部门内码
     * 人员直接在单位下部门可以为空
     */
    @JSONField(name = "DEPARTMENTID")
    private String departmentid;

    /**
     * 行政人员内码
     */
    @JSONField(name = "EMPLOYEEID")
    private String employeeid;

    /**
     * 报账单位允许所有人报账
     * 必传 0
     */
    @JSONField(name = "IFALLONMASTERORGANIZATION")
    private int ifallonmasterorganization;

    /**
     * 单位允许所有人报账
     * 必传 0
     */
    @JSONField(name = "IFALLONORGANIZATION")
    private int ifallonorganization;

    /**
     * 部门允许所有人报账
     * 必传 0
     */
    @JSONField(name = "IFALLONDEPARTMENT")
    private int ifallondepartment;

    /**
     * 该单位可报账到下级所有部门
     * 1 或 0
     * 只有报账组织为单位时才可设置为 1
     */
    @JSONField(name = "ORGSETAPPLYTOALL")
    private int orgsetapplytoall;

    /**
     * 生效日期
     */
    @JSONField(name = "EFFECTIVEDATE")
    private Timestamp effectivedate;

    /**
     * 失效日期
     */
    @JSONField(name = "EXPIRATIONDATE")
    private Timestamp expirationdate;

    @Override
    public String toString() {
        return "ReimburseDTO{" +
                "masterorganizationid='" + masterorganizationid + '\'' +
                ", adminorganizationid='" + adminorganizationid + '\'' +
                ", departmentid='" + departmentid + '\'' +
                ", employeeid='" + employeeid + '\'' +
                ", ifallonmasterorganization=" + ifallonmasterorganization +
                ", ifallonorganization=" + ifallonorganization +
                ", ifallondepartment=" + ifallondepartment +
                ", orgsetapplytoall=" + orgsetapplytoall +
                ", effectivedate=" + effectivedate +
                ", expirationdate=" + expirationdate +
                '}';
    }

    public String getMasterorganizationid() {
        return masterorganizationid;
    }

    public void setMasterorganizationid(String masterorganizationid) {
        this.masterorganizationid = masterorganizationid;
    }

    public String getAdminorganizationid() {
        return adminorganizationid;
    }

    public void setAdminorganizationid(String adminorganizationid) {
        this.adminorganizationid = adminorganizationid;
    }

    public String getDepartmentid() {
        return departmentid;
    }

    public void setDepartmentid(String departmentid) {
        this.departmentid = departmentid;
    }

    public String getEmployeeid() {
        return employeeid;
    }

    public void setEmployeeid(String employeeid) {
        this.employeeid = employeeid;
    }

    public int getIfallonmasterorganization() {
        return ifallonmasterorganization;
    }

    public void setIfallonmasterorganization(int ifallonmasterorganization) {
        this.ifallonmasterorganization = ifallonmasterorganization;
    }

    public int getIfallonorganization() {
        return ifallonorganization;
    }

    public void setIfallonorganization(int ifallonorganization) {
        this.ifallonorganization = ifallonorganization;
    }

    public int getIfallondepartment() {
        return ifallondepartment;
    }

    public void setIfallondepartment(int ifallondepartment) {
        this.ifallondepartment = ifallondepartment;
    }

    public int getOrgsetapplytoall() {
        return orgsetapplytoall;
    }

    public void setOrgsetapplytoall(int orgsetapplytoall) {
        this.orgsetapplytoall = orgsetapplytoall;
    }

    public Timestamp getEffectivedate() {
        return effectivedate;
    }

    public void setEffectivedate(Timestamp effectivedate) {
        this.effectivedate = effectivedate;
    }

    public Timestamp getExpirationdate() {
        return expirationdate;
    }

    public void setExpirationdate(Timestamp expirationdate) {
        this.expirationdate = expirationdate;
    }
}
