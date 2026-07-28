package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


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
public class SyncSaveQcTaskDto {
    private String partOrderId;
    private String hasHydraulic;
    private String facStandardId;
    /**
     * 是否常规焊缝同步(非备料)
     */
    private Boolean isConventionalWeld = false;
    private Boolean fixedWelding = false;
    private List<QcTaskDto> qcTaskData;
}
