package com.yuejun.springboot.lj.vo;

import com.yuejun.springboot.lj.entity.TeamPlanData;

/**
 * @author LJ
 * @date 2023/10/18$
 * @see
 */
public class QueryVo {
    private TeamPlanData teamPlanData;
    private String id;//在制品id

    public TeamPlanData getTeamPlanData() {
        return teamPlanData;
    }

    public void setTeamPlanData(TeamPlanData teamPlanData) {
        this.teamPlanData = teamPlanData;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
