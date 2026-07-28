package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 管屏装配焊缝记录
 */
@Data
public class AssemblyWeldingRecord {
    private String id;
    /**
     * 部件计划id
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
     * 自动焊ID
     */
    private String momzdhid;
    /**
     * 焊缝数量
     */
    private BigDecimal momweldcount;
    /**
     * 焊缝米数
     */
    private BigDecimal momweldlength;
    /**
     * 挖孔数
     */
    private BigDecimal momholecount;
    /**
     * 车间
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
     * 总对接焊口数
     */
    private BigDecimal totalbuttwelds;
    /**
     * 位置 0：左 1：中 2：右
     */
    private String location;
    private BigDecimal buttjoinnum;
}
