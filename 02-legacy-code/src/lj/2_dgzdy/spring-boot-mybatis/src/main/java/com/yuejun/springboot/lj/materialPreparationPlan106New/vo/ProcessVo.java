package com.yuejun.springboot.lj.materialPreparationPlan106New.vo;

import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.Process;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2025/5/22$
 * @see
 */
@Data
public class ProcessVo {
    private String momBatchOrderId;
    private List<Process> processList;
}
