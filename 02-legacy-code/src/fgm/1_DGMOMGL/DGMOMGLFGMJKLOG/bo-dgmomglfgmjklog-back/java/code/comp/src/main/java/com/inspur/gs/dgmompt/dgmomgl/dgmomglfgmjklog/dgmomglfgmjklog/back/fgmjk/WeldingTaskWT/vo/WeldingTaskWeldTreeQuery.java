package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.vo;

/**
 * 按部件ID查询焊缝父子结构入参
 */
public class WeldingTaskWeldTreeQuery {

    /**
     * 部件订单ID
     */
    private String PARTORDERID;

    /**
     * 零件图号（可选，模糊匹配）
     */
    private String PDRAWINGNUMBER;

    /**
     * 焊缝类型名称（指定焊缝类型查询时必填，对应 DGMOMPTWELDQCTASK.WELDTYPENAME）
     */
    private String WELDTYPENAME;

    public String getPARTORDERID() {
        return PARTORDERID;
    }

    public void setPARTORDERID(String PARTORDERID) {
        this.PARTORDERID = PARTORDERID;
    }

    public String getPDRAWINGNUMBER() {
        return PDRAWINGNUMBER;
    }

    public void setPDRAWINGNUMBER(String PDRAWINGNUMBER) {
        this.PDRAWINGNUMBER = PDRAWINGNUMBER;
    }

    public String getWELDTYPENAME() {
        return WELDTYPENAME;
    }

    public void setWELDTYPENAME(String WELDTYPENAME) {
        this.WELDTYPENAME = WELDTYPENAME;
    }
}
