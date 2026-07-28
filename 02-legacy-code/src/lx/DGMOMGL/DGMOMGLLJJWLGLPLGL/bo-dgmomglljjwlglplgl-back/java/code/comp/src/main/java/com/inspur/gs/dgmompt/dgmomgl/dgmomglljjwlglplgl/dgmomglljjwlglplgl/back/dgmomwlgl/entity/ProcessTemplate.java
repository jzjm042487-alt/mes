package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class ProcessTemplate {
    private String id;
    /**
     * 标准工序模板名称
     */
    private String momprocesstemplatename;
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
    private String workshopld;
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
     * 零件类别
     */
    private String momcomponentcategory;
    /**
     * 部件类别  id
     */
    private String mompartcategory;
    /**
     * 模板类型-0: 总装工序模板,1: 备料工序模板,2: 返修工序模板,
     */
    private String momtemplatetype;
    /**
     * 所属车间id
     */
    private String momfactoryid;

    private String momtype;
    private List<ProcessDetail> detailList;
}
