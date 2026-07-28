package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/9/1$
 * @see
 */
@Data
public class LayoutView {
    private String id;
    private String pid;//排料主表id
    /**
     * 工号(多个)
     */
    private String momjobnumber;
    /**
     * 部件图号(多个)
     */
    private String momcomponentdrawingno;
    /**
     * 材质
     */
    private String mommaterialquality;
    /**
     * 规格
     */
    private String momspecifications;
    /**
     * 原材料导入日期
     */
    private String momimporttime;
    /**
     * 导入人员
     */
    private String momimportworker;
    /**
     * 排料日期
     */
    private String momdischargetime;
    /**
     * 排料人员
     */
    private String momdischargeworker;
    /**
     * 定额重量
     */
    private String momratedlength;
    /**
     * 定额长度
     */
    private String momratedweight;
    /**
     * 导入重量
     */
    private String momimportweight;
    /**
     * 导入米数
     */
    private String momimportmeters;
    /**
     * 是否自动排料（0:自动 1:手动）
     */
    private String momdischargestatus;
    /**
     * 分页使用
     */
    private BigDecimal rn;
    /**
     * 部件计划id
     */
    private String momproductionorderid;
    /**
     * 排料记录表id
     */
    private String mompljlbid;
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
     * 材质
     */
    private String momby1;
    /**
     * 规格
     */
    private String momby2;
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
    private String momischarge;
    /**
     * 元件图地址
     */
    private String momelementdrawpath;

    /**
     * 是否工序拼接
     */
    private String isapprove;

    /**
     * 切法是否导入
     */
    private String momimportqf;

    /**
     * 是否结果导入
     */
    private String momimportjg;
    /**
     * 是否有三维参数（0：否 ，1：是）
     */
    private String has3DParameters;
    /**
     * 是否解析（0：否 ，1：是）
     */
    private String hasParse;
    /**
     * 导入类型(0:整体导入，1: 单材质规格导入)
     */
    private String importType;
}
