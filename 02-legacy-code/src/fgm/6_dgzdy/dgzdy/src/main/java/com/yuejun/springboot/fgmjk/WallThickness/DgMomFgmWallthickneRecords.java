package com.yuejun.springboot.fgmjk.WallThickness;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;


@ApiModel(description = "壁厚检测记录数据实体")
public class DgMomFgmWallthickneRecords {
    private static final long serialVersionUID = 1L;

    /**
     * 技术要求上限
     */
    @ApiModelProperty(value = "技术要求上限", required = false)
    private String JSYQSX;

    /**
     * 技术要求下限
     */
    @ApiModelProperty(value = "技术要求下限", required = false)
    private String JSYQXX;

    /**
     * 焊缝
     */
    @ApiModelProperty(value = "焊缝", required = false)
    private String HFBM;

    @ApiModelProperty(value = "检测仪器编码", required = false)
    private String TESTINGINSTRUMCODE;
    @ApiModelProperty(value = "有效期(字符串格式)", required = false)
    private String VALIDITYPERIOD2;
    /**
     * 主键
     */
    @ApiModelProperty(value = "主键ID(新增时自动生成)", required = false)
    private String ID;

    /**
     * 材质
     */
    @ApiModelProperty(value = "材质", required = true)
    private String MATERIAL;

    /**
     * 规格
     */
    @ApiModelProperty(value = "规格", required = true)
    private String SPECIFICATION;

    /**
     * 数据1
     */
    @ApiModelProperty(value = "数据1", required = true)
    private String DATA1;

    /**
     * 数据2
     */
    @ApiModelProperty(value = "数据2", required = true)
    private String DATA2;

    /**
     * 0:合格，1不合格
     */
    @ApiModelProperty(value = "检测结论(0:合格，1:不合格)", required = true)
    private String CHECKRESULT;

    /**
     * 在制屏ID
     */
    @ApiModelProperty(value = "在制屏ID", required = true)
    private String ZZPID;

    /**
     * 仪器ID
     */
    @ApiModelProperty(value = "仪器ID", required = true)
    private String YQID;

    /**
     *      
     */
    @ApiModelProperty(value = "备用字段1", required = false)
    private String MOMBY1;

    /**
     *      
     */
    @ApiModelProperty(value = "备用字段10", required = false)
    private String MOMBY10;

    /**
     *      
     */
    @ApiModelProperty(value = "备用字段2", required = false)
    private String MOMBY2;

    /**
     *      
     */
    @ApiModelProperty(value = "备用字段3", required = false)
    private String MOMBY3;

    /**
     *      
     */
    @ApiModelProperty(value = "备用字段4", required = false)
    private String MOMBY4;

    /**
     *      
     */
    @ApiModelProperty(value = "备用字段5", required = false)
    private String MOMBY5;

    /**
     *      
     */
    @ApiModelProperty(value = "备用字段6", required = false)
    private String MOMBY6;

    /**
     *      
     */
    @ApiModelProperty(value = "备用字段7", required = false)
    private String MOMBY7;

    /**
     *      
     */
    @ApiModelProperty(value = "备用字段8", required = false)
    private String MOMBY8;

    /**
     *      
     */
    @ApiModelProperty(value = "备用字段9", required = false)
    private String MOMBY9;

    /**
     *      
     */
    @ApiModelProperty(value = "创建人", required = false)
    private String MOMCREATEEDIT_CREATEDBY;

    @ApiModelProperty(value = "创建人(字符串格式)", required = false)
    private String MOMCREATEEDITCREATEDBY;

    /**
     *      
     */
    @ApiModelProperty(value = "创建时间", required = false)
    private Date MOMCREATEEDIT_CREATEDON;
    @ApiModelProperty(value = "创建时间(字符串格式)", required = false)
    private String MOMCREATEEDITCREATEDON;

    /**
     *      
     */
    @ApiModelProperty(value = "修改人", required = false)
    private String MOMCREATEEDIT_LASTCHANGEDBY;
    @ApiModelProperty(value = "修改人(字符串格式)", required = false)
    private String MOMCREATEEDITLASTCHANGEDBY;

    /**
     *      
     */
    @ApiModelProperty(value = "修改时间", required = false)
    private Date MOMCREATEEDIT_LASTCHANGEDON;
    @ApiModelProperty(value = "修改时间(字符串格式)", required = false)
    private String MOMCREATEEDITLASTCHANGEDON;

    /**
     *      
     */
    @ApiModelProperty(value = "数据状态", required = false)
    private String MOMDATASTATE;

    /**
     *
     */
    @ApiModelProperty(value = "版本号", required = false)
    private Date VERSION;


    /**
     * 检查日期
     */
    @ApiModelProperty(value = "检查日期(可选，有默认值)", required = false)
    private String CHECKDATE;


    public String getCHECKDATE() {
        return CHECKDATE;
    }

    public void setCHECKDATE(String CHECKDATE) {
        this.CHECKDATE = CHECKDATE;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMATERIAL() {
        return MATERIAL;
    }

    public void setMATERIAL(String MATERIAL) {
        this.MATERIAL = MATERIAL;
    }

    public String getSPECIFICATION() {
        return SPECIFICATION;
    }

    public void setSPECIFICATION(String SPECIFICATION) {
        this.SPECIFICATION = SPECIFICATION;
    }

    public String getDATA1() {
        return DATA1;
    }

    public void setDATA1(String DATA1) {
        this.DATA1 = DATA1;
    }

    public String getDATA2() {
        return DATA2;
    }

    public void setDATA2(String DATA2) {
        this.DATA2 = DATA2;
    }

    public String getCHECKRESULT() {
        return CHECKRESULT;
    }

    public void setCHECKRESULT(String CHECKRESULT) {
        this.CHECKRESULT = CHECKRESULT;
    }

    public String getZZPID() {
        return ZZPID;
    }

    public void setZZPID(String ZZPID) {
        this.ZZPID = ZZPID;
    }

    public String getYQID() {
        return YQID;
    }

    public void setYQID(String YQID) {
        this.YQID = YQID;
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

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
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

    public String getTESTINGINSTRUMCODE() {
        return TESTINGINSTRUMCODE;
    }

    public void setTESTINGINSTRUMCODE(String TESTINGINSTRUMCODE) {
        this.TESTINGINSTRUMCODE = TESTINGINSTRUMCODE;
    }

    public String getVALIDITYPERIOD2() {
        return VALIDITYPERIOD2;
    }

    public void setVALIDITYPERIOD2(String VALIDITYPERIOD2) {
        this.VALIDITYPERIOD2 = VALIDITYPERIOD2;
    }

    public String getJSYQSX() {
        return JSYQSX;
    }

    public void setJSYQSX(String JSYQSX) {
        this.JSYQSX = JSYQSX;
    }

    public String getJSYQXX() {
        return JSYQXX;
    }

    public void setJSYQXX(String JSYQXX) {
        this.JSYQXX = JSYQXX;
    }

    public String getHFBM() {
        return HFBM;
    }

    public void setHFBM(String HFBM) {
        this.HFBM = HFBM;
    }
}
