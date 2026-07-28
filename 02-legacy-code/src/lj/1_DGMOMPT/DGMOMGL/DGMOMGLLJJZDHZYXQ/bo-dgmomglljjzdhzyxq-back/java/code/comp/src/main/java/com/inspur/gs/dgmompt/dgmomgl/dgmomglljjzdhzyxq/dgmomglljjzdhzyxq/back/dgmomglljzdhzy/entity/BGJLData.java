package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.entity;

import java.util.List;

/**
 * @author LJ
 * @date 2023/12/7$
 * @see
 */
public class BGJLData {
    private String SPELLING;//拼法
    List<BGJLDetailData> bgjlDetailData;

    public String getSPELLING() {
        return SPELLING;
    }

    public void setSPELLING(String SPELLING) {
        this.SPELLING = SPELLING;
    }

    public List<BGJLDetailData> getBgjlDetailData() {
        return bgjlDetailData;
    }

    public void setBgjlDetailData(List<BGJLDetailData> bgjlDetailData) {
        this.bgjlDetailData = bgjlDetailData;
    }
}
