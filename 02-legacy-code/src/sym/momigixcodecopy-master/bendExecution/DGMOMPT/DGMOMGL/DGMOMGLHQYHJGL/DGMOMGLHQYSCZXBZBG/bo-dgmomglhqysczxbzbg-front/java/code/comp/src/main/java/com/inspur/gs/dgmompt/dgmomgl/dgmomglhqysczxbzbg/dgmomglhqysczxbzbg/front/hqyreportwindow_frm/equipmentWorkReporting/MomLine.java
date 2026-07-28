package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting;

public class MomLine {


    /**
     * 产线ID
     */
    private String lineid;

    /**
     * 产线状态
     */
    private String linestate;

    /**
     * 产线变更操作人
     */
    private String lineupdateuser;

    /**
     * 产线变更操作人时间（yyyy-MM-dd HH:mm:ss）
     */
    private String lineupdatetime;



    public String getLineid() {
        return lineid;
    }

    public void setLineid(String lineid) {
        this.lineid = lineid;
    }

    public String getLinestate() {
        return linestate;
    }

    public void setLinestate(String linestate) {
        this.linestate = linestate;
    }

    public String getLineupdateuser() {
        return lineupdateuser;
    }

    public void setLineupdateuser(String lineupdateuser) {
        this.lineupdateuser = lineupdateuser;
    }

    public String getLineupdatetime() {
        return lineupdatetime;
    }

    public void setLineupdatetime(String lineupdatetime) {
        this.lineupdatetime = lineupdatetime;
    }

    @Override
    public String toString() {
        return "MomLine{" +
                "lineid='" + lineid + '\'' +
                ", linestate='" + linestate + '\'' +
                ", lineupdateuser='" + lineupdateuser + '\'' +
                ", lineupdatetime='" + lineupdatetime + '\'' +
                '}';
    }
}
