package com.yuejun.springboot.lj.manualElbow.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/3/12$
 * @see
 */
public class ManualElbowSpelling {
    /**
     * ID
     */
    private String ID;
    /**
     * 库存数量
     */
    private BigDecimal INVENTORYQTY;//库存数量
    /**
     * 设计数量
     */
    private BigDecimal PLANQTY;//设计数量
    /**
     * 剩余可派工数量
     */
    private BigDecimal UNHASDISPATCHEDQTY;//剩余可派工数量
    /**
     * 已派工数量
     */
    private BigDecimal HASDISPATCHEDQTY;//已派工数量
    /**
     * 长度
     */
    private String LENGTH;//长度
    /**
     * 段号
     */
    private String NO;//段号
    /**
     * 连续管段
     */
    private String NOS;//连续管段
    /**
     * 材质
     */
    private String MATERIAL;//材质
    /**
     * 规格
     */
    private String SPECIFICATIONS;//规格
    /**
     * 左焊口
     */
    private String MOMLEFTWELD;//左焊口
    /**
     * 左倒角
     */
    private String MOMLEFTCHAMFER;//左倒角
    /**
     * 右倒角
     */
    private String MOMRIGHTCHAMFER;//右倒角
    /**
     * 右焊口
     */
    private String MOMRIGHTWELD;//右焊口
    /**
     * 代用情况
     */
    private String SUBSTITUTE;//代用情况
    /**
     * 弯头数量
     */
    private BigDecimal MOMBENDNUMBER;//弯头数量
    /**
     * 备注
     */
    private String NOTES;//备注
    /**
     * 是否共用料
     */
    private String ISSHARE;//是否共用料
    /**
     * 是否弯管
     */
    private String ISELBOW;//是否弯管
    /**
     * 落料单号
     */
    private String BLANKNO;//落料单号
    /**
     * 工号
     */
    private String JOBNUMBER;//工号
    /**
     * 部件图号
     */
    private String PARTDRAWINGNO;//部件图号
    /**
     * 零件图号
     */
    private String COMPDRAWINGNO;//零件图号
    /**
     * 拼法形式
     */
    private String SPELLINGFORM;//拼法形式
    /**
     * 备用10
     */
    private String MOMBY10;
    /**
     * 拼法明细
     */
    private String SPELLINGDETAIL;//拼法明细
    /**
     * 拼法明细(反）
     */
    private String SPELLINGFORMR;//拼法明细(反）
    /**
     * 是否手弯
     */
    private String MOMISHANDBEND;

    public String getMOMISHANDBEND() {
        return MOMISHANDBEND;
    }

    public void setMOMISHANDBEND(String MOMISHANDBEND) {
        this.MOMISHANDBEND = MOMISHANDBEND;
    }

    public String getSPELLINGFORMR() {
        return SPELLINGFORMR;
    }

    public void setSPELLINGFORMR(String SPELLINGFORMR) {
        this.SPELLINGFORMR = SPELLINGFORMR;
    }

    // )
    public String getSPELLINGDETAIL() {
        return SPELLINGDETAIL;
    }

    public void setSPELLINGDETAIL(String SPELLINGDETAIL) {
        this.SPELLINGDETAIL = SPELLINGDETAIL;
    }

    public String getMOMLEFTCHAMFER() {
        return MOMLEFTCHAMFER;
    }

    public void setMOMLEFTCHAMFER(String MOMLEFTCHAMFER) {
        this.MOMLEFTCHAMFER = MOMLEFTCHAMFER;
    }

    public String getMOMRIGHTCHAMFER() {
        return MOMRIGHTCHAMFER;
    }

    public void setMOMRIGHTCHAMFER(String MOMRIGHTCHAMFER) {
        this.MOMRIGHTCHAMFER = MOMRIGHTCHAMFER;
    }

    public String getMOMBY10() {
        return MOMBY10;
    }

    public void setMOMBY10(String MOMBY10) {
        this.MOMBY10 = MOMBY10;
    }

    public String getSPELLINGFORM() {
        return SPELLINGFORM;
    }

    public void setSPELLINGFORM(String SPELLINGFORM) {
        this.SPELLINGFORM = SPELLINGFORM;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getPARTDRAWINGNO() {
        return PARTDRAWINGNO;
    }

    public void setPARTDRAWINGNO(String PARTDRAWINGNO) {
        this.PARTDRAWINGNO = PARTDRAWINGNO;
    }

    public String getCOMPDRAWINGNO() {
        return COMPDRAWINGNO;
    }

    public void setCOMPDRAWINGNO(String COMPDRAWINGNO) {
        this.COMPDRAWINGNO = COMPDRAWINGNO;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getISSHARE() {
        return ISSHARE;
    }

    public void setISSHARE(String ISSHARE) {
        this.ISSHARE = ISSHARE;
    }

    public String getISELBOW() {
        return ISELBOW;
    }

    public void setISELBOW(String ISELBOW) {
        this.ISELBOW = ISELBOW;
    }

    public String getBLANKNO() {
        return BLANKNO;
    }

    public void setBLANKNO(String BLANKNO) {
        this.BLANKNO = BLANKNO;
    }

    public BigDecimal getINVENTORYQTY() {
        return INVENTORYQTY;
    }

    public void setINVENTORYQTY(BigDecimal INVENTORYQTY) {
        this.INVENTORYQTY = INVENTORYQTY;
    }

    public BigDecimal getPLANQTY() {
        return PLANQTY;
    }

    public void setPLANQTY(BigDecimal PLANQTY) {
        this.PLANQTY = PLANQTY;
    }

    public BigDecimal getUNHASDISPATCHEDQTY() {
        return UNHASDISPATCHEDQTY;
    }

    public void setUNHASDISPATCHEDQTY(BigDecimal UNHASDISPATCHEDQTY) {
        this.UNHASDISPATCHEDQTY = UNHASDISPATCHEDQTY;
    }

    public BigDecimal getHASDISPATCHEDQTY() {
        return HASDISPATCHEDQTY;
    }

    public void setHASDISPATCHEDQTY(BigDecimal HASDISPATCHEDQTY) {
        this.HASDISPATCHEDQTY = HASDISPATCHEDQTY;
    }

    public String getLENGTH() {
        return LENGTH;
    }

    public void setLENGTH(String LENGTH) {
        this.LENGTH = LENGTH;
    }

    public String getNO() {
        return NO;
    }

    public void setNO(String NO) {
        this.NO = NO;
    }

    public String getNOS() {
        return NOS;
    }

    public void setNOS(String NOS) {
        this.NOS = NOS;
    }

    public String getMATERIAL() {
        return MATERIAL;
    }

    public void setMATERIAL(String MATERIAL) {
        this.MATERIAL = MATERIAL;
    }

    public String getSPECIFICATIONS() {
        return SPECIFICATIONS;
    }

    public void setSPECIFICATIONS(String SPECIFICATIONS) {
        this.SPECIFICATIONS = SPECIFICATIONS;
    }

    public String getMOMLEFTWELD() {
        return MOMLEFTWELD;
    }

    public void setMOMLEFTWELD(String MOMLEFTWELD) {
        this.MOMLEFTWELD = MOMLEFTWELD;
    }

    public String getMOMRIGHTWELD() {
        return MOMRIGHTWELD;
    }

    public void setMOMRIGHTWELD(String MOMRIGHTWELD) {
        this.MOMRIGHTWELD = MOMRIGHTWELD;
    }

    public String getSUBSTITUTE() {
        return SUBSTITUTE;
    }

    public void setSUBSTITUTE(String SUBSTITUTE) {
        this.SUBSTITUTE = SUBSTITUTE;
    }

    public BigDecimal getMOMBENDNUMBER() {
        return MOMBENDNUMBER;
    }

    public void setMOMBENDNUMBER(BigDecimal MOMBENDNUMBER) {
        this.MOMBENDNUMBER = MOMBENDNUMBER;
    }

    public String getNOTES() {
        return NOTES;
    }

    public void setNOTES(String NOTES) {
        this.NOTES = NOTES;
    }
}
