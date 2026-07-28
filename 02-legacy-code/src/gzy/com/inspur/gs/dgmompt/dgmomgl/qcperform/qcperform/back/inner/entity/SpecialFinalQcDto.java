package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.util.List;

/**
 * 完工特殊检查dto
 *
 * @author guozy
 * @date 2023年10月27日 23:48
 */
@Data
public class SpecialFinalQcDto {
    /**
     * 质检任务ids
     */
    private List<String> weldQcTaskIds;

    /**
     * 检查详情
     */
    private List<SpecialFinalQcValueDto> specialFinalQcValues;
}
