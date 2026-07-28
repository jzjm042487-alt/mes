package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity;


import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2023/9/7$
 * @see
 */

public class CuttingTask {
    private String id;
    private String did;//备料计划id
    private String ilid;//派工单明细id
    private String lid;//派工单id
    private String fid;//切法id
    private String pid;//派工单id
    private String cid;//零件订单id
    private String bid;//报工单主表id
    private String rid;//零件订单分批id
    private String mid;
    private String jobnumber;//工号
    private String partsdrawingnumber;//部件图号
    private String componentdrawingnumber;//零件图号
    private String specifications;//规格材质
    private String layoutplandate;//计划时间
    private String momlength;//用料长度
    private BigDecimal momplannedquantity;//计划数量
    private BigDecimal momcompletedquantity;//完成数量
    private String  mompipesection;//段数
    private String momstatus;//状态
    private String mominventory;//库存
    private String momleftchamfer;//左倒角
    private String momrightchamfer;//右倒角
    private String momchamferform;//倒角形式
    private String pipscreen;//管段筛选
    private BigDecimal momnumber;
    private BigDecimal momplannedquantitys;//总计划数量
    private BigDecimal momcompletedquantitys;//总完成数量
    private BigDecimal totallength;//总长度
    private String processname;
    private List<Chamfer> chamfers;
    private BigDecimal qty;
    private BigDecimal leftqty;
    private BigDecimal rightqty;
    private String momby2;
    private String momworkshopld;

    public String getMomworkshopld() {
        return momworkshopld;
    }

    public void setMomworkshopld(String momworkshopld) {
        this.momworkshopld = momworkshopld;
    }

    public String getMomby2() {
        return momby2;
    }

    public void setMomby2(String momby2) {
        this.momby2 = momby2;
    }

    public BigDecimal getLeftqty() {
        return leftqty;
    }

    public void setLeftqty(BigDecimal leftqty) {
        this.leftqty = leftqty;
    }

    public BigDecimal getRightqty() {
        return rightqty;
    }

    public void setRightqty(BigDecimal rightqty) {
        this.rightqty = rightqty;
    }

    public String getMid() {
        return mid;
    }

    public void setMid(String mid) {
        this.mid = mid;
    }

    public List<Chamfer> getChamfers() {
        return chamfers;
    }

    public void setChamfers(List<Chamfer> chamfers) {
        this.chamfers = chamfers;
    }

    public String getProcessname() {
        return processname;
    }

    public void setProcessname(String processname) {
        this.processname = processname;
    }

    public BigDecimal getTotallength() {
        return totallength;
    }

    public void setTotallength(BigDecimal totallength) {
        this.totallength = totallength;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BigDecimal getMomnumber() {
        return momnumber;
    }

    public void setMomnumber(BigDecimal momnumber) {
        this.momnumber = momnumber;
    }

    private List<CuttingTaskDetail> cuttingTaskDetails;

    private BigDecimal finishqty;

    public String getComponentdrawingnumber() {
        return componentdrawingnumber;
    }

    public void setComponentdrawingnumber(String componentdrawingnumber) {
        this.componentdrawingnumber = componentdrawingnumber;
    }

    public BigDecimal getFinishqty() {
        return finishqty;
    }

    public void setFinishqty(BigDecimal finishqty) {
        this.finishqty = finishqty;
    }

    public String getRid() {
        return rid;
    }

    public void setRid(String rid) {
        this.rid = rid;
    }

    public String getBid() {
        return bid;
    }

    public void setBid(String bid) {
        this.bid = bid;
    }

    public BigDecimal getQty() {
        return qty;
    }

    public void setQty(BigDecimal qty) {
        this.qty = qty;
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

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getJobnumber() {
        return jobnumber;
    }

    public void setJobnumber(String jobnumber) {
        this.jobnumber = jobnumber;
    }

    public String getPartsdrawingnumber() {
        return partsdrawingnumber;
    }

    public void setPartsdrawingnumber(String partsdrawingnumber) {
        this.partsdrawingnumber = partsdrawingnumber;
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

    public BigDecimal getMomplannedquantity() {
        return momplannedquantity;
    }

    public void setMomplannedquantity(BigDecimal momplannedquantity) {
        this.momplannedquantity = momplannedquantity;
    }

    public BigDecimal getMomcompletedquantity() {
        return momcompletedquantity;
    }

    public void setMomcompletedquantity(BigDecimal momcompletedquantity) {
        this.momcompletedquantity = momcompletedquantity;
    }

    public String getMompipesection() {
        return mompipesection;
    }

    public void setMompipesection(String mompipesection) {
        this.mompipesection = mompipesection;
    }

    public String getMomstatus() {
        return momstatus;
    }

    public void setMomstatus(String momstatus) {
        this.momstatus = momstatus;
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
