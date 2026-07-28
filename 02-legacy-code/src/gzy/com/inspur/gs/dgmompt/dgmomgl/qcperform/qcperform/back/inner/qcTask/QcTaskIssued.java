package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.qcTask;

import lombok.Data;

/**
 * @author guozy
 * @title: QcTask
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTaskIssued {
    private String componentName;
    private String detectionMethod;
    private String detectionNumber;
    private String detectionOccasion;
    private String detectionPart;
    private String detectionRatio;
    private String detectionStandard;
    private String figureNumber;
    private String grooveTypeDetail;
    private String id;
    private String jobNo;
    private String material;
    private String partFigureNumber;
    private String partName;
    private String partNo;
    private String weldNo;
    private String createTime;
    private String creatorName;

    private String parentMaterial;
    private String parentSpecification;
    /**
     * 简图base64
     */
    private String diagram;
    private String detectionTechLevel = "";
    /**
     * 焊接方法
     */
    private String weldingMethod;


    private String creatorDeptName;
    private String creatorId;

    private String entrustmentType;
    private String transferCardNo;
    private String remark;
    private String drawNo;
    private String specification;
    private String entrustingUnit;
    private String pdfId;
    private String weldPicId;

}
