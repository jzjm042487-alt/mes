package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class QcReportDetail {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    private String ParentID;
    /**
     * 探伤质检报告ID
     */
    private String weldQcReportId;
    /**
     * 项目组名称
     */
    private String projectGroupName;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 检测结果
     */
    private String qcResult;

}
