package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author guozy
 * @title: 弯管计划树
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ElbowClassPlanTreeMonthlyVo {
    /**
     * 月度
     */
    private String monthly;
    /**
     * 下级：工号、部件号
     */
    private List<ElbowClassPlanTreePartVo> children;
}
