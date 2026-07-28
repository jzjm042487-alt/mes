package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class QcWeldPipeTaskData {
    /**
     * 分页参数
     */
    private Pagination pagination;
    /**
     * 管圈探伤列表
     */
    private List<QcWeldPipeTask> qcWeldPipeTasks;
}
