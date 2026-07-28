package com.yuejun.springboot.lj.materialpreparationplan106.vo;

import com.yuejun.springboot.lj.materialpreparationplan106.entity.Process;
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
