package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

/**
 * 焊接基础信息查询结果（中间层，用于映射SQL查询结果）
 */
public class WeldBaseInfoResult {
    /** 焊缝部位：PDRAWINGNAME + SDRAWINGNAME + WELDCODE */
    private String weldSeamPosition;
    /** 坡口形式 */
    private String grooveType;
    /** 母材1材质规格：BASEMETAL + BASEMETALTHICKNESS */
    private String baseMetal1Spec;
    /** 母材2材质规格：SONMETAL + SONMETALTHICKNESS */
    private String baseMetal2Spec;
    /** 焊接工艺 */
    private String momwps;
    /** 数据状态 */
    private String momdatastate;
    /** 材质名称 */
    private String mommaterialname;
    /** 牌号 */
    private String mommark;
    /** 检验编号 */
    private String mominspectioncode;
    /** 零、组件图号 */
    private String partAssemblyDrawNo;

    public String getWeldSeamPosition() {
        return weldSeamPosition;
    }
    public void setWeldSeamPosition(String weldSeamPosition) {
        this.weldSeamPosition = weldSeamPosition;
    }
    public String getGrooveType() {
        return grooveType;
    }
    public void setGrooveType(String grooveType) {
        this.grooveType = grooveType;
    }
    public String getBaseMetal1Spec() {
        return baseMetal1Spec;
    }
    public void setBaseMetal1Spec(String baseMetal1Spec) {
        this.baseMetal1Spec = baseMetal1Spec;
    }
    public String getBaseMetal2Spec() {
        return baseMetal2Spec;
    }
    public void setBaseMetal2Spec(String baseMetal2Spec) {
        this.baseMetal2Spec = baseMetal2Spec;
    }
    public String getMomwps() {
        return momwps;
    }
    public void setMomwps(String momwps) {
        this.momwps = momwps;
    }
    public String getMomdatastate() {
        return momdatastate;
    }
    public void setMomdatastate(String momdatastate) {
        this.momdatastate = momdatastate;
    }
    public String getMommaterialname() {
        return mommaterialname;
    }
    public void setMommaterialname(String mommaterialname) {
        this.mommaterialname = mommaterialname;
    }
    public String getMommark() {
        return mommark;
    }
    public void setMommark(String mommark) {
        this.mommark = mommark;
    }
    public String getMominspectioncode() {
        return mominspectioncode;
    }
    public void setMominspectioncode(String mominspectioncode) {
        this.mominspectioncode = mominspectioncode;
    }

    public String getPartAssemblyDrawNo() {
        return partAssemblyDrawNo;
    }

    public void setPartAssemblyDrawNo(String partAssemblyDrawNo) {
        this.partAssemblyDrawNo = partAssemblyDrawNo;
    }
}
