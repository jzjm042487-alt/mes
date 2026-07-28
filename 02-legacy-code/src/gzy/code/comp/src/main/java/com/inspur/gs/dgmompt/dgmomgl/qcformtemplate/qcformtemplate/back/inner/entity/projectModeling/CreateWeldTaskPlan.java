package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @date 2023年10月28日 10:55
 */
@Data
public class CreateWeldTaskPlan {
    /**
     * 焊缝明细ID
     */
    private String weldDetailId;
    private String dispatchOrderId;
    /**
     * 104探伤比例信息列表
     */
    private List<CreateWeldTask> weldTasks;
}
