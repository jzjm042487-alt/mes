package com.yuejun.springboot.lj.automaticWeldingPao.vo;

import com.yuejun.springboot.lj.automaticWeldingPao.entity.WorkInProgress;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2024/5/10$
 * @see
 */
@Data
public class WorkInProgressVo {
    private List<WorkInProgress> workInProgresses;
    private String bid;
}
