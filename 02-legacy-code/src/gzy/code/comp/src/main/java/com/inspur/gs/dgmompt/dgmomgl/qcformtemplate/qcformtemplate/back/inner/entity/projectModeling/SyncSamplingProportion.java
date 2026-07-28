package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class SyncSamplingProportion {
    private String weldProcessId;
    private String standardId;
    private String standardName;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer sortNo;
    private String tsSamplingProportion;
    private String flawProcessId;
    private String flawTypeId;
    private String flawTypeName;
    private String flawNodeId;
    private String flawNodeName;
    private String tsmxSamplingProportion;
}
