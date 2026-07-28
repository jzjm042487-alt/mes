package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @date 2023年11月13日 19:27
 */
@Data
public class TeamVo {
    /**
     * 班组-小组ID
     */
    private String teamId;
    /**
     * 班组ID
     */
    private String teamClassesId;
    /**
     * 班组名称
     */
    private String teamName;
}
