package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: WeldSliceBit
 * @projectName code
 * @Description TODO
 * @date 2023年10月29日 15:21
 */
@Data
public class FlawDetectReportLog {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 质检任务ID
     */
    private String weldQcTaskId;
    /**
     * 批次号
     */
    private String batchNo;

}
