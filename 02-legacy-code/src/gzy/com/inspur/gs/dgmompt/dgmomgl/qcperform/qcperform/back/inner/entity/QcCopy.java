package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.util.List;

/**
 *
 *
 * @author guozy
 * @date 2023年10月27日 23:48
 */
@Data
public class QcCopy {
    /**
     * 质检任务ids
     */
    private List<String> weldQcTaskIds;
    /**
     * 数量
     */
    private Integer count;
}
