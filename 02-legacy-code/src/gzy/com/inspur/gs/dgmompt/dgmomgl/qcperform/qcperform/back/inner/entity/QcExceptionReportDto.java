package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: QcDispatchDto
 * @projectName code
 * @date 2023年10月27日 23:48
 */
@Data
public class QcExceptionReportDto {
    /**
     * id(探伤质检任务ID、普通质检任务ID)
     */
    private String id;
    /**
     * 异常信息
     */
    private String exceptionInfo;
}
