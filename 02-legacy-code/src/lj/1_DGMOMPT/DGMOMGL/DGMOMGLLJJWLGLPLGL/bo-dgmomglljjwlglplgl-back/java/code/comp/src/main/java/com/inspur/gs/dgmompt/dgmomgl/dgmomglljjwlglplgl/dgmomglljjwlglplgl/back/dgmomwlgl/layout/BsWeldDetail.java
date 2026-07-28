package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.layout;

import lombok.Data;

/**
 * @author guozy
 * @title: SsWeldDetail
 * @projectName code
 * @Description 小屏拼法详情表
 * @date 2023年09月05日 11:17
 */
@Data
public class BsWeldDetail {
    /**
     * 主键
     */
    private String id;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 数量
     */
    private Integer qty;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 长度
     */
    private Integer length;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 顺序号
     */
    private Integer serialNumber;
    private Integer screenSerialNumber;
    /**
     * 小屏形式
     */
    private String smallScreenType;
    /**
     * 次大屏主表ID
     */
    private String bigScreenWeldId;
    /**
     * 类型(1:屏,2:扁钢)
     */
    private String screenType;
    private String productionStatus;
}
