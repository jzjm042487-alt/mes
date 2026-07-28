package com.yuejun.springboot.lj.entity;



import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2023/9/12$
 * @see
 */

public class AutomaticWelding {
    private String ID;//零件订单id
    private String PID;//派工单id
    private String ILID;//派工单明细id
    private String BID;//分批订单id
    private String MOMJOBNUMBER;//工号
    private String PARTSDRAWINGNUMBER;//部件图号
    private String SPECIFICATIONS;//规格材质
    private String COMPONENTDRAWINGNUMBER;//零件图号
    private String BATCHNUMBER;//批次号
    private BigDecimal NUMBEROFPIPES;//管子数量
    private BigDecimal LENGTH;//长度
    private BigDecimal MOMLENGTH;//接长
    private String EXTENSIONTYPE;//接长形式
    private BigDecimal EXTENSIONNUMBER;//接长数量
    private BigDecimal Loadednumber;//已上料数量
    private String isfeeding;//是否上料
    private String MOMORIENTATION;//方向
    private BigDecimal MOMROOTNUMBER;//根数
    private BigDecimal MOMNUMBER;
    private Diagram diagram;//简图
    private String[] collaborator;//协同人
    private BigDecimal screensnumber;//屏数
    private BigDecimal FINISHEDNUM;//报工数量
    private String SPELLING;//拼法
    private String  SMALLSCREENTYPE;//拼法形式
    private BigDecimal  SERIALNUMBER;//序列号
    private BigDecimal  QTY;//次大屏屏数
    private BigDecimal  FINISHQTY;//次大屏完成数
    private String LID;//次大屏拼接详情id
    private String DID;//次大屏主表id
    private Integer no;//序号
    private String  MOMRUNNINGSCREENFFORMAT;//跑屏形式
    private BigDecimal MOMCONVERSIONSEQNUMBER;//转装配数量
    private String MOMCONVERSIONSEQ;//转装配
    private String MOMISSTANDARDEND;//是否基准端
    private String PRODUCTIONSTATUS;
    private String XID;//线边库id
    private String SERIALNUMBERS;//已排序列号
    private  BigDecimal MOMLEFTSECTIONDISTANCE;//左节距
    private  BigDecimal MOMRIGHTSECTIONDISTANCE;//右节距
    private  BigDecimal MOMSLOPE;//斜率
    private String CODE;//条码
    private String MOMTUBECOILTOPCODE;//头码
    private String MOMTUBECOILTAILCODE;//尾码
    private String[] EXTENSIONIDS;//上料记录ids
    private String MOMISUSED;//是否上料
    private String status;//状态

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMOMISUSED() {
        return MOMISUSED;
    }

    public void setMOMISUSED(String MOMISUSED) {
        this.MOMISUSED = MOMISUSED;
    }

    public String[] getEXTENSIONIDS() {
        return EXTENSIONIDS;
    }

    public void setEXTENSIONIDS(String[] EXTENSIONIDS) {
        this.EXTENSIONIDS = EXTENSIONIDS;
    }

    public String getMOMTUBECOILTOPCODE() {
        return MOMTUBECOILTOPCODE;
    }

    public void setMOMTUBECOILTOPCODE(String MOMTUBECOILTOPCODE) {
        this.MOMTUBECOILTOPCODE = MOMTUBECOILTOPCODE;
    }

    public String getMOMTUBECOILTAILCODE() {
        return MOMTUBECOILTAILCODE;
    }

    public void setMOMTUBECOILTAILCODE(String MOMTUBECOILTAILCODE) {
        this.MOMTUBECOILTAILCODE = MOMTUBECOILTAILCODE;
    }

    public String getCODE() {
        return CODE;
    }

    public void setCODE(String CODE) {
        this.CODE = CODE;
    }

    public BigDecimal getMOMSLOPE() {
        return MOMSLOPE;
    }

    public void setMOMSLOPE(BigDecimal MOMSLOPE) {
        this.MOMSLOPE = MOMSLOPE;
    }

    public BigDecimal getMOMLEFTSECTIONDISTANCE() {
        return MOMLEFTSECTIONDISTANCE;
    }

    public void setMOMLEFTSECTIONDISTANCE(BigDecimal MOMLEFTSECTIONDISTANCE) {
        this.MOMLEFTSECTIONDISTANCE = MOMLEFTSECTIONDISTANCE;
    }

    public BigDecimal getMOMRIGHTSECTIONDISTANCE() {
        return MOMRIGHTSECTIONDISTANCE;
    }

    public void setMOMRIGHTSECTIONDISTANCE(BigDecimal MOMRIGHTSECTIONDISTANCE) {
        this.MOMRIGHTSECTIONDISTANCE = MOMRIGHTSECTIONDISTANCE;
    }

    public String getDID() {
        return DID;
    }

    public void setDID(String DID) {
        this.DID = DID;
    }

    public String getSERIALNUMBERS() {
        return SERIALNUMBERS;
    }

    public void setSERIALNUMBERS(String SERIALNUMBERS) {
        this.SERIALNUMBERS = SERIALNUMBERS;
    }

    public String getXID() {
        return XID;
    }

    public void setXID(String XID) {
        this.XID = XID;
    }


    public String getPRODUCTIONSTATUS() {
        return PRODUCTIONSTATUS;
    }

    public void setPRODUCTIONSTATUS(String PRODUCTIONSTATUS) {
        this.PRODUCTIONSTATUS = PRODUCTIONSTATUS;
    }

    public String getMOMISSTANDARDEND() {
        return MOMISSTANDARDEND;
    }

    public void setMOMISSTANDARDEND(String MOMISSTANDARDEND) {
        this.MOMISSTANDARDEND = MOMISSTANDARDEND;
    }

    public String getMOMCONVERSIONSEQ() {
        return MOMCONVERSIONSEQ;
    }

    public void setMOMCONVERSIONSEQ(String MOMCONVERSIONSEQ) {
        this.MOMCONVERSIONSEQ = MOMCONVERSIONSEQ;
    }

    public BigDecimal getMOMCONVERSIONSEQNUMBER() {
        return MOMCONVERSIONSEQNUMBER;
    }

    public void setMOMCONVERSIONSEQNUMBER(BigDecimal MOMCONVERSIONSEQNUMBER) {
        this.MOMCONVERSIONSEQNUMBER = MOMCONVERSIONSEQNUMBER;
    }

    public String getPID() {
        return PID;
    }

    public void setPID(String PID) {
        this.PID = PID;
    }

    public String getILID() {
        return ILID;
    }

    public void setILID(String ILID) {
        this.ILID = ILID;
    }

    public String getBID() {
        return BID;
    }

    public void setBID(String BID) {
        this.BID = BID;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getSPECIFICATIONS() {
        return SPECIFICATIONS;
    }

    public void setSPECIFICATIONS(String SPECIFICATIONS) {
        this.SPECIFICATIONS = SPECIFICATIONS;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public String getBATCHNUMBER() {
        return BATCHNUMBER;
    }

    public void setBATCHNUMBER(String BATCHNUMBER) {
        this.BATCHNUMBER = BATCHNUMBER;
    }

    public BigDecimal getNUMBEROFPIPES() {
        return NUMBEROFPIPES;
    }

    public void setNUMBEROFPIPES(BigDecimal NUMBEROFPIPES) {
        this.NUMBEROFPIPES = NUMBEROFPIPES;
    }

    public BigDecimal getLENGTH() {
        return LENGTH;
    }

    public void setLENGTH(BigDecimal LENGTH) {
        this.LENGTH = LENGTH;
    }

    public BigDecimal getMOMLENGTH() {
        return MOMLENGTH;
    }

    public void setMOMLENGTH(BigDecimal MOMLENGTH) {
        this.MOMLENGTH = MOMLENGTH;
    }

    public String getEXTENSIONTYPE() {
        return EXTENSIONTYPE;
    }

    public void setEXTENSIONTYPE(String EXTENSIONTYPE) {
        this.EXTENSIONTYPE = EXTENSIONTYPE;
    }

    public BigDecimal getEXTENSIONNUMBER() {
        return EXTENSIONNUMBER;
    }

    public void setEXTENSIONNUMBER(BigDecimal EXTENSIONNUMBER) {
        this.EXTENSIONNUMBER = EXTENSIONNUMBER;
    }

    public BigDecimal getLoadednumber() {
        return Loadednumber;
    }

    public void setLoadednumber(BigDecimal loadednumber) {
        Loadednumber = loadednumber;
    }

    public String getIsfeeding() {
        return isfeeding;
    }

    public void setIsfeeding(String isfeeding) {
        this.isfeeding = isfeeding;
    }

    public String getMOMORIENTATION() {
        return MOMORIENTATION;
    }

    public void setMOMORIENTATION(String MOMORIENTATION) {
        this.MOMORIENTATION = MOMORIENTATION;
    }

    public BigDecimal getMOMROOTNUMBER() {
        return MOMROOTNUMBER;
    }

    public void setMOMROOTNUMBER(BigDecimal MOMROOTNUMBER) {
        this.MOMROOTNUMBER = MOMROOTNUMBER;
    }

    public BigDecimal getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(BigDecimal MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public Diagram getDiagram() {
        return diagram;
    }

    public void setDiagram(Diagram diagram) {
        this.diagram = diagram;
    }

    public String[] getCollaborator() {
        return collaborator;
    }

    public void setCollaborator(String[] collaborator) {
        this.collaborator = collaborator;
    }

    public BigDecimal getScreensnumber() {
        return screensnumber;
    }

    public void setScreensnumber(BigDecimal screensnumber) {
        this.screensnumber = screensnumber;
    }

    public BigDecimal getFINISHEDNUM() {
        return FINISHEDNUM;
    }

    public void setFINISHEDNUM(BigDecimal FINISHEDNUM) {
        this.FINISHEDNUM = FINISHEDNUM;
    }

    public String getSPELLING() {
        return SPELLING;
    }

    public void setSPELLING(String SPELLING) {
        this.SPELLING = SPELLING;
    }

    public String getSMALLSCREENTYPE() {
        return SMALLSCREENTYPE;
    }

    public void setSMALLSCREENTYPE(String SMALLSCREENTYPE) {
        this.SMALLSCREENTYPE = SMALLSCREENTYPE;
    }


    public BigDecimal getSERIALNUMBER() {
        return SERIALNUMBER;
    }

    public void setSERIALNUMBER(BigDecimal SERIALNUMBER) {
        this.SERIALNUMBER = SERIALNUMBER;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public BigDecimal getFINISHQTY() {
        return FINISHQTY;
    }

    public void setFINISHQTY(BigDecimal FINISHQTY) {
        this.FINISHQTY = FINISHQTY;
    }

    public String getLID() {
        return LID;
    }

    public void setLID(String LID) {
        this.LID = LID;
    }

    public Integer getNo() {
        return no;
    }

    public void setNo(Integer no) {
        this.no = no;
    }

    public String getMOMRUNNINGSCREENFFORMAT() {
        return MOMRUNNINGSCREENFFORMAT;
    }

    public void setMOMRUNNINGSCREENFFORMAT(String MOMRUNNINGSCREENFFORMAT) {
        this.MOMRUNNINGSCREENFFORMAT = MOMRUNNINGSCREENFFORMAT;
    }
}
