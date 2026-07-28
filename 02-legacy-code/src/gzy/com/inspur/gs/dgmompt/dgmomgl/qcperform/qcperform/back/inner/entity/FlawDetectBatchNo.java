package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: WeldSliceBit
 * @projectName code
 * @Description TODO
 * @date 2023年10月29日 15:21
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FlawDetectBatchNo {
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 是否已报工
     */
    private boolean hasReported;

}
