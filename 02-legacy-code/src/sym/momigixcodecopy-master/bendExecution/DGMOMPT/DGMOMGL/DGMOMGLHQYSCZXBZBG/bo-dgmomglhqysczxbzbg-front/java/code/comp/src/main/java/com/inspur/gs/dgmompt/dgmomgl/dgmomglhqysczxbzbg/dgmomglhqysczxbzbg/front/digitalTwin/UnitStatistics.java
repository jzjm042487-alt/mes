package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.digitalTwin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: UnitFinish
 * @projectName code
 * @Description TODO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UnitStatistics {

    /**
     * 工作站（长管1线、长管2线、短管线、大管线）
     */
    private String line_id;

    /**
     * 当前月份
     */
    private String yearmonth;

    /**
     * 部件计划量
     */
    private Integer plan;

    /**
     * 部件完成量
     */
    private Integer real;

    /**
     * 累计部件订单量
     */
    private Integer output;

}
