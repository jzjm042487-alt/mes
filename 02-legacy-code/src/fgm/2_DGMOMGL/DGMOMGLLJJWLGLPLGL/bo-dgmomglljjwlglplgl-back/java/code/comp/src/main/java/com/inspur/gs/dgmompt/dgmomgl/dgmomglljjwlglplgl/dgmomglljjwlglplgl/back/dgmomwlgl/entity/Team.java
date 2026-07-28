package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

@Data
public class Team {
    private String id;
    /**
     * 班组编码
     */
    private String momteamcode;
    /**
     * 班组名称
     */
    private String momteamname;
    /**
     * 是否班组长-0: 否,1: 是,
     */
    private String momisteamleader;
}
