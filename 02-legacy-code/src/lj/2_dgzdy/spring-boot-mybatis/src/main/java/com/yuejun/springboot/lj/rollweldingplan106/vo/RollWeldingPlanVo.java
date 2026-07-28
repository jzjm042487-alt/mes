package com.yuejun.springboot.lj.rollweldingplan106.vo;

import com.yuejun.springboot.lj.rollweldingplan106.entity.ComponentData;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2025/5/13$
 * @see
 */
@Data
public class RollWeldingPlanVo {
    private String classId;
    private String teamId;
    private List<ComponentData> componentDataList;
}
