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
public class WeldSliceDefaultDto {
    /**
     * 焊缝探伤任务ID
     */
    private String weldQcTaskId;
    /**
     * 焊缝长度
     */
    private Integer weldLength;
}
