package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: DispatchOrder
 * @date 2023年11月10日 10:43
 */
@Data
public class DoEditLog {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    private String beforeEdit;
    private String afterEdit;
    private String dispatchOrderId;

}
