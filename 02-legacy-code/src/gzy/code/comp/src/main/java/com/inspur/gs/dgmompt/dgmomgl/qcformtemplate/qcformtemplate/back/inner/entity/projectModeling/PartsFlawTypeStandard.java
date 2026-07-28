package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @projectName code
 * @date 2023年10月28日 10:55
 */
@Data
public class PartsFlawTypeStandard {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 部件订单id
     */
    private String partsOrderId;
    /**
     * 探伤方式
     */
    private String flawType;
    /**
     * 检验标准
     */
    private String standardCode;
}
