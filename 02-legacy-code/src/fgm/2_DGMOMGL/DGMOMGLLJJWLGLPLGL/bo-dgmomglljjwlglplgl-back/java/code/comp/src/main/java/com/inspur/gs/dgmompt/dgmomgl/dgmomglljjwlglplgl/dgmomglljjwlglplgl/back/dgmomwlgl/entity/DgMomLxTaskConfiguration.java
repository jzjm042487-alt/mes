package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.Date;

/**
 * 任务配置
 */
@Data
public class DgMomLxTaskConfiguration {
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
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 数据所属车间
     */
    private String workshopid;
    /**
     *  创建人
     */
    private String momcreateedit_createdby;

    /**
     *  创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 版本
     */
    private Date version;
    /**
     *  修改人
     */
    private String momcreateedit_lastchangedby;

    /**
     *  修改时间
     */
    private Date momcreateedit_lastchangeddon;
    /**
     * 创建时间
     */
    private String createdon;
    /**
     * 最后修改时间
     */
    private String lastchangedon;
    /**
     * 工厂短名
     */
    private String momfactoryshortname;
}
