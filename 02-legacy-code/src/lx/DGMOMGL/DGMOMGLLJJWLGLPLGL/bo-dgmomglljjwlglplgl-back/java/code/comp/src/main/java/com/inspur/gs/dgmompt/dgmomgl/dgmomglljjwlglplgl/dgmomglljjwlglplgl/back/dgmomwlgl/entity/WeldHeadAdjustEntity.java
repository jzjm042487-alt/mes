package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 固定焊头数调整查询结果实体类（对应DGMOMPTDGMOMGLLXGPZPHFJL表）
 *
 * @author System
 * @date 2026/5/19
 */
@Data
public class WeldHeadAdjustEntity {

    /**
     * 部件订单计划ID
     */
    private String mompartorderplanid;

    /**
     * 工号
     */
    private String momjobnumber;

    /**
     * 部件图号
     */
    private String mompartdrawingno;

    /**
     * 部件名称
     */
    private String mompartdrawingname;

    /**
     * 零件图号
     */
    private String momcomponentdrawingno;

    /**
     * 孔数量
     */
    private BigDecimal momholecount;

    /**
     * 位置
     */
    private String location;

    /**
     * 对接焊缝数量
     */
    private BigDecimal totalbuttwelds;

    /**
     * 创建时间
     */
    private Date momcreateeditcreatedon;
}
