package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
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
public class WeldQcReport {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 探伤节点
     */
    private String flawNode;
    /**
     * 探伤方式
     */
    private String flawType;
    /**
     * 焊缝类型
     */
    private String weldTypeName;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partDrawingNumber;
    /**
     * 焊缝长度
     */
    private BigDecimal weldLength;
    /**
     * 返修长度
     */
    private BigDecimal repairLength;
    /**
     * 最大返修次数
     */
    private BigDecimal repairCount;
    /**
     * 焊缝编号
     */
    private String weldCodes;
    /**
     * 报告编号
     */
    private String reportCode;
    private String formTemplateName;
    private String reportLinkUrl;
    private String hertNumber;
    private String momWorkshopId;

}
