package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.qcTask;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.ConversionRule;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.Data;

import java.sql.Timestamp;

/**
 * @author guozy
 * @title: QcTask
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTaskPlan {
    @TypeConversion(dataPropertyName = "jobNumber")
    private String jobNo;
    @TypeConversion(dataPropertyName = "pDrawingNumber")
    private String partFigureNumber;
    @TypeConversion(dataPropertyName = "partDrawingName")
    private String partName;
    @TypeConversion(dataPropertyName = "assemblyBatchNo")
    private String partNo;
    @TypeConversion(dataPropertyName = "weldCode")
    private String detectionNo;
    @TypeConversion(dataPropertyName = "pDrawingName")
    private String componentName;
    @TypeConversion(dataPropertyName = "flawType")
    private String detectionMethod;
    @TypeConversion(dataPropertyName = "ID")
    private String detailId;
    @TypeConversion(dataPropertyName = "momCreateEdit_createdOn",source = Timestamp.class,target = String.class,conversionRule = @ConversionRule(type = "date",regular = "yyyy-MM-dd HH:mm:ss"))
    private String createTime;
    @TypeConversion(dataPropertyName = "momCreateEdit_createdBy")
    private String creatorName;
    private String momWorkShopId;

    @TypeConversion(ignore = true)
    private String dataSources;

    @TypeConversion(ignore = true)
    private String creatorDeptName;


}
