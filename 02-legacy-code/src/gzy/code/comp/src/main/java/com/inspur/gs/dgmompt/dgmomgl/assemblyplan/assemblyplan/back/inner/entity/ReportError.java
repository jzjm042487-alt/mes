package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
public class ReportError {
    /**
     * id
     */
    private String id;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 错误说明
     */
    private String errorDetail;
}
