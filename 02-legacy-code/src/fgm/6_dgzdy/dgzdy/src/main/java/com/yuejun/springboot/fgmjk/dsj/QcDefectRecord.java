package com.yuejun.springboot.fgmjk.dsj;

import lombok.Data;

import java.util.Date;

/**
 * 质检缺陷记录
 */
@Data
public class QcDefectRecord {

    private String momworkcentername;


    private String momby1;

    private String momby2;

    private String momby3;

    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 缺陷描述
     */
    private String defectDesc;
    /**
     * 备注
     */
    private String remark;
    /**
     * 探伤质检任务id
     */
    private String weldQcTaskId;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;
    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    private String momWorkshopId;

    public String getMomworkcentername() {
        return momworkcentername;
    }

    public void setMomworkcentername(String momworkcentername) {
        this.momworkcentername = momworkcentername;
    }

    public String getMomby1() {
        return momby1;
    }

    public void setMomby1(String momby1) {
        this.momby1 = momby1;
    }

    public String getMomby2() {
        return momby2;
    }

    public void setMomby2(String momby2) {
        this.momby2 = momby2;
    }

    public String getMomby3() {
        return momby3;
    }

    public void setMomby3(String momby3) {
        this.momby3 = momby3;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getVersion() {
        return version;
    }

    public void setVersion(Date version) {
        this.version = version;
    }

    public String getDefectDesc() {
        return defectDesc;
    }

    public void setDefectDesc(String defectDesc) {
        this.defectDesc = defectDesc;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getWeldQcTaskId() {
        return weldQcTaskId;
    }

    public void setWeldQcTaskId(String weldQcTaskId) {
        this.weldQcTaskId = weldQcTaskId;
    }

    public String getMomcreateedit_createdby() {
        return momcreateedit_createdby;
    }

    public void setMomcreateedit_createdby(String momcreateedit_createdby) {
        this.momcreateedit_createdby = momcreateedit_createdby;
    }

    public Date getMomcreateedit_createdon() {
        return momcreateedit_createdon;
    }

    public void setMomcreateedit_createdon(Date momcreateedit_createdon) {
        this.momcreateedit_createdon = momcreateedit_createdon;
    }

    public String getMomWorkshopId() {
        return momWorkshopId;
    }

    public void setMomWorkshopId(String momWorkshopId) {
        this.momWorkshopId = momWorkshopId;
    }
}
