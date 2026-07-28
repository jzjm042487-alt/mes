package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.vo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity.Chamfer;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity.CuttingTaskDetail;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2023/9/7$
 * @see
 */

public class CuttingTaskVo {
    private String id;
    private String did;//备料计划id
    private String ilid;//派工单明细id
    private String lid;//派工单id
    private String fid;//切法id
    private String pid;//派工单id
    private String cid;//零件订单id
    private String bid;//报工单主表id
    private String rid;//零件订单分批id
    private String jobnumber;//工号
    private String partsdrawingnumbers;//部件图号
    private String componentdrawingnumber;//零件图号
    private String partsdrawingnumber;
    private String specifications;//规格材质
    private String layoutplandate;//计划时间
    private String momlength;//用料长度
    private BigDecimal momplannedquantitys;//总计划数量
    private BigDecimal momcompletedquantitys;//总完成数量
    private String status;
    private String momstatus;//状态
    private String applicationsnumber;//报工数量
    private String mominventory;//库存
    private String momleftchamfer;//左倒角
    private String momrightchamfer;//右倒角
    private String momchamferform;//倒角形式
    private String pipscreen;//管段筛选
    private List<CuttingTaskDetail> cuttingTaskDetails;
    private BigDecimal qty;
    private BigDecimal momplannedquantity;//计划数量
    private BigDecimal momcompletedquantity;//完成数量
    private List<Chamfer> chamfers;
    private String workerId;
    private String workername;
    private String lineId;

    public String getLineId() {
        return lineId;
    }

    public void setLineId(String lineId) {
        this.lineId = lineId;
    }

    public String getWorkername() {
        return workername;
    }

    public void setWorkername(String workername) {
        this.workername = workername;
    }

    public String getWorkerId() {
        return workerId;
    }

    public void setWorkerId(String workerId) {
        this.workerId = workerId;
    }

    public List<Chamfer> getChamfers() {
        return chamfers;
    }

    public void setChamfers(List<Chamfer> chamfers) {
        this.chamfers = chamfers;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BigDecimal getMomcompletedquantity() {
        return momcompletedquantity;
    }

    public void setMomcompletedquantity(BigDecimal momcompletedquantity) {
        this.momcompletedquantity = momcompletedquantity;
    }

    public BigDecimal getMomplannedquantity() {
        return momplannedquantity;
    }

    public void setMomplannedquantity(BigDecimal momplannedquantity) {
        this.momplannedquantity = momplannedquantity;
    }

    public String getBid() {
        return bid;
    }

    public void setBid(String bid) {
        this.bid = bid;
    }

    public String getRid() {
        return rid;
    }

    public void setRid(String rid) {
        this.rid = rid;
    }

    public String getComponentdrawingnumber() {
        return componentdrawingnumber;
    }

    public void setComponentdrawingnumber(String componentdrawingnumber) {
        this.componentdrawingnumber = componentdrawingnumber;
    }

    public String getPartsdrawingnumber() {
        return partsdrawingnumber;
    }

    public void setPartsdrawingnumber(String partsdrawingnumber) {
        this.partsdrawingnumber = partsdrawingnumber;
    }

    public BigDecimal getQty() {
        return qty;
    }

    public void setQty(BigDecimal qty) {
        this.qty = qty;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getIlid() {
        return ilid;
    }

    public void setIlid(String ilid) {
        this.ilid = ilid;
    }

    public String getDid() {
        return did;
    }

    public void setDid(String did) {
        this.did = did;
    }

    public String getLid() {
        return lid;
    }

    public void setLid(String lid) {
        this.lid = lid;
    }

    public String getFid() {
        return fid;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }



    public String getJobnumber() {
        return jobnumber;
    }

    public void setJobnumber(String jobnumber) {
        this.jobnumber = jobnumber;
    }

    public String getPartsdrawingnumbers() {
        return partsdrawingnumbers;
    }

    public void setPartsdrawingnumbers(String partsdrawingnumbers) {
        this.partsdrawingnumbers = partsdrawingnumbers;
    }

    public String getSpecifications() {
        return specifications;
    }

    public void setSpecifications(String specifications) {
        this.specifications = specifications;
    }

    public String getLayoutplandate() {
        return layoutplandate;
    }

    public void setLayoutplandate(String layoutplandate) {
        this.layoutplandate = layoutplandate;
    }

    public String getMomlength() {
        return momlength;
    }

    public void setMomlength(String momlength) {
        this.momlength = momlength;
    }

    public BigDecimal getMomplannedquantitys() {
        return momplannedquantitys;
    }

    public void setMomplannedquantitys(BigDecimal momplannedquantitys) {
        this.momplannedquantitys = momplannedquantitys;
    }

    public BigDecimal getMomcompletedquantitys() {
        return momcompletedquantitys;
    }

    public void setMomcompletedquantitys(BigDecimal momcompletedquantitys) {
        this.momcompletedquantitys = momcompletedquantitys;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMomstatus() {
        return momstatus;
    }

    public void setMomstatus(String momstatus) {
        this.momstatus = momstatus;
    }

    public String getApplicationsnumber() {
        return applicationsnumber;
    }

    public void setApplicationsnumber(String applicationsnumber) {
        this.applicationsnumber = applicationsnumber;
    }

    public String getMominventory() {
        return mominventory;
    }

    public void setMominventory(String mominventory) {
        this.mominventory = mominventory;
    }

    public String getMomleftchamfer() {
        return momleftchamfer;
    }

    public void setMomleftchamfer(String momleftchamfer) {
        this.momleftchamfer = momleftchamfer;
    }

    public String getMomrightchamfer() {
        return momrightchamfer;
    }

    public void setMomrightchamfer(String momrightchamfer) {
        this.momrightchamfer = momrightchamfer;
    }

    public String getMomchamferform() {
        return momchamferform;
    }

    public void setMomchamferform(String momchamferform) {
        this.momchamferform = momchamferform;
    }

    public String getPipscreen() {
        return pipscreen;
    }

    public void setPipscreen(String pipscreen) {
        this.pipscreen = pipscreen;
    }

    public List<CuttingTaskDetail> getCuttingTaskDetails() {
        return cuttingTaskDetails;
    }

    public void setCuttingTaskDetails(List<CuttingTaskDetail> cuttingTaskDetails) {
        this.cuttingTaskDetails = cuttingTaskDetails;
    }
}
