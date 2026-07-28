package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


import lombok.Data;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTask103VoDb {
    /**
     * 派工单ID
     */
    private String dispatchOrderId;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    private String processNo;
    private String momSsbjGuid;
    private String momLevelCode;


}
