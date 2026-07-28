package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/12/18$
 * @see
 */
public class ReportWorkData {
    private String teamId;//班组id
    private String userId;//用户id
    private BigDecimal momNumber;//报工数
    private String compProportion;//占比

    public String getTeamId() {
        return teamId;
    }
    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public BigDecimal getMomNumber() {
        return momNumber;
    }

    public void setMomNumber(BigDecimal momNumber) {
        this.momNumber = momNumber;
    }

    public String getCompProportion() {
        return compProportion;
    }

    public void setCompProportion(String compProportion) {
        this.compProportion = compProportion;
    }
}
