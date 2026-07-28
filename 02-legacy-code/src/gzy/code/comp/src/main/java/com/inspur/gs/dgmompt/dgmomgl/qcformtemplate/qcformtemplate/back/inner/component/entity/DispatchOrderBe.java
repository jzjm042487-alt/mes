package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.component.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author guozy
 * @title: DispatchOrderBe
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 20:37
 */
@Data
public class DispatchOrderBe extends BaseCommonEntity {
    private String id;
    private String batchComponentOrderId;
    private Integer qty;

    private String processName;
    private String processContent;
    private String processNo;
    private String wallthick;
    private String diameter;
    private BigDecimal singleManHour;
    private BigDecimal quasiManHour;
    private BigDecimal baseTotalManHour;

    private String MomWorkshopld;

    private String planStatus = "0";
    private Date beginDate = new Date();
    private BigDecimal finishedNum = BigDecimal.ZERO;
    private String productionStatus = "0";
    private Integer wasteQty = 0;
}
