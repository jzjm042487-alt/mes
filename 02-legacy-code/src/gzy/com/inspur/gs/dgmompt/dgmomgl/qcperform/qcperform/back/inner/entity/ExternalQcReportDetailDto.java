package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: QcDispatchDto
 * @projectName code
 * @Description 报工明细
 * @date 2023年10月27日 23:48
 */
@Data
public class ExternalQcReportDetailDto {
    /**
     * id(探伤任务ID)
     */
    private String id;
    /**
     * 是否合格(0:合格,1:不合格)
     */
    private String qualified;
}
