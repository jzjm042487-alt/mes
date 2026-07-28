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
public class QcCheckInDtoOther {
    /**
     * id(探伤质检任务ID)
     */
    private String id;
    /**
     * 是否合格(0:合格,1:不合格)
     */
    private String qualified;
}
