package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.weldqctask.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class WeldQcTaskUtils{
    public static String getID(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ID");
    }
    public static void setID(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ID",propertyValue);
    }
    public static Date getVersion(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"Version");
    }
    public static void setVersion(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"Version",propertyValue);
    }
    public static String getweldId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"weldId");
    }
    public static void setweldId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"weldId",propertyValue);
    }
    public static String getweldDetailId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"weldDetailId");
    }
    public static void setweldDetailId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"weldDetailId",propertyValue);
    }
    public static String gettaskStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"taskStatus");
    }
    public static void settaskStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"taskStatus",propertyValue);
    }
    public static String getqualified(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"qualified");
    }
    public static void setqualified(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"qualified",propertyValue);
    }
    public static String getflawNode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"flawNode");
    }
    public static void setflawNode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"flawNode",propertyValue);
    }
    public static String getflawType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"flawType");
    }
    public static void setflawType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"flawType",propertyValue);
    }
    public static String getactualFlawType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"actualFlawType");
    }
    public static void setactualFlawType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"actualFlawType",propertyValue);
    }
    public static String getjobNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"jobNumber");
    }
    public static void setjobNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"jobNumber",propertyValue);
    }
    public static String getpartDrawingNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"partDrawingNumber");
    }
    public static void setpartDrawingNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"partDrawingNumber",propertyValue);
    }
    public static String getbaseMetalId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"baseMetalId");
    }
    public static void setbaseMetalId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"baseMetalId",propertyValue);
    }
    public static String getsonMetalId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"sonMetalId");
    }
    public static void setsonMetalId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"sonMetalId",propertyValue);
    }
    public static String getbaseMetal(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"baseMetal");
    }
    public static void setbaseMetal(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"baseMetal",propertyValue);
    }
    public static String getbaseMetalDiameter(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"baseMetalDiameter");
    }
    public static void setbaseMetalDiameter(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"baseMetalDiameter",propertyValue);
    }
    public static String getbaseMetalThickness(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"baseMetalThickness");
    }
    public static void setbaseMetalThickness(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"baseMetalThickness",propertyValue);
    }
    public static String getsonMetal(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"sonMetal");
    }
    public static void setsonMetal(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"sonMetal",propertyValue);
    }
    public static String getsonMetalDiameter(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"sonMetalDiameter");
    }
    public static void setsonMetalDiameter(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"sonMetalDiameter",propertyValue);
    }
    public static String getsonMetalThickness(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"sonMetalThickness");
    }
    public static void setsonMetalThickness(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"sonMetalThickness",propertyValue);
    }
    public static String getgroove(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"groove");
    }
    public static void setgroove(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"groove",propertyValue);
    }
    public static String getweldingMethod(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"weldingMethod");
    }
    public static void setweldingMethod(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"weldingMethod",propertyValue);
    }
    public static String getdeclaranter(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"declaranter");
    }
    public static void setdeclaranter(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"declaranter",propertyValue);
    }
    public static Date getdeclarantTime(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"declarantTime");
    }
    public static void setdeclarantTime(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"declarantTime",propertyValue);
    }
    public static String getflawProcessId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"flawProcessId");
    }
    public static void setflawProcessId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"flawProcessId",propertyValue);
    }
    public static String getflawProcessName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"flawProcessName");
    }
    public static void setflawProcessName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"flawProcessName",propertyValue);
    }
    public static String getqcStandardId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"qcStandardId");
    }
    public static void setqcStandardId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"qcStandardId",propertyValue);
    }
    public static String getqcStandardName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"qcStandardName");
    }
    public static void setqcStandardName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"qcStandardName",propertyValue);
    }
    public static String getqcFormTemplateId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"qcFormTemplateId");
    }
    public static void setqcFormTemplateId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"qcFormTemplateId",propertyValue);
    }
    public static String getqcFormTemplateName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"qcFormTemplateName");
    }
    public static void setqcFormTemplateName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"qcFormTemplateName",propertyValue);
    }
    public static String getweldProcessId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"weldProcessId");
    }
    public static void setweldProcessId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"weldProcessId",propertyValue);
    }
    public static String getweldProcessName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"weldProcessName");
    }
    public static void setweldProcessName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"weldProcessName",propertyValue);
    }
    public static Integer getsamplingProportion(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"samplingProportion");
    }
    public static void setsamplingProportion(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"samplingProportion",propertyValue);
    }
    public static Date getreportTime(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"reportTime");
    }
    public static void setreportTime(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"reportTime",propertyValue);
    }
    public static String getdispatchWorker(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"dispatchWorker");
    }
    public static void setdispatchWorker(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"dispatchWorker",propertyValue);
    }
    public static Date getdispatchTime(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"dispatchTime");
    }
    public static void setdispatchTime(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"dispatchTime",propertyValue);
    }
    public static String getcurrentWorker(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"currentWorker");
    }
    public static void setcurrentWorker(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"currentWorker",propertyValue);
    }
    public static String getweldTypeName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"weldTypeName");
    }
    public static void setweldTypeName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"weldTypeName",propertyValue);
    }
    public static String getweldTypeId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"weldTypeId");
    }
    public static void setweldTypeId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"weldTypeId",propertyValue);
    }
    public static String getweldCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"weldCode");
    }
    public static void setweldCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"weldCode",propertyValue);
    }
    public static String getweldCodes(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"weldCodes");
    }
    public static void setweldCodes(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"weldCodes",propertyValue);
    }
    public static Integer getweldTotalNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"weldTotalNum");
    }
    public static void setweldTotalNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"weldTotalNum",propertyValue);
    }
    public static IAdministrativeInfo getmomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"momCreateEdit");
    }
    public static void setmomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"momCreateEdit",propertyValue);
    }
    public static String getmomWorkshopId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momWorkshopId");
    }
    public static void setmomWorkshopId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momWorkshopId",propertyValue);
    }
    public static String getsliceBitStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"sliceBitStatus");
    }
    public static void setsliceBitStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"sliceBitStatus",propertyValue);
    }
    public static Integer getweldLength(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"weldLength");
    }
    public static void setweldLength(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"weldLength",propertyValue);
    }
    public static Integer getweldSliceBitCount(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"weldSliceBitCount");
    }
    public static void setweldSliceBitCount(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"weldSliceBitCount",propertyValue);
    }
    public static AssoInfoBase getdispatchOrderId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"dispatchOrderId");
    }
    public static void setdispatchOrderId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"dispatchOrderId",propertyValue);
    }
    public static String getqcTaskType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"qcTaskType");
    }
    public static void setqcTaskType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"qcTaskType",propertyValue);
    }
    public static String getpDrawingNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"pDrawingNumber");
    }
    public static void setpDrawingNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"pDrawingNumber",propertyValue);
    }
    public static String getsDrawinglNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"sDrawinglNumber");
    }
    public static void setsDrawinglNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"sDrawinglNumber",propertyValue);
    }
    public static String getpDrawingName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"pDrawingName");
    }
    public static void setpDrawingName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"pDrawingName",propertyValue);
    }
    public static String getsDrawingName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"sDrawingName");
    }
    public static void setsDrawingName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"sDrawingName",propertyValue);
    }
    public static String getqcPointTypeName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"qcPointTypeName");
    }
    public static void setqcPointTypeName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"qcPointTypeName",propertyValue);
    }
    public static String getpartDrawingName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"partDrawingName");
    }
    public static void setpartDrawingName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"partDrawingName",propertyValue);
    }
    public static String getprojectName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"projectName");
    }
    public static void setprojectName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"projectName",propertyValue);
    }
    public static String getpartOrderId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"partOrderId");
    }
    public static void setpartOrderId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"partOrderId",propertyValue);
    }
    public static String getflawProcessCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"flawProcessCode");
    }
    public static void setflawProcessCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"flawProcessCode",propertyValue);
    }
    public static String getdeclaranterId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"declaranterId");
    }
    public static void setdeclaranterId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"declaranterId",propertyValue);
    }
    public static String getdispatchWorkerId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"dispatchWorkerId");
    }
    public static void setdispatchWorkerId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"dispatchWorkerId",propertyValue);
    }
    public static String getzzpId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"zzpId");
    }
    public static void setzzpId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"zzpId",propertyValue);
    }
    public static String getgenerateQcReport(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"generateQcReport");
    }
    public static void setgenerateQcReport(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"generateQcReport",propertyValue);
    }
    public static String getweldQcReportId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"weldQcReportId");
    }
    public static void setweldQcReportId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"weldQcReportId",propertyValue);
    }
    public static String getguidingId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"guidingId");
    }
    public static void setguidingId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"guidingId",propertyValue);
    }
    public static String getsurfaceCondition(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"surfaceCondition");
    }
    public static void setsurfaceCondition(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"surfaceCondition",propertyValue);
    }
    public static String getbevelForm(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"bevelForm");
    }
    public static void setbevelForm(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"bevelForm",propertyValue);
    }
    public static Integer getsliceBitsNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"sliceBitsNum");
    }
    public static void setsliceBitsNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"sliceBitsNum",propertyValue);
    }
    public static Integer getfinishSliceBitsNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"finishSliceBitsNum");
    }
    public static void setfinishSliceBitsNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"finishSliceBitsNum",propertyValue);
    }
    public static Integer getfinishSliceBitsLen(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"finishSliceBitsLen");
    }
    public static void setfinishSliceBitsLen(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"finishSliceBitsLen",propertyValue);
    }
    public static Integer getunqualifiedLen(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"unqualifiedLen");
    }
    public static void setunqualifiedLen(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"unqualifiedLen",propertyValue);
    }
    public static Integer getunqualifiedNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"unqualifiedNum");
    }
    public static void setunqualifiedNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"unqualifiedNum",propertyValue);
    }
    public static String getrepairStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"repairStatus");
    }
    public static void setrepairStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"repairStatus",propertyValue);
    }
    public static String getscadaReport(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"scadaReport");
    }
    public static void setscadaReport(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"scadaReport",propertyValue);
    }
    public static Date getscadaReportDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"scadaReportDate");
    }
    public static void setscadaReportDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"scadaReportDate",propertyValue);
    }
    public static String getassemblyBatchNo(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"assemblyBatchNo");
    }
    public static void setassemblyBatchNo(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"assemblyBatchNo",propertyValue);
    }
    public static Date gettypeInDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"typeInDate");
    }
    public static void settypeInDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"typeInDate",propertyValue);
    }
    public static String getpackageNoId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"packageNoId");
    }
    public static void setpackageNoId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"packageNoId",propertyValue);
    }
    public static String getmomIsFile(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momIsFile");
    }
    public static void setmomIsFile(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momIsFile",propertyValue);
    }
    public static String getpackageNo(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"packageNo");
    }
    public static void setpackageNo(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"packageNo",propertyValue);
    }
    public static String getspecialQcStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"specialQcStatus");
    }
    public static void setspecialQcStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"specialQcStatus",propertyValue);
    }
    public static String getqdtDefaultId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"qdtDefaultId");
    }
    public static void setqdtDefaultId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"qdtDefaultId",propertyValue);
    }
    public static String getactualStandardName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"actualStandardName");
    }
    public static void setactualStandardName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"actualStandardName",propertyValue);
    }
    public static String getactualStandardId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"actualStandardId");
    }
    public static void setactualStandardId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"actualStandardId",propertyValue);
    }
}