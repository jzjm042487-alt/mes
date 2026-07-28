package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.component.entity;

import lombok.Data;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * @author guozy
 * @title: ComponentOrderParam
 * @projectName code
 * @Description TODO
 * @date 2023年10月10日 14:32
 */
@Data
public class ComponentOrderBe {
    private String id;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件类别（中文）
     */
    private String ljlb;

    private String orderStatus="0";

    private String MomWorkshopld;
    private String planBeginDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

    private Integer qty;
}
