package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;


import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class DischargeRecord {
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
     * 数据所属车间
     */
    private String workshopld;
    /**
     * 工号(多个)
     */
    private String momjobnumber;
    /**
     * 部件图号(多个)
     */
    private String momcomponentdrawingno;
    /**
     * 部件订单id(多个)
     */
    private String momproductionorderid;
    /**
     * 排料人
     */
    private String momdischarger;
    /**
     * 原材料利用率
     */
    private String mommaterialrate;
    /**
     * 排料人id
     */
    private String momdischargerid;
    /**
     * 材质
     */
    private String mommaterialquality;
    private String momspecifications;
    /**
     * 材质
     */
    private String momby1;
    /**
     * 规格
     */
    private String momby2;
    /**
     * 是否确认（0,1）
     */
    private String momby3;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;

    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 原材料实际利用率（排料软件返回）
     */
    private String mompracticalmaterialrate;
    /**
     * 排料耗时
     */
    private BigDecimal momdischargingtime;
    /**
     * 是否生成生产订单(0:否，1: 是)
     */
    private String momisgenerateorder;
    /**
     * 是否生成订单分批(0:否，1: 是)
     */
    private String momisgenerateorderbatch;
    /**
     * 是否生成派工单(0:否，1: 是)
     */
    private String momisgeneratedispatchorder;
    /**
     * 排料数据
     */
    private String momdischargedata;
    /**
     * 是否可撤回(0:否，1: 是)
     */
    private String momwithdrawalstatus;
    private BigDecimal momnumber;
    private String partstypeid;
    /**
     * 部件名称
     */
    private String mompartsdrawingname;
    private String momstockdemand;
    private String momstocklength;
    private String ssbjid;
    private String mompljlbid;
    /**
     * 筒身编制排料图上传地址
     */
    private String mombarrelchartpath;
    /**
     * 排料图上传地址
     */
    private String momchartpath;
    /**
     * 是否导入排料图
     */
    private String momischartimported;
    /**
     * 是否筒身排料
     */
    private String momisdischarge;
    /**
     *元件图号导入地址
     */
    private String momelementdrawpath;
}
