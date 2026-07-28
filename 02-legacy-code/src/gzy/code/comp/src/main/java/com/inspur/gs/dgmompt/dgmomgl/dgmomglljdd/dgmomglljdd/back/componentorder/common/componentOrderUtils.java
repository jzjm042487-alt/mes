package com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentorder.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class componentOrderUtils{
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
    public static String getmaterialId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"materialId");
    }
    public static void setmaterialId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"materialId",propertyValue);
    }
    public static String getpartOrderPlanId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"partOrderPlanId");
    }
    public static void setpartOrderPlanId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"partOrderPlanId",propertyValue);
    }
    public static String getssbjGuid(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ssbjGuid");
    }
    public static void setssbjGuid(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ssbjGuid",propertyValue);
    }
    public static String getcomponentGid(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"componentGid");
    }
    public static void setcomponentGid(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"componentGid",propertyValue);
    }
    public static String getcomponentPgid(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"componentPgid");
    }
    public static void setcomponentPgid(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"componentPgid",propertyValue);
    }
    public static String getprojectName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"projectName");
    }
    public static void setprojectName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"projectName",propertyValue);
    }
    public static String getjobNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"jobNumber");
    }
    public static void setjobNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"jobNumber",propertyValue);
    }
    public static String getpartsDrawingNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"partsDrawingNumber");
    }
    public static void setpartsDrawingNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"partsDrawingNumber",propertyValue);
    }
    public static String getpartsDrawingName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"partsDrawingName");
    }
    public static void setpartsDrawingName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"partsDrawingName",propertyValue);
    }
    public static String getcomponentDrawingNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"componentDrawingNumber");
    }
    public static void setcomponentDrawingNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"componentDrawingNumber",propertyValue);
    }
    public static String getcomponentDrawingCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"componentDrawingCode");
    }
    public static void setcomponentDrawingCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"componentDrawingCode",propertyValue);
    }
    public static String getcomponentDrawingName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"componentDrawingName");
    }
    public static void setcomponentDrawingName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"componentDrawingName",propertyValue);
    }
    public static Integer getqty(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"qty");
    }
    public static void setqty(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"qty",propertyValue);
    }
    public static Integer getfinishQty(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"finishQty");
    }
    public static void setfinishQty(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"finishQty",propertyValue);
    }
    public static Integer getwasteQty(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"wasteQty");
    }
    public static void setwasteQty(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"wasteQty",propertyValue);
    }
    public static String getplanBeginDate(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"planBeginDate");
    }
    public static void setplanBeginDate(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"planBeginDate",propertyValue);
    }
    public static String getplanEndDate(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"planEndDate");
    }
    public static void setplanEndDate(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"planEndDate",propertyValue);
    }
    public static String getorderStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"orderStatus");
    }
    public static void setorderStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"orderStatus",propertyValue);
    }
    public static String getorderType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"orderType");
    }
    public static void setorderType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"orderType",propertyValue);
    }
    public static String getorderGenerateType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"orderGenerateType");
    }
    public static void setorderGenerateType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"orderGenerateType",propertyValue);
    }
    public static String getlevelCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"levelCode");
    }
    public static void setlevelCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"levelCode",propertyValue);
    }
    public static String getlevelCodeNum(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"levelCodeNum");
    }
    public static void setlevelCodeNum(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"levelCodeNum",propertyValue);
    }
    public static String getMomBy1(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy1");
    }
    public static void setMomBy1(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy1",propertyValue);
    }
    public static String getMomBy2(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy2");
    }
    public static void setMomBy2(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy2",propertyValue);
    }
    public static String getMomBy3(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy3");
    }
    public static void setMomBy3(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy3",propertyValue);
    }
    public static String getMomBy4(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy4");
    }
    public static void setMomBy4(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy4",propertyValue);
    }
    public static String getMomBy5(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy5");
    }
    public static void setMomBy5(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy5",propertyValue);
    }
    public static String getMomBy6(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy6");
    }
    public static void setMomBy6(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy6",propertyValue);
    }
    public static String getMomBy7(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy7");
    }
    public static void setMomBy7(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy7",propertyValue);
    }
    public static String getMomBy8(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy8");
    }
    public static void setMomBy8(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy8",propertyValue);
    }
    public static String getMomBy9(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy9");
    }
    public static void setMomBy9(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy9",propertyValue);
    }
    public static String getMomBy10(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy10");
    }
    public static void setMomBy10(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy10",propertyValue);
    }
    public static String getMomWorkshopld(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomWorkshopld");
    }
    public static void setMomWorkshopld(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomWorkshopld",propertyValue);
    }
    public static IAdministrativeInfo getMomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreateEdit");
    }
    public static void setMomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreateEdit",propertyValue);
    }
    public static Boolean gethasDeleted(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"hasDeleted");
    }
    public static void sethasDeleted(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"hasDeleted",propertyValue);
    }
    public static String getbomId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"bomId");
    }
    public static void setbomId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"bomId",propertyValue);
    }
    public static String getcraftFileNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"craftFileNumber");
    }
    public static void setcraftFileNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"craftFileNumber",propertyValue);
    }
    public static Integer gettubeNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"tubeNum");
    }
    public static void settubeNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"tubeNum",propertyValue);
    }
    public static Integer gettubeLength(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"tubeLength");
    }
    public static void settubeLength(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"tubeLength",propertyValue);
    }
    public static String getcomponentOrderPid(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"componentOrderPid");
    }
    public static void setcomponentOrderPid(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"componentOrderPid",propertyValue);
    }
    public static String getcomponentType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"componentType");
    }
    public static void setcomponentType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"componentType",propertyValue);
    }
    public static String getpfStyle(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"pfStyle");
    }
    public static void setpfStyle(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"pfStyle",propertyValue);
    }
    public static String getpfId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"pfId");
    }
    public static void setpfId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"pfId",propertyValue);
    }
    public static String getelbowDrawingNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"elbowDrawingNumber");
    }
    public static void setelbowDrawingNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"elbowDrawingNumber",propertyValue);
    }
    public static String getelBowId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"elBowId");
    }
    public static void setelBowId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"elBowId",propertyValue);
    }
    public static String getholeAssembly(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"holeAssembly");
    }
    public static void setholeAssembly(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"holeAssembly",propertyValue);
    }
    public static String getljlb(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ljlb");
    }
    public static void setljlb(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ljlb",propertyValue);
    }
    public static String getelbowPlanStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"elbowPlanStatus");
    }
    public static void setelbowPlanStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"elbowPlanStatus",propertyValue);
    }
    public static String getdeliveryStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"deliveryStatus");
    }
    public static void setdeliveryStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"deliveryStatus",propertyValue);
    }
    public static Integer getdischargedQty(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"dischargedQty");
    }
    public static void setdischargedQty(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"dischargedQty",propertyValue);
    }
    public static Integer getassemblyPlanNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"assemblyPlanNum");
    }
    public static void setassemblyPlanNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"assemblyPlanNum",propertyValue);
    }
    public static String getassemblyPlanStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"assemblyPlanStatus");
    }
    public static void setassemblyPlanStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"assemblyPlanStatus",propertyValue);
    }
    public static Integer getgyDischargedQty(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"gyDischargedQty");
    }
    public static void setgyDischargedQty(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"gyDischargedQty",propertyValue);
    }
    public static String getrowsOfBends(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"rowsOfBends");
    }
    public static void setrowsOfBends(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"rowsOfBends",propertyValue);
    }
    public static String getmomHandWelding(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momHandWelding");
    }
    public static void setmomHandWelding(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momHandWelding",propertyValue);
    }
    public static String getweldingBlankingId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"weldingBlankingId");
    }
    public static void setweldingBlankingId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"weldingBlankingId",propertyValue);
    }
    public static String getisGroupScreen(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"isGroupScreen");
    }
    public static void setisGroupScreen(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"isGroupScreen",propertyValue);
    }
    public static String gethasScreenOrder(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasScreenOrder");
    }
    public static void sethasScreenOrder(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasScreenOrder",propertyValue);
    }
    public static String getmergeForm(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"mergeForm");
    }
    public static void setmergeForm(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"mergeForm",propertyValue);
    }
    public static String getmergeMaterials(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"mergeMaterials");
    }
    public static void setmergeMaterials(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"mergeMaterials",propertyValue);
    }
    public static String getmergeLength(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"mergeLength");
    }
    public static void setmergeLength(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"mergeLength",propertyValue);
    }
    public static String getStocckComment(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"StocckComment");
    }
    public static void setStocckComment(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"StocckComment",propertyValue);
    }
    public static String getMachiningComment(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MachiningComment");
    }
    public static void setMachiningComment(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MachiningComment",propertyValue);
    }
    public static String getparentPlanOrderId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"parentPlanOrderId");
    }
    public static void setparentPlanOrderId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"parentPlanOrderId",propertyValue);
    }
    public static String getparentDrawing(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"parentDrawing");
    }
    public static void setparentDrawing(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"parentDrawing",propertyValue);
    }
}