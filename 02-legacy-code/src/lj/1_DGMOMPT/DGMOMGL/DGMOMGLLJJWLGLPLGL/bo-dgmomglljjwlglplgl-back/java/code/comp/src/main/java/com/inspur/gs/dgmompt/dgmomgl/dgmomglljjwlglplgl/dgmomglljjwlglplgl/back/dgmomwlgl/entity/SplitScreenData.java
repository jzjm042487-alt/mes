package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class SplitScreenData {
    private String id;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 壁厚
     */
    private String momwallthickness;
    /**
     * 外径
     */
    private String momdiameter;
    /**
     * 根数
     */
    private BigDecimal momrootnumber;
    /**
     * 拼屏形式
     */
    private String momsplicingscreenform;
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
     * 创建人
     */
    private String momcreateedit_createdby;
    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 版本
     */
    private Date version;
    /**
     * 节距上限
     */
    private BigDecimal pitchupperlimit;
    /**
     * 节距下限
     */
    private BigDecimal pitchlowerlimit;
}
