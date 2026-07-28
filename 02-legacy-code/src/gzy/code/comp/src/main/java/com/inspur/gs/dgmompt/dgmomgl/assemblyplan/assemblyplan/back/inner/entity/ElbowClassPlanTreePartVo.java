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
public class ElbowClassPlanTreePartVo {
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 下级：零件图号
     */
    private List<ElbowClassPlanTreeComponentVo> children;
}
