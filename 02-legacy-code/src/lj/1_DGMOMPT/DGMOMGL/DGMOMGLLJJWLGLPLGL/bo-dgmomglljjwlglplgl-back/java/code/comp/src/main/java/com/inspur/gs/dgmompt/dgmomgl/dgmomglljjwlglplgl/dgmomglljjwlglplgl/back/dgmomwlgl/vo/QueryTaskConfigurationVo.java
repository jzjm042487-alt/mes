package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

@Data
public class QueryTaskConfigurationVo {
    private String id;
    /**
     * 班组id
     */
    private String momteamid;
    /**
     * 班组名称
     */
    private String momteamname;
    /**
     * 工序关键字
     */
    private String momprocedurekeyword;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private String ids;
    /**
     * 工厂短名
     */
    private String momfactoryshortname;
    /**
     * 数据所属车间
     */
    private String workshopid;
}
