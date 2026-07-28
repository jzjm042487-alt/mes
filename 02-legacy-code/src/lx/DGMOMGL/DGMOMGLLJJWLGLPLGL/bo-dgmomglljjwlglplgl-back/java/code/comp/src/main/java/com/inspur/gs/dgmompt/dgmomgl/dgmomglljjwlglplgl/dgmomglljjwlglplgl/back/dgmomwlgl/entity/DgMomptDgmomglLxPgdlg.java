package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.util.Date;

/**
 * 派工单临改信息表
 */
public class DgMomptDgmomglLxPgdlg {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private String id;

    /**
     * 版本号
     */
    private Date version;

    /**
     * 派工单ID
     */
    private String dispatchingOrderId;

    /**
     * 工艺内容
     */
    private String processContent;

    /**
     * 母材焊接及焊材
     */
    private String momzcwjandhc;

    /**
     * 母材规格
     */
    private String momgz;

    /**
     * 母材规格厚度
     */
    private String momgzth;

    /**
     * 质检点类型
     */
    private String qcPointtype;

    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;

    /**
     * 创建人
     */
    private String momcreateedit_createdby;

    /**
     * 是否废弃
     */
    private String momlsAbandon;

    /**
     * 数据状态
     */
    private String momDatastate;
    /**
     * 创建时间
     */
    private String createdon;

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

    public String getDispatchingOrderId() {
        return dispatchingOrderId;
    }

    public void setDispatchingOrderId(String dispatchingOrderId) {
        this.dispatchingOrderId = dispatchingOrderId;
    }

    public String getProcessContent() {
        return processContent;
    }

    public void setProcessContent(String processContent) {
        this.processContent = processContent;
    }

    public String getMomzcwjandhc() {
        return momzcwjandhc;
    }

    public void setMomzcwjandhc(String momzcwjandhc) {
        this.momzcwjandhc = momzcwjandhc;
    }

    public String getMomgz() {
        return momgz;
    }

    public void setMomgz(String momgz) {
        this.momgz = momgz;
    }

    public String getMomgzth() {
        return momgzth;
    }

    public void setMomgzth(String momgzth) {
        this.momgzth = momgzth;
    }

    public String getQcPointtype() {
        return qcPointtype;
    }

    public void setQcPointtype(String qcPointtype) {
        this.qcPointtype = qcPointtype;
    }

    public Date getMomcreateedit_createdon() {
        return momcreateedit_createdon;
    }

    public void setMomcreateedit_createdon(Date momcreateedit_createdon) {
        this.momcreateedit_createdon = momcreateedit_createdon;
    }

    public String getMomcreateedit_createdby() {
        return momcreateedit_createdby;
    }

    public void setMomcreateedit_createdby(String momcreateedit_createdby) {
        this.momcreateedit_createdby = momcreateedit_createdby;
    }

    public String getMomlsAbandon() {
        return momlsAbandon;
    }

    public void setMomlsAbandon(String momlsAbandon) {
        this.momlsAbandon = momlsAbandon;
    }

    public String getMomDatastate() {
        return momDatastate;
    }

    public void setMomDatastate(String momDatastate) {
        this.momDatastate = momDatastate;
    }

    public String getCreatedon() {
        return createdon;
    }

    public void setCreatedon(String createdon) {
        this.createdon = createdon;
    }
}
