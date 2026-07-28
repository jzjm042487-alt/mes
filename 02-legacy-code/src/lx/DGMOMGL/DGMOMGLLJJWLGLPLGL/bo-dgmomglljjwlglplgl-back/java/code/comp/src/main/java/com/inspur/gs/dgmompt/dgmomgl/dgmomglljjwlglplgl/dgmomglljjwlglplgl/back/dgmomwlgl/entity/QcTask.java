package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

@Data
public class QcTask {
    /**
     *  工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partdrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 工序序号
     */
    private String processSerialNumber;
    /**
     * 质检表单名称
     */
    private String qcFormTemplateName;
    /**
     *  实物检查人员
     */
    private String physicalCheckUser;
    /**
     * 实物检查时间
     */
    private String physicalCheckTime;
}
