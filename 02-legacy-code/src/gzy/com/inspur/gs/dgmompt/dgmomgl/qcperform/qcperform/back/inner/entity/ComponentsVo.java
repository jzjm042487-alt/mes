package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

/**
 * 零件信息
 *
 * @author guozy
 */
@Data
public class ComponentsVo {
    /**
     * jobNumber:工号
     */
    private String jobNumber;
    /**
     * partsDrawingNumber:部件图号
     */
    private String partsDrawingNumber;
    /**
     * componentDrawingNumber:零件图号
     */
    private String componentDrawingNumber;
    /**
     * 流程号
     */
    private String seqNo;

}
