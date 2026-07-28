package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.JobAndPart;

import java.util.List;

/**
 * @author LJ
 * @date 2023/9/28$
 * @see
 */
public class Month {


    private String LABEL;
    List<JobAndPart> jobAndParts;

    public List<JobAndPart> getJobAndParts() {
        return jobAndParts;
    }

    public void setJobAndParts(List<JobAndPart> jobAndParts) {
        this.jobAndParts = jobAndParts;
    }

    public String getLABEL() {
        return LABEL;
    }

    public void setLABEL(String LABEL) {
        this.LABEL = LABEL;
    }
}
