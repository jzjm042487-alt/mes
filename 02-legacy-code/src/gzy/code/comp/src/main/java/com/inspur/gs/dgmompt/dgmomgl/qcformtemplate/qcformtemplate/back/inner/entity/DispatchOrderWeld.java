package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: DispatchOrder
 * @date 2023年11月10日 10:43
 */
@Data
public class DispatchOrderWeld {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    private String weldNo;
    private String processName;
    private String processNo;
    private String momGz;
    private String qcPointType;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;

    private String weldModelConfigIds;

}
