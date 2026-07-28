package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

public class WeldQcTask {
    /**
     * 探伤任务id
     */
    private String id;
    /**
     * 焊缝明细id
     */
    private String welddetailid;
    /**
     * 是否合格
     */
    private String qualified;
    /**
     * 返修状态(0：未返修 1：已返修)
     */
    private String repairStatus;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getWelddetailid() {
        return welddetailid;
    }

    public void setWelddetailid(String welddetailid) {
        this.welddetailid = welddetailid;
    }

    public String getQualified() {
        return qualified;
    }

    public void setQualified(String qualified) {
        this.qualified = qualified;
    }

    public String getRepairStatus() {
        return repairStatus;
    }

    public void setRepairStatus(String repairStatus) {
        this.repairStatus = repairStatus;
    }
}
