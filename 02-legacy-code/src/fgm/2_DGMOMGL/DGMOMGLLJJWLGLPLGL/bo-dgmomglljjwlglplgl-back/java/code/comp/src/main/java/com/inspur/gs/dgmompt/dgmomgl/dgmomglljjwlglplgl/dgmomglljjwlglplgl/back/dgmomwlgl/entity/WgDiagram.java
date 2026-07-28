package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 弯管简图
 */
@Data
public class WgDiagram {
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
    private String mombendname;
    /**
     * 简图编号
     */
    private String mombendcode;
    /**
     * 弯曲半径
     */
    private String mombendingradius;
    /**
     * 左侧直段长度
     */
    private BigDecimal momleftstrseclength;
    /**
     * 右侧直段长度
     */
    private BigDecimal momrightstrseclength;
    /**
     * 简图信息
     */
    private String momdrawfileup;
    /**
     * 简图图片
     */
    private String momimg;
    /**
     * 模板取值
     */
    private String momtemplatevalue;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
    private String momwgattachmentid;

}
