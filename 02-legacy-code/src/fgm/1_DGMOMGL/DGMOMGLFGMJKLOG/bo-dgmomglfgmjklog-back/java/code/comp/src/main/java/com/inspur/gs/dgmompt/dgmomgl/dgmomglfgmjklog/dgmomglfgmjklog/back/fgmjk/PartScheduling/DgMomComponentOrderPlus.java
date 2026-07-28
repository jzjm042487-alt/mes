package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling;

import java.math.BigDecimal;
import java.util.Date;

public class DgMomComponentOrderPlus {

    private static final long serialVersionUID = 1L;

    /**
     * 是否为第一次排版
     */
    private String PBCS;

    /**
     * 分批订单ID
     */
    private String COMPONENTORDERBATCHID;

    /**
     * 下料尺寸
     */

    private String BLANKSIZE;
    /**
     * 一排料数量
     */
    private String MOMBY14;

    /**
     * cncPlan（数控计划：0：未计划 1：已计划）
     */
    private String CNCPLAN;

    /**
     * 已排料数量
     */
    private BigDecimal YPQTY;


    /**
     * 排版方式（0：分体排版  1：整体排版）
     */
    private String PBSTYLE;

    /**
     * 排版比例
     */
    private String PBBL;


    /**
     * 排料编号
     */
    private String PLNUMBER;

    /**
     * 材质
     */
    private String MRL;
    /**
     * 厚度
     */
    private String THICK;
    /**
     * 序号
     */
    private String SEQNO;

    private String UDA5C;

    /**
     * 主键
     */
    private String ID;


    /**
     * 零件code
     */
    private String COMPONENTDRAWINGCODE;


    /**
     * 零件名称
     */
    private String COMPONENTDRAWINGNAME;


    /**
     * 零件图号
     */
    private String COMPONENTDRAWINGNUMBER;


    /**
     * 零件ID
     */
    private String COMPONENTGID;


    /**
     * 零件父ID
     */
    private String COMPONENTPGID;


    /**
     * 完成数量
     */
    private BigDecimal FINISHQTY;

    /**
     * 是否已删除
     */
    private String HASDELETED;

    /**
     * 工号
     */
    private String JOBNUMBER;

    /**
     * 层级码(1:部件级,2:装配级,3:零件级,4:下级,5:下下级)-1: 部件级,2: 装配级,3: 零件级,4: 下级,5: 下下级,
     */
    private String LEVELCODE;

    /**
     * 层级码(erp对接备用)
     */
    private String LEVELCODENUM;

    /**
     * 物料ID
     */
    private String MATERIALID;

    /**
     * 备用字段1
     */
    private String MOMBY1;

    /**
     * 备用字段10
     */
    private String MOMBY10;

    /**
     * 备用字段2
     */
    private String MOMBY2;

    /**
     * 备用字段3
     */
    private String MOMBY3;

    /**
     * 备用字段4
     */
    private String MOMBY4;

    /**
     * 备用字段5
     */
    private String MOMBY5;

    /**
     * 备用字段6
     */
    private String MOMBY6;

    /**
     * 备用字段7
     */
    private String MOMBY7;

    /**
     * 备用字段8
     */
    private String MOMBY8;

    /**
     * 备用字段9
     */
    private String MOMBY9;

    /**
     *
     */
    private String MOMCREATEEDIT;

    /**
     *
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     *
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     *
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     *
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     *
     */
    private String MOMDATASTATE;

    /**
     * 数据所属车间
     */
    private String MOMWORKSHOPLD;

    /**
     * 零件订单生成方式(0:手动下发,1:ERP同步,2:共同整合)-0: 手动下发,1: ERP同步,2: 共同整合,
     */
    private String ORDERGENERATETYPE;

    /**
     * 订单状态(0:未开工,1:已开工,2:已完工)-0: 未开工,1: 已开工,2: 已完工,
     */
    private String ORDERSTATUS;

    /**
     * 生产类型(0:厂内,1:外协,2:外委,3:平衡)-0: 厂内,1: 外协,2: 外委,3: 平衡,
     */
    private String ORDERTYPE;

    /**
     * 部件订单ID
     */
    private String PARTORDERPLANID;

    /**
     * 部件名称
     */
    private String PARTSDRAWINGNAME;

    /**
     * 部件图号
     */
    private String PARTSDRAWINGNUMBER;

    /**
     * 计划开始时间(mrp或者自己编辑)
     */
    private String PLANBEGINDATE;

    /**
     * 计划结束时间(mrp或者自己编辑)
     */
    private String PLANENDDATE;

    /**
     * 项目名称
     */
    private String PROJECTNAME;

    /**
     * 计划数量
     */
    private BigDecimal QTY;

    /**
     * 所属部件GUID
     */
    private String SSBJGUID;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 废品数量
     */
    private BigDecimal WASTEQTY;

    /**
     * BOMid
     */
    private String BOMID;

    /**
     * 工艺文件号
     */
    private String CRAFTFILENUMBER;

    /**
     * 父级ID(103)
     */
    private String COMPONENTORDERPID;

    /**
     * 管子长度(103)
     */
    private BigDecimal TUBELENGTH;

    /**
     * 管子根数(103)
     */
    private BigDecimal TUBENUM;

    /**
     * 零件类型(103)-1: 次大屏,2: 小屏,3: 孔组件,4: 挖孔,5: 备料,6: 拼法,0: 常规订单,7: 弯管,8: 固定焊订单,
     */
    private String COMPONENTTYPE;

    /**
     * 拼法主表ID
     */
    private String PFID;

    /**
     * 拼法形式(103)
     */
    private String PFSTYLE;

    /**
     * 弯管图号(103)
     */
    private String ELBOWDRAWINGNUMBER;

    /**
     * 弯管ID
     */
    private String ELBOWID;

    /**
     * 孔组件编码
     */
    private String HOLEASSEMBLY;

    /**
     * 零件类别
     */
    private String LJLB;

    /**
     *
     */
    private String ELBOWPLANSTATUS;


    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getCOMPONENTDRAWINGCODE() {
        return COMPONENTDRAWINGCODE;
    }

    public void setCOMPONENTDRAWINGCODE(String COMPONENTDRAWINGCODE) {
        this.COMPONENTDRAWINGCODE = COMPONENTDRAWINGCODE;
    }

    public String getCOMPONENTDRAWINGNAME() {
        return COMPONENTDRAWINGNAME;
    }

    public void setCOMPONENTDRAWINGNAME(String COMPONENTDRAWINGNAME) {
        this.COMPONENTDRAWINGNAME = COMPONENTDRAWINGNAME;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public String getCOMPONENTGID() {
        return COMPONENTGID;
    }

    public void setCOMPONENTGID(String COMPONENTGID) {
        this.COMPONENTGID = COMPONENTGID;
    }

    public String getCOMPONENTPGID() {
        return COMPONENTPGID;
    }

    public void setCOMPONENTPGID(String COMPONENTPGID) {
        this.COMPONENTPGID = COMPONENTPGID;
    }

    public BigDecimal getFINISHQTY() {
        return FINISHQTY;
    }

    public void setFINISHQTY(BigDecimal FINISHQTY) {
        this.FINISHQTY = FINISHQTY;
    }

    public String getHASDELETED() {
        return HASDELETED;
    }

    public void setHASDELETED(String HASDELETED) {
        this.HASDELETED = HASDELETED;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getLEVELCODE() {
        return LEVELCODE;
    }

    public void setLEVELCODE(String LEVELCODE) {
        this.LEVELCODE = LEVELCODE;
    }

    public String getLEVELCODENUM() {
        return LEVELCODENUM;
    }

    public void setLEVELCODENUM(String LEVELCODENUM) {
        this.LEVELCODENUM = LEVELCODENUM;
    }

    public String getMATERIALID() {
        return MATERIALID;
    }

    public void setMATERIALID(String MATERIALID) {
        this.MATERIALID = MATERIALID;
    }

    public String getMOMBY1() {
        return MOMBY1;
    }

    public void setMOMBY1(String MOMBY1) {
        this.MOMBY1 = MOMBY1;
    }

    public String getMOMBY10() {
        return MOMBY10;
    }

    public void setMOMBY10(String MOMBY10) {
        this.MOMBY10 = MOMBY10;
    }

    public String getMOMBY2() {
        return MOMBY2;
    }

    public void setMOMBY2(String MOMBY2) {
        this.MOMBY2 = MOMBY2;
    }

    public String getMOMBY3() {
        return MOMBY3;
    }

    public void setMOMBY3(String MOMBY3) {
        this.MOMBY3 = MOMBY3;
    }

    public String getMOMBY4() {
        return MOMBY4;
    }

    public void setMOMBY4(String MOMBY4) {
        this.MOMBY4 = MOMBY4;
    }

    public String getMOMBY5() {
        return MOMBY5;
    }

    public void setMOMBY5(String MOMBY5) {
        this.MOMBY5 = MOMBY5;
    }

    public String getMOMBY6() {
        return MOMBY6;
    }

    public void setMOMBY6(String MOMBY6) {
        this.MOMBY6 = MOMBY6;
    }

    public String getMOMBY7() {
        return MOMBY7;
    }

    public void setMOMBY7(String MOMBY7) {
        this.MOMBY7 = MOMBY7;
    }

    public String getMOMBY8() {
        return MOMBY8;
    }

    public void setMOMBY8(String MOMBY8) {
        this.MOMBY8 = MOMBY8;
    }

    public String getMOMBY9() {
        return MOMBY9;
    }

    public void setMOMBY9(String MOMBY9) {
        this.MOMBY9 = MOMBY9;
    }

    public String getMOMCREATEEDIT() {
        return MOMCREATEEDIT;
    }

    public void setMOMCREATEEDIT(String MOMCREATEEDIT) {
        this.MOMCREATEEDIT = MOMCREATEEDIT;
    }

    public String getMOMCREATEEDIT_CREATEDBY() {
        return MOMCREATEEDIT_CREATEDBY;
    }

    public void setMOMCREATEEDIT_CREATEDBY(String MOMCREATEEDIT_CREATEDBY) {
        this.MOMCREATEEDIT_CREATEDBY = MOMCREATEEDIT_CREATEDBY;
    }

    public Date getMOMCREATEEDIT_CREATEDON() {
        return MOMCREATEEDIT_CREATEDON;
    }

    public void setMOMCREATEEDIT_CREATEDON(Date MOMCREATEEDIT_CREATEDON) {
        this.MOMCREATEEDIT_CREATEDON = MOMCREATEEDIT_CREATEDON;
    }

    public String getMOMCREATEEDIT_LASTCHANGEDBY() {
        return MOMCREATEEDIT_LASTCHANGEDBY;
    }

    public void setMOMCREATEEDIT_LASTCHANGEDBY(String MOMCREATEEDIT_LASTCHANGEDBY) {
        this.MOMCREATEEDIT_LASTCHANGEDBY = MOMCREATEEDIT_LASTCHANGEDBY;
    }

    public Date getMOMCREATEEDIT_LASTCHANGEDON() {
        return MOMCREATEEDIT_LASTCHANGEDON;
    }

    public void setMOMCREATEEDIT_LASTCHANGEDON(Date MOMCREATEEDIT_LASTCHANGEDON) {
        this.MOMCREATEEDIT_LASTCHANGEDON = MOMCREATEEDIT_LASTCHANGEDON;
    }

    public String getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(String MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }

    public String getMOMWORKSHOPLD() {
        return MOMWORKSHOPLD;
    }

    public void setMOMWORKSHOPLD(String MOMWORKSHOPLD) {
        this.MOMWORKSHOPLD = MOMWORKSHOPLD;
    }

    public String getORDERGENERATETYPE() {
        return ORDERGENERATETYPE;
    }

    public void setORDERGENERATETYPE(String ORDERGENERATETYPE) {
        this.ORDERGENERATETYPE = ORDERGENERATETYPE;
    }

    public String getORDERSTATUS() {
        return ORDERSTATUS;
    }

    public void setORDERSTATUS(String ORDERSTATUS) {
        this.ORDERSTATUS = ORDERSTATUS;
    }

    public String getORDERTYPE() {
        return ORDERTYPE;
    }

    public void setORDERTYPE(String ORDERTYPE) {
        this.ORDERTYPE = ORDERTYPE;
    }

    public String getPARTORDERPLANID() {
        return PARTORDERPLANID;
    }

    public void setPARTORDERPLANID(String PARTORDERPLANID) {
        this.PARTORDERPLANID = PARTORDERPLANID;
    }

    public String getPARTSDRAWINGNAME() {
        return PARTSDRAWINGNAME;
    }

    public void setPARTSDRAWINGNAME(String PARTSDRAWINGNAME) {
        this.PARTSDRAWINGNAME = PARTSDRAWINGNAME;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getPLANBEGINDATE() {
        return PLANBEGINDATE;
    }

    public void setPLANBEGINDATE(String PLANBEGINDATE) {
        this.PLANBEGINDATE = PLANBEGINDATE;
    }

    public String getPLANENDDATE() {
        return PLANENDDATE;
    }

    public void setPLANENDDATE(String PLANENDDATE) {
        this.PLANENDDATE = PLANENDDATE;
    }

    public String getPROJECTNAME() {
        return PROJECTNAME;
    }

    public void setPROJECTNAME(String PROJECTNAME) {
        this.PROJECTNAME = PROJECTNAME;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public String getSSBJGUID() {
        return SSBJGUID;
    }

    public void setSSBJGUID(String SSBJGUID) {
        this.SSBJGUID = SSBJGUID;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public BigDecimal getWASTEQTY() {
        return WASTEQTY;
    }

    public void setWASTEQTY(BigDecimal WASTEQTY) {
        this.WASTEQTY = WASTEQTY;
    }

    public String getBOMID() {
        return BOMID;
    }

    public void setBOMID(String BOMID) {
        this.BOMID = BOMID;
    }

    public String getCRAFTFILENUMBER() {
        return CRAFTFILENUMBER;
    }

    public void setCRAFTFILENUMBER(String CRAFTFILENUMBER) {
        this.CRAFTFILENUMBER = CRAFTFILENUMBER;
    }

    public String getCOMPONENTORDERPID() {
        return COMPONENTORDERPID;
    }

    public void setCOMPONENTORDERPID(String COMPONENTORDERPID) {
        this.COMPONENTORDERPID = COMPONENTORDERPID;
    }

    public BigDecimal getTUBELENGTH() {
        return TUBELENGTH;
    }

    public void setTUBELENGTH(BigDecimal TUBELENGTH) {
        this.TUBELENGTH = TUBELENGTH;
    }

    public BigDecimal getTUBENUM() {
        return TUBENUM;
    }

    public void setTUBENUM(BigDecimal TUBENUM) {
        this.TUBENUM = TUBENUM;
    }

    public String getCOMPONENTTYPE() {
        return COMPONENTTYPE;
    }

    public void setCOMPONENTTYPE(String COMPONENTTYPE) {
        this.COMPONENTTYPE = COMPONENTTYPE;
    }

    public String getPFID() {
        return PFID;
    }

    public void setPFID(String PFID) {
        this.PFID = PFID;
    }

    public String getPFSTYLE() {
        return PFSTYLE;
    }

    public void setPFSTYLE(String PFSTYLE) {
        this.PFSTYLE = PFSTYLE;
    }

    public String getELBOWDRAWINGNUMBER() {
        return ELBOWDRAWINGNUMBER;
    }

    public void setELBOWDRAWINGNUMBER(String ELBOWDRAWINGNUMBER) {
        this.ELBOWDRAWINGNUMBER = ELBOWDRAWINGNUMBER;
    }

    public String getELBOWID() {
        return ELBOWID;
    }

    public void setELBOWID(String ELBOWID) {
        this.ELBOWID = ELBOWID;
    }

    public String getHOLEASSEMBLY() {
        return HOLEASSEMBLY;
    }

    public void setHOLEASSEMBLY(String HOLEASSEMBLY) {
        this.HOLEASSEMBLY = HOLEASSEMBLY;
    }

    public String getLJLB() {
        return LJLB;
    }

    public void setLJLB(String LJLB) {
        this.LJLB = LJLB;
    }

    public String getELBOWPLANSTATUS() {
        return ELBOWPLANSTATUS;
    }

    public void setELBOWPLANSTATUS(String ELBOWPLANSTATUS) {
        this.ELBOWPLANSTATUS = ELBOWPLANSTATUS;
    }

    public String getUDA5C() {
        return UDA5C;
    }

    public void setUDA5C(String UDA5C) {
        this.UDA5C = UDA5C;
    }

    public String getMRL() {
        return MRL;
    }

    public void setMRL(String MRL) {
        this.MRL = MRL;
    }

    public String getTHICK() {
        return THICK;
    }

    public void setTHICK(String THICK) {
        this.THICK = THICK;
    }

    public String getSEQNO() {
        return SEQNO;
    }

    public void setSEQNO(String SEQNO) {
        this.SEQNO = SEQNO;
    }

    public String getPBSTYLE() {
        return PBSTYLE;
    }

    public void setPBSTYLE(String PBSTYLE) {
        this.PBSTYLE = PBSTYLE;
    }

    public String getPBBL() {
        return PBBL;
    }

    public void setPBBL(String PBBL) {
        this.PBBL = PBBL;
    }

    public String getPLNUMBER() {
        return PLNUMBER;
    }

    public void setPLNUMBER(String PLNUMBER) {
        this.PLNUMBER = PLNUMBER;
    }

    public BigDecimal getYPQTY() {
        return YPQTY;
    }

    public void setYPQTY(BigDecimal YPQTY) {
        this.YPQTY = YPQTY;
    }

    public String getCNCPLAN() {
        return CNCPLAN;
    }

    public void setCNCPLAN(String CNCPLAN) {
        this.CNCPLAN = CNCPLAN;
    }

    public String getMOMBY14() {
        return MOMBY14;
    }

    public void setMOMBY14(String MOMBY14) {
        this.MOMBY14 = MOMBY14;
    }

    public String getBLANKSIZE() {
        return BLANKSIZE;
    }

    public void setBLANKSIZE(String BLANKSIZE) {
        this.BLANKSIZE = BLANKSIZE;
    }

    public String getCOMPONENTORDERBATCHID() {
        return COMPONENTORDERBATCHID;
    }

    public void setCOMPONENTORDERBATCHID(String COMPONENTORDERBATCHID) {
        this.COMPONENTORDERBATCHID = COMPONENTORDERBATCHID;
    }

    public String getPBCS() {
        return PBCS;
    }

    public void setPBCS(String PBCS) {
        this.PBCS = PBCS;
    }
}
