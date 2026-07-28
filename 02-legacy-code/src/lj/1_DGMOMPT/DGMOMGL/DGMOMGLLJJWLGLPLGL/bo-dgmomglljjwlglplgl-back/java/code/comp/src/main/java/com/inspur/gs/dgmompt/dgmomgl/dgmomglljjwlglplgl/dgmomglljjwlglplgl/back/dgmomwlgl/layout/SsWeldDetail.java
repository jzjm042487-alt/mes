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
public class SsWeldDetail {
    /**
     * 主键
     */
    private String id;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 数量
     */
    private Integer qty;
    /**
     * 管子类型(1:管子,2:扁钢)
     */
    private String pipeType;
    /**
     * 顺序号
     */
    private Integer serialNumber;
    /**
     * 长度
     */
    private Integer length;
    /**
     * 原始数量
     */
    private Integer originalNum;
    /**
     * 小屏拼法主表ID
     */
    private String smallScreenWeldId;

}
