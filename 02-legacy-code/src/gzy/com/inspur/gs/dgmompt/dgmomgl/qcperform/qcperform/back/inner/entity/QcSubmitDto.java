package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: QcDispatchDto
 * @projectName code
 * @Description TODO
 * @date 2023年10月27日 23:48
 */
@Data
public class QcSubmitDto {
    /**
     * id(探伤质检任务ID)
     */
    private String id;
    /**
     * 指导书id
     */
    private String guidingId;
    /**
     * 表面状态
     */
    private String surfaceCondition;
    /**
     * 坡口形式id
     */
    private String bevelForm;

}
