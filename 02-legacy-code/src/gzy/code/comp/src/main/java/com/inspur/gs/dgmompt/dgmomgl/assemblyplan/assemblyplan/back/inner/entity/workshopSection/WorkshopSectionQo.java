package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.workshopSection;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: Hk
 * @projectName code
 * @Description TODO
 * @date 2023年12月28日 11:33
 */
@Data
public class WorkshopSectionQo {
    /**
     * 工段计划ID(多个传数组)
     */
    private List<String> ids;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 工段计划状态(0:未计划,1:已计划)
     */
    private String sectionStatus;

}
