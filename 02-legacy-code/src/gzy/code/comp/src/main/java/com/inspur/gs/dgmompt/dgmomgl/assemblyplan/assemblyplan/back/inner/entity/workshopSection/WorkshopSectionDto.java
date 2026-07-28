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
public class WorkshopSectionDto {
    /**
     * 工段计划id
     */
    private String id;
    /**
     * 工段计划详情
     */
    private List<WorkshopSectionEditDto> workshopSectionDetail;
}
