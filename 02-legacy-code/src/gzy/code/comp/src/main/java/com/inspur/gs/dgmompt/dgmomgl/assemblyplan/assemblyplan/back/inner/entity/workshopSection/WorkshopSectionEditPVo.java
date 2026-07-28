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
public class WorkshopSectionEditPVo {
    /**
     * 工段计划ID
     */
    private String id;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 右侧编辑列表
     */
    private List<WorkshopSectionEditVo> workshopSectionEditVos;
}
