package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.inner.component.entity;

import lombok.Data;

import java.math.BigDecimal;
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
    private String partOrderPlanId;
    private String componentOrderPid;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    private String projectName;
    private String partsDrawingName;
    private String componentDrawingNumber;
    private String componentDrawingName;
    /**
     * 零件类别（中文）
     */
    private String ljlb;
    //管子长度
    private Integer tubeLength;
    private String orderStatus="0";

    private String MomWorkshopld;
    private String pfId;
    private String planBeginDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

    private Integer qty;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 规格
     */
    private String momspecification;
    /**
     * 排料记录表ID
     */
    private String mompljlbid;
    /**
     * 是否整体料单（0:是，1: 否）
     */
    private String importType;
}
