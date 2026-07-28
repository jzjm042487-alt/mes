package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class LineEdgeLibrary {
    /**
     * 线边库ID
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    @TypeConversion(ignore = true)
    private String MomElbowWorker;
    @TypeConversion(ignore = true)
    private Date MomElbowWorkTime;

    @TypeConversion(ignore = true)
    @LcpIgnore
    private Boolean nonePlan;

    /**
     * 库区ID
     */
    private String momReservoirId;
    private String momMaterialId;
    /**
     * 分批订单ID
     */
    @TypeConversion(dataPropertyName = "MomBatchProductionOrderId")
    private String momBatchProductionOrderId;
    /**
     * 接长形式
     */
    private String MomExtensionForm;
    /**
     * 工号
     */
    @TypeConversion(dataPropertyName = "MomJobNumber")
    private String momJobNumber;
    /**
     * 零件图号
     */
    @TypeConversion(dataPropertyName = "MomPartDrawingNumber")
    private String momPartDrawingNumber;
    /**
     * 部件图号
     */
    @TypeConversion(dataPropertyName = "MomComponentDrawingNo")
    private String momComponentDrawingNo;
    /**
     * 批次号
     */
    @TypeConversion(dataPropertyName = "MomBatchNo")
    private String momBatchNo;
    /**
     * 创建时间
     */
    @TypeConversion(source = Timestamp.class, target = Date.class, dataPropertyName = "Version")
    @LcpIgnore
    private Date momCreateEditCreatedOn;
    /**
     * 出库数量
     */
    @TypeConversion(dataPropertyName = "MomNumber", source = BigDecimal.class, target = Integer.class)
    private Integer momNumber;

    /**
     * 检验编码
     */
    @TypeConversion(dataPropertyName = "MomInspectionCode")
    private String momInspectionCode;
    /**
     * 关联工序
     */
    private String momRelatedProcesses;
    /**
     * 材质
     */
    @TypeConversion(dataPropertyName = "MomMaterialQuality")
    private String momMaterialQuality;
    /**
     * 物料类型-0: 原材料,1: 在制品,
     */
    @TypeConversion(dataPropertyName = "MomMaterialType")
    private String momMaterialType;
    /**
     * 规格
     */
    @TypeConversion(dataPropertyName = "MomSpecifications")
    private String momSpecifications;
    /**
     * 数据所属车间
     */
    @TypeConversion(dataPropertyName = "Workshopld")
    private String workshopld;
    /**
     * 物料形式-0: 机焊后管圈,1: 弯管后管圈,2: 装配管屏,3: 热处理管屏,4: 水压管屏,5: 油包管屏,
     */
    @TypeConversion(dataPropertyName = "MomMaterialForm")
    private String momMaterialForm;
    /**
     * 物料状态-0: 未使用,1: 使用中,2: 已使用,
     */
    @TypeConversion(dataPropertyName = "MomMaterialState")
    private String momMaterialState;
    /**
     * 管圈尾码
     */
    @TypeConversion(dataPropertyName = "MomTubeCoilTailCode")
    private String momTubeCoilTailCode;
    /**
     * 管圈头码
     */
    @TypeConversion(dataPropertyName = "MomTubeCoilTopCode")
    private String momTubeCoilTopCode;
    /**
     * 弯管信息
     */
    @LcpIgnore
    @TypeConversion(ignore = true)
    private String bendRegionJson;
    /**
     * 物料ID
     */
    @LcpIgnore
    @TypeConversion(dataPropertyName = "MomMaterialId")
    private String componentGid;

    /**
     * 拼屏形式
     */
    @TypeConversion(dataPropertyName = "MomScreenSplicingForm")
    private String momScreenSplicingForm;

    /**
     * 弯管时间
     */
    @LcpIgnore
    @TypeConversion(ignore = true)
    private Date wgTime;
    /**
     * 机焊时间
     */
    @LcpIgnore
    @TypeConversion(ignore = true)
    private Date jhTime;
//    @LcpIgnore
    @TypeConversion(dataPropertyName = "MomSpellingid")
    private String MomSpellingid;
    private String MomBy3;
    /**
     * 连续段号
     */
    @TypeConversion(dataPropertyName = "MomNos")
//    @LcpIgnore
    private String MomNos;
    /**
     * 机焊报工人员
     */
    @TypeConversion(association = @Association(propertyName = "MomReportingWorkers"),dataPropertyName = "MomReportingWorkers")
    @LcpIgnore
    private String reportingWorkers;
    /**
     * 弯管扫码附加信息
     */
    @LcpIgnore
    @TypeConversion(ignore = true)
    private LineEdgeLibraryMore lineEdgeLibraryInfo;

    @LcpIgnore
    @TypeConversion(ignore = true)
    private Pagination pagination;
}
