package com.yuejun.springboot.fgmjk.WallThickness;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;


@ApiModel(description = "壁厚检测明细实体")
public class DgMomFgmWallthicknessMx {


    /**
     * 创建时间（临时字段）
     */
    @ApiModelProperty(value = "创建时间（临时字段）", required = false)
    private String MOMCREATETIME;

    /**
     * 检测上限
     */
    @ApiModelProperty(value = "检测上限", required = false)
    private String JCSX;
    /**
     * 检测下限
     */
    @ApiModelProperty(value = "检测下限", required = false)
    private String JCXX;
    /**
     * 补偿值
     */
    @ApiModelProperty(value = "补偿值", required = false)
    private String BCZ;
    /**
     * 工号
     */
    @ApiModelProperty(value = "工号", required = false)
    private String MOMJOBNUMBER;
    /**
     * 部件号
     */
    @ApiModelProperty(value = "部件号", required = false)
    private String MOMPARTSDRAWINGNUMBER;


    /**
     * 主键
     */
    @ApiModelProperty(value = "主键ID(新增时自动生成)", required = false)
    private String ID;

    /**
     * 材质
     */
    @ApiModelProperty(value = "材质", required = true)
    private String MOMMOMMATERIAL;

    /**
     * 外径
     */
    @ApiModelProperty(value = "外径", required = true)
    private String MOMWJ;

    /**
     * 壁厚
     */
    @ApiModelProperty(value = "壁厚", required = true)
    private String MOMBH;

    /**
     * 规格
     */
    @ApiModelProperty(value = "规格", required = true)
    private String MOMGG;

    /**
     * 抽检比例
     */
    @ApiModelProperty(value = "抽检比例", required = false)
    private String MOMCJBL;

    /**
     * 抽检根数
     */
    @ApiModelProperty(value = "抽检根数", required = false)
    private String MOMCJGS;

    /**
     * 上级对象主键
     */
    @ApiModelProperty(value = "上级对象主键(关联主表ID)", required = false)
    private String PARENTID;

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

    /**
     *
     */
    @ApiModelProperty(value = "创建时间", required = false)
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     *
     */
    @ApiModelProperty(value = "修改人", required = false)
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     *
     */
    @ApiModelProperty(value = "修改时间", required = false)
    private Date MOMCREATEEDIT_LASTCHANGEDON;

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

    public String getMOMMOMMATERIAL() {
        return MOMMOMMATERIAL;
    }

    public void setMOMMOMMATERIAL(String MOMMOMMATERIAL) {
        this.MOMMOMMATERIAL = MOMMOMMATERIAL;
    }

    public String getMOMWJ() {
        return MOMWJ;
    }

    public void setMOMWJ(String MOMWJ) {
        this.MOMWJ = MOMWJ;
    }

    public String getMOMBH() {
        return MOMBH;
    }

    public void setMOMBH(String MOMBH) {
        this.MOMBH = MOMBH;
    }

    public String getMOMGG() {
        return MOMGG;
    }

    public void setMOMGG(String MOMGG) {
        this.MOMGG = MOMGG;
    }

    public String getMOMCJBL() {
        return MOMCJBL;
    }

    public void setMOMCJBL(String MOMCJBL) {
        this.MOMCJBL = MOMCJBL;
    }

    public String getMOMCJGS() {
        return MOMCJGS;
    }

    public void setMOMCJGS(String MOMCJGS) {
        this.MOMCJGS = MOMCJGS;
    }

    public String getPARENTID() {
        return PARENTID;
    }

    public void setPARENTID(String PARENTID) {
        this.PARENTID = PARENTID;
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

    public String getMOMCREATETIME() {
        return MOMCREATETIME;
    }

    public void setMOMCREATETIME(String MOMCREATETIME) {
        this.MOMCREATETIME = MOMCREATETIME;
    }

    public String getJCSX() {
        return JCSX;
    }

    public void setJCSX(String JCSX) {
        this.JCSX = JCSX;
    }

    public String getJCXX() {
        return JCXX;
    }

    public void setJCXX(String JCXX) {
        this.JCXX = JCXX;
    }

    public String getBCZ() {
        return BCZ;
    }

    public void setBCZ(String BCZ) {
        this.BCZ = BCZ;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPARTSDRAWINGNUMBER() {
        return MOMPARTSDRAWINGNUMBER;
    }

    public void setMOMPARTSDRAWINGNUMBER(String MOMPARTSDRAWINGNUMBER) {
        this.MOMPARTSDRAWINGNUMBER = MOMPARTSDRAWINGNUMBER;
    }
}
