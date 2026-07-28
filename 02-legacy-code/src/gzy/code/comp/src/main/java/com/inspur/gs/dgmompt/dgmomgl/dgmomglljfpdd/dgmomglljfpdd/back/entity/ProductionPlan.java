package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.Association;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductionPlan {
    /**
     * 零件所属工号
     */
    private String jobnumber;
    private String partplanorderid;
    /**
     * 项目
     */
    private String projectName;
    /**
     * 零件类别
     */
    private String ljlb;
    /**
     * gybz 工艺备注
     */
    private String gybz;
    /**
     * 部件图号
     */
    private String partsdrawingnumber;
    /**
     * 原材料材质
     */
    private String mommaterialquality;
    /**
     * 原材料外径
     */
    private String diameter;
    /**
     * 原材料壁厚
     */
    private String wallthick;
    /**
     * 原材料长度
     */
    private String momlength;
    /**
     * 原材料数量
     */
    private String momnumber;
    /**
     * 切法id
     */
    @Association
    private String cuttingwayid;
    /**
     * 管段
     */
    private String mompipesection;
    /**
     * 余量
     */
    private String momstockdemand;
    /**
     * 余料
     */
    private String momstocklength;
    /**
     * 零件订单分批id
     */
    private String batchcomponentorderid;
    /**
     * 零件图号
     */
    private String componentdrawingnumber;
    /**
     * 零件长度
     */
    private String len;
    /**
     * 派工数量
     */
    private BigDecimal dispatchnumber;
    /**
     * 产线
     */
    private String productionlineid;
    /**
     * 计划时间
     */
    private String plandate;
    /**
     * 班次
     */
    private String momclassesname;
    /**
     * 分组号
     */
    private String groupno;
    /**
     * 顺序号
     */
    private String sequenceno;
    /**
     * 派工单明细id
     */
    private String id;
    /**
     * 工序名称
     */
    private String processname;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 规格
     */
    private String plmguige;
    /**
     * 工序序号
     */
    private String processserialnumber;
    /**
     * 产线名称
     */
    private String momlinename;
    /**
     * 是否为原料
     */
    private String rawmaterial;
    /**
     * 弯管数量
     */
    private String bendNumber;
    /**
     * 弯管半径
     */
    private String bendRadius;
    /**
     * 是否接长
     */
    private String isExtended;
}
