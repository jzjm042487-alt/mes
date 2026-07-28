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
public class QcPerformDocument {
    /**
     * id
     */
    private String id;
    /**
     * 附件(base64)
     */
    private String qcAttachment;
    /**
     * 质检任务ID
     */
    private String weldQcTaskid;
    /**
     * 用户名
     */
    private String userCode;
    private String checkTime;
}
