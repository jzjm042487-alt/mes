package com.yuejun.springboot.fgmjk.Bom;

import io.swagger.annotations.ApiModel;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;


@ApiModel(description = "BOM实体")
public class Bom {

    /**
     * 零件类别
     */
    private String LJLB;
    /**
     * 新零件类别
     */
    private String NEWLJLB;

    /**
     * 零件类型名称
     */
    private String MOMCOMPONENTTYPENAME;
    /**
     * 日期搜索起始
     */
    private String SEARCHTIME1;
    /**
     * 日期搜索结束
     */

    private String SEARCHTIME2;

    private String VERSION;

    /**
     * 厚度
     */
    private String MOMTHICK;


    /**
     * 壁厚
     */
    private String MOMWALLTHICKNESS;

    /**
     * 直径
     */
    private String MOMDIAMETER;
    /**
     * 高度
     */
    private String MOMCOMPONENTHEIGHT;

    /**
     * 长度
     */
    private String MOMCOMPONENTLENGTH;
    /**
     * 宽度
     */
    private String MOMCOMPONENTWIDTH;

    private String ID;

    /**
     * BOM——ID
     */
    private String MOMBOMID;

    /**
     * BOM——父ID
     */
    private String MOMPBOMID;

    /**
     * 零件id (物料表)
     */
    private String MOMCOMPONENTID;
    /**
     * 零件id (零件清单表)
     */
    private String MOMCOMPONENTGID;
    /**
     * 父零件id (物料表)
     */
    private String MOMCOMPONENTPID;
    /**
     * 物料换算用量
     */
    private BigDecimal MOMCONVERSIONQUANTITY;

    /**
     * 所属部件ID，一份部件的下级信息都是一个部件ID
     */
    private String MOMSSBJGUID;

    /**
     * 所属部件ID，多个版本，相同的部件图号的部件ID
     */
    private String MOMBJGUID;

    /**
     * 部件版本号
     */
    private String MOMVERSIONNUMBER;

    /**
     * 创建人
     */
    private String MOMCREATEEDITCREATEDBY;
    /**
     * 创建时间
     */
    private String MOMCREATEEDITCREATEDON;

    /**
     * 修改人
     */
    private String MOMCREATEEDITLASTCHANGEDBY;


    /**
     * 修改时间
     */
    private String MOMCREATEEDITLASTCHANGEDON;


    /**
     * 数据状态
     */
    private String MOMDATASTATE;

    /**
     * 备用字段1-10
     */
    private String MOMBY1;
    private String MOMBY2;
    private String MOMBY3;
    private String MOMBY4;
    private String MOMBY5;
    private String MOMBY6;
    private String MOMBY7;
    private String MOMBY8;
    private String MOMBY9;
    private String MOMBY10;

    /**
     * 工艺路线主表ID
     */
    private String MOMPROCESSROUTEID;

    /**
     * 工艺路线明细表ID
     */
    private String MOMPROCESSROUTEDETAILID;

    /**
     * 车间
     */
    private String MOMWORKSHOPID;

    /**
     * 层级码
     */
    private String MOMLEVELCODE;


    /**
     * 零件提前期
     */
    private String MOMADVANCETIME;

    /**
     * 分批数量
     */
    private String MOMBATCHQUANTITY;

    /**
     * 合批数量
     */
    private String MOMLOTQUANTITY;

    /**
     * 零件图号
     */
    private String MOMCOMPONENTDRAWING;

    /**
     * 零件名称
     */
    private String MOMCOMPONENTNAME;

    /**
     * 材质
     */
    private String MOMMATERIAL;
    /**
     * 棍哥
     */
    private String MOMSPECIFICATION;

    /**
     * 下料尺寸
     */
    private String BLANKSIZE;
    /**
     * 设计备注
     */
    private String SJBZ;
    /**
     * capp标识层级序号
     */
    private String SEQNO;

    /**
     * 单重
     */
    private String SINGLEWEIGHT;

    /**
     * 定额
     */
    private String DE;

    /**
     * 数据序号
     */
    private BigDecimal ZJLXH;

    /**
     * 计划数
     */
    private String QTY;

    /**
     * 零件的编码
     */
    private String COMPCODE;

    /**
     * 部件图号
     */
    private String SSBJDH;

    /**
     * 工艺备注
     */
    private String GYBZ;

    /**
     * 总账
     */
    private String SUMWEIGHT;



    private String ROUTELINE;

    public String getROUTELINE() {
        return ROUTELINE;
    }

    public void setROUTELINE(String ROUTELINE) {
        this.ROUTELINE = ROUTELINE;
    }

    public String getMOMTHICK() {
        return MOMTHICK;
    }

    public void setMOMTHICK(String MOMTHICK) {
        this.MOMTHICK = MOMTHICK;
    }

    public String getMOMWALLTHICKNESS() {
        return MOMWALLTHICKNESS;
    }

    public void setMOMWALLTHICKNESS(String MOMWALLTHICKNESS) {
        this.MOMWALLTHICKNESS = MOMWALLTHICKNESS;
    }

    public String getMOMDIAMETER() {
        return MOMDIAMETER;
    }

    public void setMOMDIAMETER(String MOMDIAMETER) {
        this.MOMDIAMETER = MOMDIAMETER;
    }

    public String getMOMCOMPONENTHEIGHT() {
        return MOMCOMPONENTHEIGHT;
    }

    public void setMOMCOMPONENTHEIGHT(String MOMCOMPONENTHEIGHT) {
        this.MOMCOMPONENTHEIGHT = MOMCOMPONENTHEIGHT;
    }

    public String getMOMCOMPONENTLENGTH() {
        return MOMCOMPONENTLENGTH;
    }

    public void setMOMCOMPONENTLENGTH(String MOMCOMPONENTLENGTH) {
        this.MOMCOMPONENTLENGTH = MOMCOMPONENTLENGTH;
    }

    public String getMOMCOMPONENTWIDTH() {
        return MOMCOMPONENTWIDTH;
    }

    public void setMOMCOMPONENTWIDTH(String MOMCOMPONENTWIDTH) {
        this.MOMCOMPONENTWIDTH = MOMCOMPONENTWIDTH;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMBOMID() {
        return MOMBOMID;
    }

    public void setMOMBOMID(String MOMBOMID) {
        this.MOMBOMID = MOMBOMID;
    }

    public String getMOMPBOMID() {
        return MOMPBOMID;
    }

    public void setMOMPBOMID(String MOMPBOMID) {
        this.MOMPBOMID = MOMPBOMID;
    }

    public String getMOMCOMPONENTID() {
        return MOMCOMPONENTID;
    }

    public void setMOMCOMPONENTID(String MOMCOMPONENTID) {
        this.MOMCOMPONENTID = MOMCOMPONENTID;
    }

    public String getMOMCOMPONENTGID() {
        return MOMCOMPONENTGID;
    }

    public void setMOMCOMPONENTGID(String MOMCOMPONENTGID) {
        this.MOMCOMPONENTGID = MOMCOMPONENTGID;
    }

    public String getMOMCOMPONENTPID() {
        return MOMCOMPONENTPID;
    }

    public void setMOMCOMPONENTPID(String MOMCOMPONENTPID) {
        this.MOMCOMPONENTPID = MOMCOMPONENTPID;
    }

    public BigDecimal getMOMCONVERSIONQUANTITY() {
        return MOMCONVERSIONQUANTITY;
    }

    public void setMOMCONVERSIONQUANTITY(BigDecimal MOMCONVERSIONQUANTITY) {
        this.MOMCONVERSIONQUANTITY = MOMCONVERSIONQUANTITY;
    }

    public String getMOMSSBJGUID() {
        return MOMSSBJGUID;
    }

    public void setMOMSSBJGUID(String MOMSSBJGUID) {
        this.MOMSSBJGUID = MOMSSBJGUID;
    }

    public String getMOMBJGUID() {
        return MOMBJGUID;
    }

    public void setMOMBJGUID(String MOMBJGUID) {
        this.MOMBJGUID = MOMBJGUID;
    }

    public String getMOMVERSIONNUMBER() {
        return MOMVERSIONNUMBER;
    }

    public void setMOMVERSIONNUMBER(String MOMVERSIONNUMBER) {
        this.MOMVERSIONNUMBER = MOMVERSIONNUMBER;
    }

    public String getMOMCREATEEDITCREATEDBY() {
        return MOMCREATEEDITCREATEDBY;
    }

    public void setMOMCREATEEDITCREATEDBY(String MOMCREATEEDITCREATEDBY) {
        this.MOMCREATEEDITCREATEDBY = MOMCREATEEDITCREATEDBY;
    }

    public String getMOMCREATEEDITCREATEDON() {
        return MOMCREATEEDITCREATEDON;
    }

    public void setMOMCREATEEDITCREATEDON(String MOMCREATEEDITCREATEDON) {
        this.MOMCREATEEDITCREATEDON = MOMCREATEEDITCREATEDON;
    }

    public String getMOMCREATEEDITLASTCHANGEDBY() {
        return MOMCREATEEDITLASTCHANGEDBY;
    }

    public void setMOMCREATEEDITLASTCHANGEDBY(String MOMCREATEEDITLASTCHANGEDBY) {
        this.MOMCREATEEDITLASTCHANGEDBY = MOMCREATEEDITLASTCHANGEDBY;
    }

    public String getMOMCREATEEDITLASTCHANGEDON() {
        return MOMCREATEEDITLASTCHANGEDON;
    }

    public void setMOMCREATEEDITLASTCHANGEDON(String MOMCREATEEDITLASTCHANGEDON) {
        this.MOMCREATEEDITLASTCHANGEDON = MOMCREATEEDITLASTCHANGEDON;
    }

    public String getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(String MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }

    public String getMOMBY1() {
        return MOMBY1;
    }

    public void setMOMBY1(String MOMBY1) {
        this.MOMBY1 = MOMBY1;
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

    public String getMOMBY10() {
        return MOMBY10;
    }

    public void setMOMBY10(String MOMBY10) {
        this.MOMBY10 = MOMBY10;
    }

    public String getMOMPROCESSROUTEID() {
        return MOMPROCESSROUTEID;
    }

    public void setMOMPROCESSROUTEID(String MOMPROCESSROUTEID) {
        this.MOMPROCESSROUTEID = MOMPROCESSROUTEID;
    }

    public String getMOMPROCESSROUTEDETAILID() {
        return MOMPROCESSROUTEDETAILID;
    }

    public void setMOMPROCESSROUTEDETAILID(String MOMPROCESSROUTEDETAILID) {
        this.MOMPROCESSROUTEDETAILID = MOMPROCESSROUTEDETAILID;
    }

    public String getMOMWORKSHOPID() {
        return MOMWORKSHOPID;
    }

    public void setMOMWORKSHOPID(String MOMWORKSHOPID) {
        this.MOMWORKSHOPID = MOMWORKSHOPID;
    }

    public String getMOMLEVELCODE() {
        return MOMLEVELCODE;
    }

    public void setMOMLEVELCODE(String MOMLEVELCODE) {
        this.MOMLEVELCODE = MOMLEVELCODE;
    }

    public String getMOMADVANCETIME() {
        return MOMADVANCETIME;
    }

    public void setMOMADVANCETIME(String MOMADVANCETIME) {
        this.MOMADVANCETIME = MOMADVANCETIME;
    }

    public String getMOMBATCHQUANTITY() {
        return MOMBATCHQUANTITY;
    }

    public void setMOMBATCHQUANTITY(String MOMBATCHQUANTITY) {
        this.MOMBATCHQUANTITY = MOMBATCHQUANTITY;
    }

    public String getMOMLOTQUANTITY() {
        return MOMLOTQUANTITY;
    }

    public void setMOMLOTQUANTITY(String MOMLOTQUANTITY) {
        this.MOMLOTQUANTITY = MOMLOTQUANTITY;
    }

    public String getMOMCOMPONENTDRAWING() {
        return MOMCOMPONENTDRAWING;
    }

    public void setMOMCOMPONENTDRAWING(String MOMCOMPONENTDRAWING) {
        this.MOMCOMPONENTDRAWING = MOMCOMPONENTDRAWING;
    }

    public String getMOMCOMPONENTNAME() {
        return MOMCOMPONENTNAME;
    }

    public void setMOMCOMPONENTNAME(String MOMCOMPONENTNAME) {
        this.MOMCOMPONENTNAME = MOMCOMPONENTNAME;
    }

    public String getMOMMATERIAL() {
        return MOMMATERIAL;
    }

    public void setMOMMATERIAL(String MOMMATERIAL) {
        this.MOMMATERIAL = MOMMATERIAL;
    }

    public String getMOMSPECIFICATION() {
        return MOMSPECIFICATION;
    }

    public void setMOMSPECIFICATION(String MOMSPECIFICATION) {
        this.MOMSPECIFICATION = MOMSPECIFICATION;
    }

    public String getBLANKSIZE() {
        return BLANKSIZE;
    }

    public void setBLANKSIZE(String BLANKSIZE) {
        this.BLANKSIZE = BLANKSIZE;
    }

    public String getSJBZ() {
        return SJBZ;
    }

    public void setSJBZ(String SJBZ) {
        this.SJBZ = SJBZ;
    }

    public String getSEQNO() {
        return SEQNO;
    }

    public void setSEQNO(String SEQNO) {
        this.SEQNO = SEQNO;
    }

    public String getSINGLEWEIGHT() {
        return SINGLEWEIGHT;
    }

    public void setSINGLEWEIGHT(String SINGLEWEIGHT) {
        this.SINGLEWEIGHT = SINGLEWEIGHT;
    }

    public String getDE() {
        return DE;
    }

    public void setDE(String DE) {
        this.DE = DE;
    }

    public BigDecimal getZJLXH() {
        return ZJLXH;
    }

    public void setZJLXH(BigDecimal ZJLXH) {
        this.ZJLXH = ZJLXH;
    }

    public String getQTY() {
        return QTY;
    }

    public void setQTY(String QTY) {
        this.QTY = QTY;
    }

    public String getCOMPCODE() {
        return COMPCODE;
    }

    public void setCOMPCODE(String COMPCODE) {
        this.COMPCODE = COMPCODE;
    }

    public String getSSBJDH() {
        return SSBJDH;
    }

    public void setSSBJDH(String SSBJDH) {
        this.SSBJDH = SSBJDH;
    }

    public String getGYBZ() {
        return GYBZ;
    }

    public void setGYBZ(String GYBZ) {
        this.GYBZ = GYBZ;
    }

    public String getSUMWEIGHT() {
        return SUMWEIGHT;
    }

    public void setSUMWEIGHT(String SUMWEIGHT) {
        this.SUMWEIGHT = SUMWEIGHT;
    }

    public String getSEARCHTIME1() {
        return SEARCHTIME1;
    }

    public void setSEARCHTIME1(String SEARCHTIME1) {
        this.SEARCHTIME1 = SEARCHTIME1;
    }

    public String getSEARCHTIME2() {
        return SEARCHTIME2;
    }

    public void setSEARCHTIME2(String SEARCHTIME2) {
        this.SEARCHTIME2 = SEARCHTIME2;
    }

    public String getVERSION() {
        return VERSION;
    }

    public void setVERSION(String VERSION) {
        this.VERSION = VERSION;
    }

    public String getMOMCOMPONENTTYPENAME() {
        return MOMCOMPONENTTYPENAME;
    }

    public void setMOMCOMPONENTTYPENAME(String MOMCOMPONENTTYPENAME) {
        this.MOMCOMPONENTTYPENAME = MOMCOMPONENTTYPENAME;
    }

    public String getLJLB() {
        return LJLB;
    }

    public void setLJLB(String LJLB) {
        this.LJLB = LJLB;
    }

    public String getNEWLJLB() {
        return NEWLJLB;
    }

    public void setNEWLJLB(String NEWLJLB) {
        this.NEWLJLB = NEWLJLB;
    }
}
