package com.yuejun.springboot.lj.chamferPlan103.entity.dto;

import com.yuejun.springboot.mapper.PublicEntity;
import lombok.Data;

/**
 * @author LJ
 * @date 2025/9/24$
 * @see
 */
@Data
public class ChamferPlanDto extends PublicEntity {
    /**
     * 工作号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partNumber;
}
