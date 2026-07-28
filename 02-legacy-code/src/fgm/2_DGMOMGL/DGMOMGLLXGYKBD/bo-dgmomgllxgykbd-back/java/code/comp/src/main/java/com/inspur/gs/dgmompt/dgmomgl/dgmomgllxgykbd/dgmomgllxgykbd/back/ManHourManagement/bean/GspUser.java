package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.bean;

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
}
