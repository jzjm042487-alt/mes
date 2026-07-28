package com.yuejun.springboot.fgmjk.WallThickness;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
import java.util.List;

/**
 * 壁厚检测配置
 */

@ApiModel(description = "壁厚检测配置实体")
public class DgMomFgmWallthickness {

    private static final long serialVersionUID = 1L;


    /**
     * 默认比例
     */
    @ApiModelProperty(value = "默认比例", required = false)
    private String MRBL;

    /**
     * 工序编码
     */
    @ApiModelProperty(value = "工序编码", required = false)
    private String MOMPROCESSCODE;
    /**
     * 工序名称
     */
    @ApiModelProperty(value = "工序名称", required = false)
    private String MOMPROCESSNAME;
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", required = false)
    private String MOMCREATETIME;

    /**
     * 壁厚检测配置明细实体
     */
    @ApiModelProperty(value = "壁厚检测配置明细列表", required = true)
    private List<DgMomFgmWallthicknessMx> dgMomWallthicknessMxList;


    /**
     * 工厂名称
     */
    @ApiModelProperty(value = "工厂名称", required = false)
    private String MOMFACTORYNAME;
    /**
     * 部件类型
     */
    @ApiModelProperty(value = "部件类型", required = false)
    private String MOMPARTTYPE;
    /**
     * 主键
     */
    @ApiModelProperty(value = "主键ID(编辑时必填，新增时自动生成)", required = false)
    private String ID;

    /**
     * 检测类型
     */
    @ApiModelProperty(value = "检测类型", required = true)
    private String MOMJCLE;

    /**
     * 部件类型
     */
    @ApiModelProperty(value = "部件类别ID", required = true)
    private String MOMBJLXID;

    /**
     * 在制品形式
     */
    @ApiModelProperty(value = "在制品形式", required = true)
    private String MOMZZPXS;

    /**
     * 工序ID
     */
    @ApiModelProperty(value = "工序信息ID", required = true)
    private String MOMGXXXID;

    /**
     * 车间信息ID
     */
    @ApiModelProperty(value = "车间ID", required = true)
    private String MOMCJID;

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
     * 创建人
     */
    @ApiModelProperty(value = "创建人", required = false)
    private String MOMCREATEEDIT_CREATEDBY;

    @ApiModelProperty(value = "创建人(字符串格式)", required = false)
    private String MOMCREATEEDITCREATEDBY;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", required = false)
    private Date MOMCREATEEDIT_CREATEDON;

    @ApiModelProperty(value = "创建时间(字符串格式)", required = false)
    private String MOMCREATEEDITCREATEDON;

    /**
     * 修改人
     */
    @ApiModelProperty(value = "修改人", required = false)
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    @ApiModelProperty(value = "修改人(字符串格式)", required = false)
    private String MOMCREATEEDITLASTCHANGEDBY;


    /**
     * 修改时间
     */
    @ApiModelProperty(value = "修改时间", required = false)
    private Date MOMCREATEEDIT_LASTCHANGEDON;


    /**
     * 修改时间
     */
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

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMJCLE() {
        return MOMJCLE;
    }

    public void setMOMJCLE(String MOMJCLE) {
        this.MOMJCLE = MOMJCLE;
    }

    public String getMOMBJLXID() {
        return MOMBJLXID;
    }

    public void setMOMBJLXID(String MOMBJLXID) {
        this.MOMBJLXID = MOMBJLXID;
    }

    public String getMOMZZPXS() {
        return MOMZZPXS;
    }

    public void setMOMZZPXS(String MOMZZPXS) {
        this.MOMZZPXS = MOMZZPXS;
    }

    public String getMOMGXXXID() {
        return MOMGXXXID;
    }

    public void setMOMGXXXID(String MOMGXXXID) {
        this.MOMGXXXID = MOMGXXXID;
    }

    public String getMOMCJID() {
        return MOMCJID;
    }

    public void setMOMCJID(String MOMCJID) {
        this.MOMCJID = MOMCJID;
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

    public List<DgMomFgmWallthicknessMx> getDgMomWallthicknessMxList() {
        return dgMomWallthicknessMxList;
    }

    public void setDgMomWallthicknessMxList(List<DgMomFgmWallthicknessMx> dgMomWallthicknessMxList) {
        this.dgMomWallthicknessMxList = dgMomWallthicknessMxList;
    }

    public String getMOMFACTORYNAME() {
        return MOMFACTORYNAME;
    }

    public void setMOMFACTORYNAME(String MOMFACTORYNAME) {
        this.MOMFACTORYNAME = MOMFACTORYNAME;
    }

    public String getMOMPARTTYPE() {
        return MOMPARTTYPE;
    }

    public void setMOMPARTTYPE(String MOMPARTTYPE) {
        this.MOMPARTTYPE = MOMPARTTYPE;
    }

    public String getMOMCREATETIME() {
        return MOMCREATETIME;
    }

    public void setMOMCREATETIME(String MOMCREATETIME) {
        this.MOMCREATETIME = MOMCREATETIME;
    }

    public String getMOMPROCESSCODE() {
        return MOMPROCESSCODE;
    }

    public void setMOMPROCESSCODE(String MOMPROCESSCODE) {
        this.MOMPROCESSCODE = MOMPROCESSCODE;
    }

    public String getMOMPROCESSNAME() {
        return MOMPROCESSNAME;
    }

    public void setMOMPROCESSNAME(String MOMPROCESSNAME) {
        this.MOMPROCESSNAME = MOMPROCESSNAME;
    }

    public String getMOMCREATEEDITLASTCHANGEDON() {
        return MOMCREATEEDITLASTCHANGEDON;
    }

    public void setMOMCREATEEDITLASTCHANGEDON(String MOMCREATEEDITLASTCHANGEDON) {
        this.MOMCREATEEDITLASTCHANGEDON = MOMCREATEEDITLASTCHANGEDON;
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

    public String getMRBL() {
        return MRBL;
    }

    public void setMRBL(String MRBL) {
        this.MRBL = MRBL;
    }
}
