package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.Date;

/**
 * 焊接简图
 */
@Data
public class WeldingDiagram {
    /**
     * id
     */
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     *  创建人
     */
    private String momcreateedit_createdby;

    /**
     *  创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 简图名称
     */
    private String diagramname;
    /**
     * 简图编号
     */
    private String diagramcode;
    /**
     * 简图信息
     */
    private String diagramfileup;
    /**
     * 简图图片
     */
    private String diagramfileimg;
    /**
     * 是否传值
     */
    private String momisendval;
    /**
     * 模板取值
     */
    private String momtemplatevalue;

}
