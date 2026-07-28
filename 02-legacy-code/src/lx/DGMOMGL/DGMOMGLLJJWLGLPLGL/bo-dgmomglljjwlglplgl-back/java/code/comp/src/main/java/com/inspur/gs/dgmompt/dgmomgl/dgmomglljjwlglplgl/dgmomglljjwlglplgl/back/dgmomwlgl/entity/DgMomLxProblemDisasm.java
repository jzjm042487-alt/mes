package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.Date;

/**
 * 问题分解表
 */
@Data
public class DgMomLxProblemDisasm {
    /**
     * id
     */
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 外径
     */
    private String momoutsidediameter;
    /**
     * 壁厚
     */
    private String momwallthickness;
    /**
     * 原材料利用率
     */
    private String mommaterialrate;
    /**
     * 是否提交(0：否；1：是）
     */
    private String momsubmitstatus;
    /**
     * 是否计算(0：否；1：是）
     */
    private String momcalculatestatus;
    /**
     * 排料记录表id
     */
    private String mompljlbid;
    /**
     * 问题json
     */
    private String momproblemjson;
    /**
     * 结果json
     */
    private String momresultjson;
    /**
     * 问题编号
     */
    private String momproblemno;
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
     *
     */
    private String momcreateedit_createdby;

    /**
     *
     */
    private Date momcreateedit_createdon;
    /**
     * 是否导入(0：否；1：是）
     */
    private String momimportstatus;
    /**
     * 提交时间
     */
    private String momsubmittime;
    /**
     * 计算完成时间
     */
    private String momcalculatetime;

}
