package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.qcTask;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: SamplingQcRatio
 * @date 2023年11月10日 10:43
 */
@Data
public class SamplingQcRatio {
    /**
     * id
     */
    private String id;
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 工序编码
     */
    private String processCode;
    /**
     * 抽检比例
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer samplingRatio;
}
