package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class WeldTaskPlan104 {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    private String planPerson;
    private Date planDate;
    private String issueStatus = "0";
    private String momWorkshopId;
    /**
     * 部件订单ID
     */
    @TypeConversion(association = @Association(propertyName = "partsOrderId"))
    @Association
    private String partsOrderId;
}
