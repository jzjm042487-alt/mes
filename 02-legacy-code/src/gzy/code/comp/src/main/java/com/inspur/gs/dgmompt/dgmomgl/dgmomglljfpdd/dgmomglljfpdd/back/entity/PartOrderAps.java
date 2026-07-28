package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: PartOrder
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 17:00
 */
@Data
public class PartOrderAps {
    /**
     * 	派工单id
     */
    private String id;
    /**
     * 	工号
     */
    private String jobNumber;

    /**
     * 	部件图号
     */
    private String partsDrawingNumber;

    /**
     * 	部件名称
     */
    private String partsDrawingName;

    /**
     * 	排产任务号
     */
    private String apsNo;
    /**
     * 	排产时间
     */
    private String apsDate;
    /**
     * 	产线名称
     */
    private String lineName;

}
