package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

@Data
public class GspUser {
    /**
     * 班组与用户关联id
     */
    private String id;
    /**
     * 姓名
     */
    private String name_chs;
    /**
     * 班组名称
     */
    private String momteamname;
    /**
     * 班组id
     */
    private String momteamid;
    /**
     * 用户id
     */
    private String userid;
    /**
     * 用户编码
     */
    private String code;
    /**
     * 是否班组长-0: 否,1: 是,
     */
    private String momisteamleader;
    /**
     * 是否作业长-0: 否,1: 是,
     */
    private String momisforman;
}
