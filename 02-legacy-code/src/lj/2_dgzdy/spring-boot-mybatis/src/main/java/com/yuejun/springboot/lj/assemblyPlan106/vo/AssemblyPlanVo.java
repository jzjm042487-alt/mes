package com.yuejun.springboot.lj.assemblyPlan106.vo;

import com.yuejun.springboot.lj.assemblyPlan106.entity.AssemblyPlan;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2025/3/25$
 * @see
 */
@Data
public class AssemblyPlanVo {
    private List<AssemblyPlan> weeklyPlans;
}
