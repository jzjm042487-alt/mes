package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author guozy
 * @title: QcDispatchDto
 * @projectName code
 * @Description TODO
 * @date 2023年10月27日 23:48
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QcDispatchDto {
    /**
     * id
     */
    private String id;
    /**
     * 指定的派工人
     */
    private String dispatchWorker;
    /**
     * 指定的执行时间
     */
    private Date dispatchTime;
}
