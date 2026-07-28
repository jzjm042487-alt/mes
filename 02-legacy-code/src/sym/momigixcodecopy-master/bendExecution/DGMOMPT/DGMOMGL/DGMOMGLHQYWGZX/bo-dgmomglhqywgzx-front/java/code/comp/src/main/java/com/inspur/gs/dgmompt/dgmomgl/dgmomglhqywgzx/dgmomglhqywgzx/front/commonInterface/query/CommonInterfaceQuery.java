package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.query;

import lombok.Data;

/**
 * @Author sym
 * @name CommonInterfaceQuery
 * @title null.java
 * @Date 2024:12:25 11:27:59
 **/
@Data
public class CommonInterfaceQuery {
    //报工人名称
    private String momCollaborator;
    //报工人ID
    private String momCollaboratorId;
    //车间ID
    private String cjId;
    //当前登录人ID
    private String momLoginPersonId;
    //当前登录人名称
    private String momLoginPerson;
    //班组ID
    private String MomTeamGroupIds;
    //班组名称
    private String MomTeamGroupNames;

}
