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
public class WeldSliceDto {
    /**
     * 焊缝探伤任务ID
     */
    private String weldQcTaskId;
    /**
     * 焊缝长度
     */
    private Integer weldLength;
    /**
     * 切片尺寸
     */
    private Integer weldSliceBitCount;
    /**
     * 焊缝切片类型：1：纵缝; 2：环缝
     */
    private Integer weldSeamType;
}
