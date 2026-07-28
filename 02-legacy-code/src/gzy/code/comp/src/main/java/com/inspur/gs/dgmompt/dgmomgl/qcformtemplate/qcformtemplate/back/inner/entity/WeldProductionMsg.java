package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @date 2023年11月10日 10:43
 */
@Data
public class WeldProductionMsg {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 部件订单ID
     */
    private String partsOrderId;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 探伤方法
     */
    private String weldMethod;
    /**
     * 验收标准
     */
    private String standardName;
    /**
     * 级别
     */
    private String levelCode;

}
