package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.Bom;

/**
 * 一体化表（DGMOMPTMOMDGFGMPLMGYK）文件号模糊搜索返回行
 */
public class YthFileNumberFuzzyItem {

    private String ID;
    /** 一体化文件号，对应 CARDNAMEHZ */
    private String MOMFILENUMBERS;
    /** 统一后的部件信息字段（如 SSBJGUID 或 SSBJDH-SSBJBB） */
    private String BJINFO;
    /** 统一后的图号字段（如 LJTH 或 SPAREDRAWINGNUMBER） */
    private String DRAWING;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMFILENUMBERS() {
        return MOMFILENUMBERS;
    }

    public void setMOMFILENUMBERS(String MOMFILENUMBERS) {
        this.MOMFILENUMBERS = MOMFILENUMBERS;
    }

    public String getBJINFO() {
        return BJINFO;
    }

    public void setBJINFO(String BJINFO) {
        this.BJINFO = BJINFO;
    }

    public String getDRAWING() {
        return DRAWING;
    }

    public void setDRAWING(String DRAWING) {
        this.DRAWING = DRAWING;
    }
}
