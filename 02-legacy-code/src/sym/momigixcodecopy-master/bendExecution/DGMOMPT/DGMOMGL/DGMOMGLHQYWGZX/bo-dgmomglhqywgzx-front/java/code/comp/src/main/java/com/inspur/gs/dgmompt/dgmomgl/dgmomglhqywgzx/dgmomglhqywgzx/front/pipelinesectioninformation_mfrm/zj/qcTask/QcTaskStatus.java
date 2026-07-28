package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.qcTask;

/**
 * @author guozy
 * @date 2023年10月28日 11:27
 */
public enum QcTaskStatus {
    DBJ("0","待报检"),
    YBJ("1","已报检"),
    YPG("2","已派工"),
    LRWG("3","录入已完工"),
    PPWG("4","评片已完工");
    public final String status;
    public final String desc;
    QcTaskStatus(String status, String desc) {
        this.status = status;
        this.desc = desc;
    }
}
