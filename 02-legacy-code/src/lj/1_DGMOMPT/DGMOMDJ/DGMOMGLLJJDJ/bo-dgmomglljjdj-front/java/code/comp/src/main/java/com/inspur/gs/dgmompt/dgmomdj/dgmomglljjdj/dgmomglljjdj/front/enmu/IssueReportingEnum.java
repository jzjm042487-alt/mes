package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.enmu;

public enum IssueReportingEnum {
    DGMOMGLLJWTSB("com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.back.DGMOMGLLJWTSB"),
    DGMOMGLLJDJZBJCSJ("com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.back.DGMOMGLLJDJZBJCSJ"),
    DGMOMGLLJDJGD("com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.back.DGMOMGLLJDJGD"),
    DGMOMGLLJDJGDMX("com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.back.DGMOMGLLJDJGDMX"),
    DGMOMGLLJDJGDFJB("com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.back.DGMOMGLLJDJGDFJB");
    private final String value;

    IssueReportingEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
