package com.yuejun.dgwebservice.bean;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * (工艺流转卡主表)
 * DGMOMPTMOMDGFGMPLMGYK
 */

@TableName(value = "DGMOMPTMOMDGFGMPLMGYK")
public class DgMomFgmPLMgyk {


    private static final long serialVersionUID = 1L;


    /**
     * 工艺卡汇总
     */
    private String CARDNAMEHZ;


    /**
     * 是否参数化
     */
    private String SFCSH;

    /**
     * 工艺升版时间
     */
    private String SSGYSBSJ;

    /**
     * 主键
     */
    private String ID;

    /**
     * 所属部件
     */
    private String BEPART;

    /**
     * 部件图号
     */
    private String BJTH;

    /**
     * 工艺流转卡ID
     */
    private String CARDFILEID;

    /**
     * 工艺流转卡版本
     */
    private String CARDFILEVERSION;

    /**
     * 材料牌号
     */
    private String CLPH;

    /**
     * 产品名称
     */
    private String CPMC;

    /**
     * 文件名
     */
    private String FILENAME;

    /**
     * 工时标准ID
     */
    private String GSBZID;

    /**
     * 产品工作令
     */
    private String JOBNUMBER;

    /**
     * 零件代号
     */
    private String LJDH;

    /**
     * 零件名称
     */
    private String LJMC;

    /**
     * 零件清单图号
     */
    private String LJQDTH;

    /**
     * 零件图号
     */
    private String LJTH;

    /**
     * 材料规格
     */
    private String MATERIELSIZE;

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
     * null
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     * null
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     * null
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     * null
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态(0:有效，1:无效)
     */
    private String MOMDATASTATE;

    /**
     * 是否弃用(0:否，1: 是)
     */
    private String MOMLSABANDON;

    /**
     * 数量
     */
    private String NUM;

    /**
     * 对象类型
     */
    private String OBJECTTYPE;

    /**
     * 上级对象主键
     */
    private String PARENTID;

    /**
     * 部件名称
     */
    private String PARTNAME;

    /**
     * 件号
     */
    private String PIECENUMBER;

    /**
     * 工艺规程文档ID
     */
    private String PROCESSDOCUMENTID;

    /**
     * 工艺余量
     */
    private String PROCESSMARGIN;

    /**
     * 工艺路线
     */
    private String PROCESSROUTE;

    /**
     * 工艺路线ID
     */
    private String PROCESSROUTEID;

    /**
     * 工艺路线版本
     */
    private String PROCESSROUTEVERSION;

    /**
     * 所属部件版本
     */
    private String SSBJBB;

    /**
     * 所属部件ID
     */
    private String SSBJGUID;

    /**
     * 下料尺寸
     */
    private String USEMATERIALSIZE;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;

    @TableField(exist = false)
    private List<DgMomFgmPLMgykmx> processinfo;


    /**
     * 所属工艺版本
     */
    private String SSGYBB;

    public String getSSGYBB() {
        return SSGYBB;
    }

    public void setSSGYBB(String SSGYBB) {
        this.SSGYBB = SSGYBB;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getBEPART() {
        return BEPART;
    }

    public void setBEPART(String BEPART) {
        this.BEPART = BEPART;
    }

    public String getBJTH() {
        return BJTH;
    }

    public void setBJTH(String BJTH) {
        this.BJTH = BJTH;
    }

    public String getCARDFILEID() {
        return CARDFILEID;
    }

    public void setCARDFILEID(String CARDFILEID) {
        this.CARDFILEID = CARDFILEID;
    }

    public String getCARDFILEVERSION() {
        return CARDFILEVERSION;
    }

    public void setCARDFILEVERSION(String CARDFILEVERSION) {
        this.CARDFILEVERSION = CARDFILEVERSION;
    }

    public String getCLPH() {
        return CLPH;
    }

    public void setCLPH(String CLPH) {
        this.CLPH = CLPH;
    }

    public String getCPMC() {
        return CPMC;
    }

    public void setCPMC(String CPMC) {
        this.CPMC = CPMC;
    }

    public String getFILENAME() {
        return FILENAME;
    }

    public void setFILENAME(String FILENAME) {
        this.FILENAME = FILENAME;
    }

    public String getGSBZID() {
        return GSBZID;
    }

    public void setGSBZID(String GSBZID) {
        this.GSBZID = GSBZID;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getLJDH() {
        return LJDH;
    }

    public void setLJDH(String LJDH) {
        this.LJDH = LJDH;
    }

    public String getLJMC() {
        return LJMC;
    }

    public void setLJMC(String LJMC) {
        this.LJMC = LJMC;
    }

    public String getLJQDTH() {
        return LJQDTH;
    }

    public void setLJQDTH(String LJQDTH) {
        this.LJQDTH = LJQDTH;
    }

    public String getLJTH() {
        return LJTH;
    }

    public void setLJTH(String LJTH) {
        this.LJTH = LJTH;
    }

    public String getMATERIELSIZE() {
        return MATERIELSIZE;
    }

    public void setMATERIELSIZE(String MATERIELSIZE) {
        this.MATERIELSIZE = MATERIELSIZE;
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

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public String getNUM() {
        return NUM;
    }

    public void setNUM(String NUM) {
        this.NUM = NUM;
    }

    public String getOBJECTTYPE() {
        return OBJECTTYPE;
    }

    public void setOBJECTTYPE(String OBJECTTYPE) {
        this.OBJECTTYPE = OBJECTTYPE;
    }

    public String getPARENTID() {
        return PARENTID;
    }

    public void setPARENTID(String PARENTID) {
        this.PARENTID = PARENTID;
    }

    public String getPARTNAME() {
        return PARTNAME;
    }

    public void setPARTNAME(String PARTNAME) {
        this.PARTNAME = PARTNAME;
    }

    public String getPIECENUMBER() {
        return PIECENUMBER;
    }

    public void setPIECENUMBER(String PIECENUMBER) {
        this.PIECENUMBER = PIECENUMBER;
    }

    public String getPROCESSDOCUMENTID() {
        return PROCESSDOCUMENTID;
    }

    public void setPROCESSDOCUMENTID(String PROCESSDOCUMENTID) {
        this.PROCESSDOCUMENTID = PROCESSDOCUMENTID;
    }

    public String getPROCESSMARGIN() {
        return PROCESSMARGIN;
    }

    public void setPROCESSMARGIN(String PROCESSMARGIN) {
        this.PROCESSMARGIN = PROCESSMARGIN;
    }

    public String getPROCESSROUTE() {
        return PROCESSROUTE;
    }

    public void setPROCESSROUTE(String PROCESSROUTE) {
        this.PROCESSROUTE = PROCESSROUTE;
    }

    public String getPROCESSROUTEID() {
        return PROCESSROUTEID;
    }

    public void setPROCESSROUTEID(String PROCESSROUTEID) {
        this.PROCESSROUTEID = PROCESSROUTEID;
    }

    public String getPROCESSROUTEVERSION() {
        return PROCESSROUTEVERSION;
    }

    public void setPROCESSROUTEVERSION(String PROCESSROUTEVERSION) {
        this.PROCESSROUTEVERSION = PROCESSROUTEVERSION;
    }

    public String getSSBJBB() {
        return SSBJBB;
    }

    public void setSSBJBB(String SSBJBB) {
        this.SSBJBB = SSBJBB;
    }

    public String getSSBJGUID() {
        return SSBJGUID;
    }

    public void setSSBJGUID(String SSBJGUID) {
        this.SSBJGUID = SSBJGUID;
    }

    public String getUSEMATERIALSIZE() {
        return USEMATERIALSIZE;
    }

    public void setUSEMATERIALSIZE(String USEMATERIALSIZE) {
        this.USEMATERIALSIZE = USEMATERIALSIZE;
    }

    public String getWORKSHOPLD() {
        return WORKSHOPLD;
    }

    public void setWORKSHOPLD(String WORKSHOPLD) {
        this.WORKSHOPLD = WORKSHOPLD;
    }

    public List<DgMomFgmPLMgykmx> getProcessinfo() {
        return processinfo;
    }

    public void setProcessinfo(List<DgMomFgmPLMgykmx> processinfo) {
        this.processinfo = processinfo;
    }

    public String getSSGYSBSJ() {
        return SSGYSBSJ;
    }

    public void setSSGYSBSJ(String SSGYSBSJ) {
        this.SSGYSBSJ = SSGYSBSJ;
    }

    public String getSFCSH() {
        return SFCSH;
    }

    public void setSFCSH(String SFCSH) {
        this.SFCSH = SFCSH;
    }

    public String getCARDNAMEHZ() {
        return CARDNAMEHZ;
    }

    public void setCARDNAMEHZ(String CARDNAMEHZ) {
        this.CARDNAMEHZ = CARDNAMEHZ;
    }
}
