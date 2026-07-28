package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

/**
 * 数控计划
 */
@Data
public class NcPlanVo {
    private String id;
    /**
     * 排班图号
     */
    private String pbth;
    /**
     * 设备类型
     */
    private String sblx;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 部件图号
     */
//    private String mompartdrawingnumber;
    private String ids;
    /**
     * 部件计划id
     */
    private String partorderplanid;
    /**
     * 排料记录组
     */
    private String pljl;
    /**
     * 厚度
     */
    private String momby3;
    /**
     * 下料尺寸
     */
    private String momby4;
    /**
     * 规格
     */
    private String momby5;
    /**
     * 是否选择立库  0:否  1:是
     */
    private String isStandaloneDb;
}
