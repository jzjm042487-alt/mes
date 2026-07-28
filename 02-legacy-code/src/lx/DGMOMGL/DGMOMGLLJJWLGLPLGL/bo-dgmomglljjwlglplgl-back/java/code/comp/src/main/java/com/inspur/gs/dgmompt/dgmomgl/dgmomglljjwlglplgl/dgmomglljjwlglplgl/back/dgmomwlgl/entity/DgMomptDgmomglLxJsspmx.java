package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 结算审批明细表
 */
public class DgMomptDgmomglLxJsspmx {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private String ID;

    /**
     * 父表ID
     */
    private String ParentID;

    /**
     * 结算明细ID
     */
    private String SettlementDetailId;

    /**
     * 工厂ID
     */
    private String FactoryId;

    /**
     * 工厂名称
     */
    private String FactoryName;

    /**
     * 结算单号
     */
    private String BalanceOrderNO;

    /**
     * 工作号
     */
    private String JobNumber;

    /**
     * 零件图号
     */
    private String PartsDrawingNumber;

    /**
     * 零件名称
     */
    private String PartName;

    /**
     * 组件图纸
     */
    private String ComponentDrawing;

    /**
     * 组件名称
     */
    private String ComponentName;

    /**
     * 工艺内容
     */
    private String ProcessContext;

    /**
     * 单位
     */
    private String Unit;

    /**
     * 单价
     */
    private BigDecimal MomUnitPrice;

    /**
     * 发起结算数量
     */
    private BigDecimal InitiatedSettlementNumber;

    /**
     * 剩余扣减
     */
    private BigDecimal MomRemainingDeduction;

    /**
     * 结算金额
     */
    private BigDecimal MomSettlementAmount;

    /**
     * 备注
     */
    private String Momremark;

    /**
     * 标书编号
     */
    private String BidNumber;

    /**
     * 创建人
     */
    private String momcreateedit_createdby;

    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;

    /**
     * 是否废弃
     */
    private String MomlsAbandon;

    /**
     * 数据状态
     */
    private String MomDataState;

    /**
     * 接收人名称
     */
    private String RecipientNames;
    /**
     * 税率
     */
    private BigDecimal taxRate;


    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getParentID() {
        return ParentID;
    }

    public void setParentID(String ParentID) {
        this.ParentID = ParentID;
    }

    public String getSettlementDetailId() {
        return SettlementDetailId;
    }

    public void setSettlementDetailId(String SettlementDetailId) {
        this.SettlementDetailId = SettlementDetailId;
    }

    public String getFactoryId() {
        return FactoryId;
    }

    public void setFactoryId(String FactoryId) {
        this.FactoryId = FactoryId;
    }

    public String getFactoryName() {
        return FactoryName;
    }

    public void setFactoryName(String FactoryName) {
        this.FactoryName = FactoryName;
    }

    public String getBalanceOrderNO() {
        return BalanceOrderNO;
    }

    public void setBalanceOrderNO(String BalanceOrderNO) {
        this.BalanceOrderNO = BalanceOrderNO;
    }

    public String getJobNumber() {
        return JobNumber;
    }

    public void setJobNumber(String JobNumber) {
        this.JobNumber = JobNumber;
    }

    public String getPartsDrawingNumber() {
        return PartsDrawingNumber;
    }

    public void setPartsDrawingNumber(String PartsDrawingNumber) {
        this.PartsDrawingNumber = PartsDrawingNumber;
    }

    public String getPartName() {
        return PartName;
    }

    public void setPartName(String PartName) {
        this.PartName = PartName;
    }

    public String getComponentDrawing() {
        return ComponentDrawing;
    }

    public void setComponentDrawing(String ComponentDrawing) {
        this.ComponentDrawing = ComponentDrawing;
    }

    public String getComponentName() {
        return ComponentName;
    }

    public void setComponentName(String ComponentName) {
        this.ComponentName = ComponentName;
    }

    public String getProcessContext() {
        return ProcessContext;
    }

    public void setProcessContext(String ProcessContext) {
        this.ProcessContext = ProcessContext;
    }

    public String getUnit() {
        return Unit;
    }

    public void setUnit(String Unit) {
        this.Unit = Unit;
    }

    public BigDecimal getMomUnitPrice() {
        return MomUnitPrice;
    }

    public void setMomUnitPrice(BigDecimal MomUnitPrice) {
        this.MomUnitPrice = MomUnitPrice;
    }

    public BigDecimal getInitiatedSettlementNumber() {
        return InitiatedSettlementNumber;
    }

    public void setInitiatedSettlementNumber(BigDecimal InitiatedSettlementNumber) {
        this.InitiatedSettlementNumber = InitiatedSettlementNumber;
    }

    public BigDecimal getMomRemainingDeduction() {
        return MomRemainingDeduction;
    }

    public void setMomRemainingDeduction(BigDecimal MomRemainingDeduction) {
        this.MomRemainingDeduction = MomRemainingDeduction;
    }

    public BigDecimal getMomSettlementAmount() {
        return MomSettlementAmount;
    }

    public void setMomSettlementAmount(BigDecimal MomSettlementAmount) {
        this.MomSettlementAmount = MomSettlementAmount;
    }

    public String getMomremark() {
        return Momremark;
    }

    public void setMomremark(String Momremark) {
        this.Momremark = Momremark;
    }

    public String getBidNumber() {
        return BidNumber;
    }

    public void setBidNumber(String BidNumber) {
        this.BidNumber = BidNumber;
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

    public String getMomlsAbandon() {
        return MomlsAbandon;
    }

    public void setMomlsAbandon(String MomlsAbandon) {
        this.MomlsAbandon = MomlsAbandon;
    }

    public String getMomDataState() {
        return MomDataState;
    }

    public void setMomDataState(String MomDataState) {
        this.MomDataState = MomDataState;
    }

    public String getRecipientNames() {
        return RecipientNames;
    }

    public void setRecipientNames(String RecipientNames) {
        this.RecipientNames = RecipientNames;
    }

    public BigDecimal getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = taxRate;
    }
}
