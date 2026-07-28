package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.vo;

import lombok.Data;

@Data
public class QueryVo {

    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    /**
     * 查询关键字
     */
    private String searchvalue;
    /**
     * 部件类型id
     */
    private String mompartid;
    /**
     * 部件名称
     */
    private String mompartname;
    /**
     * 工序名称
     */
    private String momprocessname;
    private String ids;
    private String materialTypeIds;
    private String parentId;
}
