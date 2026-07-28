package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

/**
 * 固定焊头数调整请求参数
 *
 * @author System
 * @date 2026/5/19
 */
@Data
public class FixedWeldHeadAdjustVo {

    /**
     * 工号
     */
    private String momJobNumber;

    /**
     * 部件图号
     */
    private String momPartDrawingNo;

    /**
     * 部件名称
     */
    private String momPartDrawingName;

    /**
     * 零件图号
     */
    private String momComponentDrawingNo;

    /**
     * 当前页码（从1开始）
     */
    private Integer currentPage;

    /**
     * 每页条数
     */
    private Integer pageSize;
}
