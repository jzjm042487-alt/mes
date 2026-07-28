package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

/**
 * 零件
 */
public class Component {
    /**
     * 零件id
     */
    private String id;
    /**
     * 零件图号
     */
    private String drawing;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 直径
     */
    private String diameter;
    /**
     * 壁厚
     */
    private String wallthick;
    /**
     * 零件名称
     */
    private String compname;
    /**
     * 部件计划id
     */
    private String partplanid;
    private String plmname;
    /**
     * 上级bomid
     */
    private String mompbomid;
    /**
     * 长度
     */
    private String len;
    /**
     * 记录序号
     */
    private String jlxh;
    /**
     * 规格
     */
    private String mommrlspec;
    private String compcode;
    private String ssbjguid;
    private String ljlb;
    private String gysl;
    /**
     * 编制状态
     *
     */
    private String momcompilationstatus;
    /**
     * 节距
     */
    private String momsectiondistance;


    public String getCompname() {
        return compname;
    }

    public void setCompname(String compname) {
        this.compname = compname;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDrawing() {
        return drawing;
    }

    public void setDrawing(String drawing) {
        this.drawing = drawing;
    }

    public String getMrl() {
        return mrl;
    }

    public void setMrl(String mrl) {
        this.mrl = mrl;
    }

    public String getDiameter() {
        return diameter;
    }

    public void setDiameter(String diameter) {
        this.diameter = diameter;
    }

    public String getWallthick() {
        return wallthick;
    }

    public void setWallthick(String wallthick) {
        this.wallthick = wallthick;
    }

    public String getPartplanid() {
        return partplanid;
    }

    public void setPartplanid(String partplanid) {
        this.partplanid = partplanid;
    }

    public String getPlmname() {
        return plmname;
    }

    public void setPlmname(String plmname) {
        this.plmname = plmname;
    }

    public String getMompbomid() {
        return mompbomid;
    }

    public void setMompbomid(String mompbomid) {
        this.mompbomid = mompbomid;
    }

    public String getLen() {
        return len;
    }

    public void setLen(String len) {
        this.len = len;
    }

    public String getJlxh() {
        return jlxh;
    }

    public void setJlxh(String jlxh) {
        this.jlxh = jlxh;
    }

    public String getMommrlspec() {
        return mommrlspec;
    }

    public void setMommrlspec(String mommrlspec) {
        this.mommrlspec = mommrlspec;
    }

    public String getCompcode() {
        return compcode;
    }

    public void setCompcode(String compcode) {
        this.compcode = compcode;
    }

    public String getSsbjguid() {
        return ssbjguid;
    }

    public void setSsbjguid(String ssbjguid) {
        this.ssbjguid = ssbjguid;
    }

    public String getLjlb() {
        return ljlb;
    }

    public void setLjlb(String ljlb) {
        this.ljlb = ljlb;
    }

    public String getGysl() {
        return gysl;
    }

    public void setGysl(String gysl) {
        this.gysl = gysl;
    }

    public String getMomcompilationstatus() {
        return momcompilationstatus;
    }

    public void setMomcompilationstatus(String momcompilationstatus) {
        this.momcompilationstatus = momcompilationstatus;
    }

    public String getMomsectiondistance() {
        return momsectiondistance;
    }

    public void setMomsectiondistance(String momsectiondistance) {
        this.momsectiondistance = momsectiondistance;
    }
}
