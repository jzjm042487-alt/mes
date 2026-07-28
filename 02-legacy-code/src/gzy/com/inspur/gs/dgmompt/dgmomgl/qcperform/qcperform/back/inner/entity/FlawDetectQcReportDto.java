package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: QcDispatchDto
 * @projectName code
 * @Description TODO
 * @date 2023年10月27日 23:48
 */
@Data
public class FlawDetectQcReportDto {
    /**
     * ids(非常规探伤质检任务ID)
     */
    private List<String> ids;
    /**
     * 报工人Id(多个用逗号隔开)
     */
    private List<String> reportWorkerIds;
    /**
     * 数据默认值ID
     */
    private String qdtDefaultId;
    /**
     * 批次号
     */
    private List<String> batchNo;
    /**
     * 是否合格(0:合格,1:不合格)
     */
    private String qualified;
    /**
     * 录入的质检内容集合
     */
    private List<QcTypeInResult> qcTypeInResults;
}
