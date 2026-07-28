package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @projectName code
 * @date 2023年11月14日 14:38
 */
@Data
public class PartsProcessLoadVo {
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 时间_负荷
     */
    private List<PartsProcessLoadSubVo> partsProcessLoadSubVos;
}
