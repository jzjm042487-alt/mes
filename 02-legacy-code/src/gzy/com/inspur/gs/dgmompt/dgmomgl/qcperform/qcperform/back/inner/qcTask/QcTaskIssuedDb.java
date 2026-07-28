package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.qcTask;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.ConversionRule;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * @author guozy
 * @title: QcTask
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTaskIssuedDb {
    @TypeConversion(dataPropertyName = "pDrawingName")
    private String componentName;
    @TypeConversion(dataPropertyName = "flawType")
    private String detectionMethod;
    @TypeConversion(dataPropertyName = "weldTotalNum", source = BigDecimal.class, target = String.class)
    private String detectionNumber;
    @TypeConversion(dataPropertyName = "flawNode")
    private String detectionOccasion;
    @TypeConversion(dataPropertyName = "weldTypeName")
    private String detectionPart;
    @TypeConversion(source = BigDecimal.class, target = String.class, dataPropertyName = "samplingProportion")
    private String detectionRatio;
    @TypeConversion(dataPropertyName = "qcStandardName")
    private String detectionStandard;
    @TypeConversion(dataPropertyName = "partDrawingNumber")
    private String figureNumber;

    @TypeConversion(dataPropertyName = "ID")
    private String id;
    @TypeConversion(dataPropertyName = "jobNumber")
    private String jobNo;

    @TypeConversion(dataPropertyName = "pDrawingNumber")
    private String partFigureNumber;
    @TypeConversion(dataPropertyName = "partDrawingName")
    private String partName;
    @TypeConversion(dataPropertyName = "assemblyBatchNo")
    private String partNo;
    @TypeConversion(dataPropertyName = "weldCode")
    private String weldNo;
    @TypeConversion(dataPropertyName = "momCreateEdit_createdOn",source = Timestamp.class,target = String.class,conversionRule = @ConversionRule(type = "date",regular = "yyyy-MM-dd HH:mm:ss"))
    private String createTime;
    @TypeConversion(dataPropertyName = "momCreateEdit_createdBy")
    private String creatorName;


    @TypeConversion(dataPropertyName = "sonMetal")
    private String material;
    @TypeConversion(dataPropertyName = "sonMetalDiameter")
    @JsonIgnore
    private String baseMetalDiameter;
    @TypeConversion(dataPropertyName = "sonMetalThickness")
    @JsonIgnore
    private String baseMetalThickness;
    @TypeConversion(ignore = true)
    private String specification;

    @TypeConversion(dataPropertyName = "baseMetal")
    private String parentMaterial;
    @TypeConversion(dataPropertyName = "baseMetalDiameter")
    @JsonIgnore
    private String parentBaseMetalDiameter;
    @TypeConversion(dataPropertyName = "baseMetalThickness")
    @JsonIgnore
    private String parentBaseMetalThickness;
    @TypeConversion(ignore = true)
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
    private String weldPicId;
    //
    @TypeConversion(dataPropertyName = "weldPdfFileId")
    private String pdfId;
    @TypeConversion(dataPropertyName = "groove")
    private String grooveTypeDetail;


    @TypeConversion(ignore = true)
    private String creatorDeptName;
    @TypeConversion(ignore = true)
    private String creatorId;
    @TypeConversion(ignore = true)
    private String entrustmentType;
    @TypeConversion(ignore = true)
    private String transferCardNo;
    @TypeConversion(ignore = true)
    private String remark;
    @TypeConversion(ignore = true)
    private String drawNo;

    @TypeConversion(ignore = true)
    private String entrustingUnit;
    private String momWorkShopId;

    public void setBaseSpecification() {
        if (StringUtils.isAllBlank(getBaseMetalDiameter(), getBaseMetalThickness())) {
            return;
        }
        if (StringUtils.isBlank(getBaseMetalDiameter())) {
            this.setSpecification(getBaseMetalThickness());
        } else {
            this.setSpecification("φ" + (StringUtils.isBlank(getBaseMetalDiameter()) ? "" : getBaseMetalDiameter()) + "×" + (StringUtils.isBlank(getBaseMetalThickness()) ? "" : getBaseMetalThickness()));
        }
    }

    public void setParentSpecification() {
        if (StringUtils.isAllBlank(getParentBaseMetalDiameter(), getParentBaseMetalThickness())) {
            return;
        }
        if (StringUtils.isBlank(getParentBaseMetalDiameter())) {
            this.setParentSpecification(getParentBaseMetalThickness());
        } else {
            this.setParentSpecification("φ" + (StringUtils.isBlank(getParentBaseMetalDiameter()) ? "" : getParentBaseMetalDiameter()) + "×" + (StringUtils.isBlank(getParentBaseMetalThickness()) ? "" : getParentBaseMetalThickness()));
        }
    }
}
