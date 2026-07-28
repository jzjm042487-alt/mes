package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.dgmomglclfscgl.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class DGMOMGLCLFSCGLUtils{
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
    public static String getmomProjectName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momProjectName");
    }
    public static void setmomProjectName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momProjectName",propertyValue);
    }
    public static String getmomJobNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momJobNumber");
    }
    public static void setmomJobNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momJobNumber",propertyValue);
    }
    public static String getmomPartsDrawingNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momPartsDrawingNumber");
    }
    public static void setmomPartsDrawingNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momPartsDrawingNumber",propertyValue);
    }
    public static String getmomPartsDrawingName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momPartsDrawingName");
    }
    public static void setmomPartsDrawingName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momPartsDrawingName",propertyValue);
    }
    public static String getmomMonthly(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momMonthly");
    }
    public static void setmomMonthly(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momMonthly",propertyValue);
    }
    public static String getmomProjectPlan(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momProjectPlan");
    }
    public static void setmomProjectPlan(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momProjectPlan",propertyValue);
    }
    public static String getmomPlanYear(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momPlanYear");
    }
    public static void setmomPlanYear(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momPlanYear",propertyValue);
    }
    public static String getmomPlanQuarter(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momPlanQuarter");
    }
    public static void setmomPlanQuarter(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momPlanQuarter",propertyValue);
    }
    public static String getmomPlanMonthly(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momPlanMonthly");
    }
    public static void setmomPlanMonthly(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momPlanMonthly",propertyValue);
    }
    public static String getmomMaterial(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momMaterial");
    }
    public static void setmomMaterial(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momMaterial",propertyValue);
    }
    public static String getmomFullset(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momFullset");
    }
    public static void setmomFullset(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momFullset",propertyValue);
    }
    public static String getmomisCompleteBuy(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momisCompleteBuy");
    }
    public static void setmomisCompleteBuy(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momisCompleteBuy",propertyValue);
    }
    public static String getmomOrderStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momOrderStatus");
    }
    public static void setmomOrderStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momOrderStatus",propertyValue);
    }
    public static String getmomIsSuspend(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momIsSuspend");
    }
    public static void setmomIsSuspend(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momIsSuspend",propertyValue);
    }
    public static String getmomOutsourcingPer(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momOutsourcingPer");
    }
    public static void setmomOutsourcingPer(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momOutsourcingPer",propertyValue);
    }
    public static String getmomOutsourcingFactory(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momOutsourcingFactory");
    }
    public static void setmomOutsourcingFactory(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momOutsourcingFactory",propertyValue);
    }
    public static String getmomOutsidePer(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momOutsidePer");
    }
    public static void setmomOutsidePer(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momOutsidePer",propertyValue);
    }
    public static String getmomOutsideFactory(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momOutsideFactory");
    }
    public static void setmomOutsideFactory(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momOutsideFactory",propertyValue);
    }
    public static String getmomProductionPer(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momProductionPer");
    }
    public static void setmomProductionPer(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momProductionPer",propertyValue);
    }
    public static String getmomTotalWeight(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momTotalWeight");
    }
    public static void setmomTotalWeight(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momTotalWeight",propertyValue);
    }
    public static String getmomSettlementWeight(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momSettlementWeight");
    }
    public static void setmomSettlementWeight(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momSettlementWeight",propertyValue);
    }
    public static String getmomReportWeight(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momReportWeight");
    }
    public static void setmomReportWeight(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momReportWeight",propertyValue);
    }
    public static String getmomTotalWorkHours(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momTotalWorkHours");
    }
    public static void setmomTotalWorkHours(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momTotalWorkHours",propertyValue);
    }
    public static String getmomWorkshopHours(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momWorkshopHours");
    }
    public static void setmomWorkshopHours(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momWorkshopHours",propertyValue);
    }
    public static String getmomReportHours(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momReportHours");
    }
    public static void setmomReportHours(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momReportHours",propertyValue);
    }
    public static String getmomTotalPackage(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momTotalPackage");
    }
    public static void setmomTotalPackage(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momTotalPackage",propertyValue);
    }
    public static String getmomSendPackage(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momSendPackage");
    }
    public static void setmomSendPackage(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momSendPackage",propertyValue);
    }
    public static String getmomRemark(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momRemark");
    }
    public static void setmomRemark(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momRemark",propertyValue);
    }
    public static IAdministrativeInfo getMomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreateEdit");
    }
    public static void setMomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreateEdit",propertyValue);
    }
    public static String getMomWorkshopld(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomWorkshopld");
    }
    public static void setMomWorkshopld(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomWorkshopld",propertyValue);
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
    public static Date getmomTowerDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"momTowerDate");
    }
    public static void setmomTowerDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"momTowerDate",propertyValue);
    }
    public static String getMomBy11(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy11");
    }
    public static void setMomBy11(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy11",propertyValue);
    }
    public static String getMomBy12(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy12");
    }
    public static void setMomBy12(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy12",propertyValue);
    }
    public static String getMomBy13(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy13");
    }
    public static void setMomBy13(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy13",propertyValue);
    }
    public static String getMomBy14(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy14");
    }
    public static void setMomBy14(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy14",propertyValue);
    }
    public static String getMomBy15(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy15");
    }
    public static void setMomBy15(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy15",propertyValue);
    }
    public static String getMomBy16(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy16");
    }
    public static void setMomBy16(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy16",propertyValue);
    }
    public static String getMomBy17(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy17");
    }
    public static void setMomBy17(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy17",propertyValue);
    }
    public static String getMomBy18(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy18");
    }
    public static void setMomBy18(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy18",propertyValue);
    }
    public static String getMomBy19(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy19");
    }
    public static void setMomBy19(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy19",propertyValue);
    }
    public static String getMomBy20(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy20");
    }
    public static void setMomBy20(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy20",propertyValue);
    }
    public static String getmomPlanQty(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momPlanQty");
    }
    public static void setmomPlanQty(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momPlanQty",propertyValue);
    }
    public static Boolean gethasDeleted(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"hasDeleted");
    }
    public static void sethasDeleted(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"hasDeleted",propertyValue);
    }
    public static Date getscrollPlanDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"scrollPlanDate");
    }
    public static void setscrollPlanDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"scrollPlanDate",propertyValue);
    }
    public static AssoInfoBase getoperationGroup(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"operationGroup");
    }
    public static void setoperationGroup(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"operationGroup",propertyValue);
    }
    public static String getoperationType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"operationType");
    }
    public static void setoperationType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"operationType",propertyValue);
    }
    public static Boolean gethasTypesetting(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"hasTypesetting");
    }
    public static void sethasTypesetting(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"hasTypesetting",propertyValue);
    }
    public static String getproductionWorkshop(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"productionWorkshop");
    }
    public static void setproductionWorkshop(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"productionWorkshop",propertyValue);
    }
    public static String gethasScrollPlan(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasScrollPlan");
    }
    public static void sethasScrollPlan(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasScrollPlan",propertyValue);
    }
    public static String getlayoutStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"layoutStatus");
    }
    public static void setlayoutStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"layoutStatus",propertyValue);
    }
    public static Date getlayoutPlanDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"layoutPlanDate");
    }
    public static void setlayoutPlanDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"layoutPlanDate",propertyValue);
    }
    public static String getblankingimport(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"blankingimport");
    }
    public static void setblankingimport(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"blankingimport",propertyValue);
    }
    public static String getmomrawbatch(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momrawbatch");
    }
    public static void setmomrawbatch(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momrawbatch",propertyValue);
    }
    public static String getworkshopSection(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"workshopSection");
    }
    public static void setworkshopSection(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"workshopSection",propertyValue);
    }
    public static String getssbjId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ssbjId");
    }
    public static void setssbjId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ssbjId",propertyValue);
    }
    public static String getmaterialImportStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"materialImportStatus");
    }
    public static void setmaterialImportStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"materialImportStatus",propertyValue);
    }
    public static Integer gettreatmentTotal(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"treatmentTotal");
    }
    public static void settreatmentTotal(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"treatmentTotal",propertyValue);
    }
    public static Integer gettreatmentPlanSum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"treatmentPlanSum");
    }
    public static void settreatmentPlanSum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"treatmentPlanSum",propertyValue);
    }
    public static Integer gettreatmentFinishSum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"treatmentFinishSum");
    }
    public static void settreatmentFinishSum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"treatmentFinishSum",propertyValue);
    }
    public static Integer getpressureTotal(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"pressureTotal");
    }
    public static void setpressureTotal(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"pressureTotal",propertyValue);
    }
    public static Integer getpressurePlanSum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"pressurePlanSum");
    }
    public static void setpressurePlanSum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"pressurePlanSum",propertyValue);
    }
    public static Integer getpressureFinishSum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"pressureFinishSum");
    }
    public static void setpressureFinishSum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"pressureFinishSum",propertyValue);
    }
    public static Integer getoilDrumTotal(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"oilDrumTotal");
    }
    public static void setoilDrumTotal(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"oilDrumTotal",propertyValue);
    }
    public static Integer getoilDrumPlanSum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"oilDrumPlanSum");
    }
    public static void setoilDrumPlanSum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"oilDrumPlanSum",propertyValue);
    }
    public static Integer getoilDrumFinishSum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"oilDrumFinishSum");
    }
    public static void setoilDrumFinishSum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"oilDrumFinishSum",propertyValue);
    }
    public static String getpartProductionType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"partProductionType");
    }
    public static void setpartProductionType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"partProductionType",propertyValue);
    }
    public static String getpartQualityType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"partQualityType");
    }
    public static void setpartQualityType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"partQualityType",propertyValue);
    }
    public static String gethasCreateBlanking(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasCreateBlanking");
    }
    public static void sethasCreateBlanking(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasCreateBlanking",propertyValue);
    }
    public static AssoInfoBase getqcProjectModelID(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"qcProjectModelID");
    }
    public static void setqcProjectModelID(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"qcProjectModelID",propertyValue);
    }
    public static String gethasModelRelation(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasModelRelation");
    }
    public static void sethasModelRelation(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasModelRelation",propertyValue);
    }
    public static String getelbowPlanStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"elbowPlanStatus");
    }
    public static void setelbowPlanStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"elbowPlanStatus",propertyValue);
    }
    public static String getkeynote(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"keynote");
    }
    public static void setkeynote(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"keynote",propertyValue);
    }
    public static String getpriority(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"priority");
    }
    public static void setpriority(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"priority",propertyValue);
    }
    public static String getholeAssemblyStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"holeAssemblyStatus");
    }
    public static void setholeAssemblyStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"holeAssemblyStatus",propertyValue);
    }
    public static String gethasHydraulic(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasHydraulic");
    }
    public static void sethasHydraulic(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasHydraulic",propertyValue);
    }
    public static String getmomAreaId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momAreaId");
    }
    public static void setmomAreaId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momAreaId",propertyValue);
    }
    public static String getmomXfAps(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momXfAps");
    }
    public static void setmomXfAps(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momXfAps",propertyValue);
    }
    public static AssoInfoBase getfactoryArea(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"factoryArea");
    }
    public static void setfactoryArea(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"factoryArea",propertyValue);
    }
    public static String getlongPipeDischarge(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"longPipeDischarge");
    }
    public static void setlongPipeDischarge(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"longPipeDischarge",propertyValue);
    }
    public static String getshortPipeDischarge(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"shortPipeDischarge");
    }
    public static void setshortPipeDischarge(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"shortPipeDischarge",propertyValue);
    }
    public static String getmaterialParseStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"materialParseStatus");
    }
    public static void setmaterialParseStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"materialParseStatus",propertyValue);
    }
    public static String getvirtualware(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"virtualware");
    }
    public static void setvirtualware(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"virtualware",propertyValue);
    }
    public static Integer gettotalRootsNumber(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"totalRootsNumber");
    }
    public static void settotalRootsNumber(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"totalRootsNumber",propertyValue);
    }
    public static Integer getimportRootsNumber(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"importRootsNumber");
    }
    public static void setimportRootsNumber(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"importRootsNumber",propertyValue);
    }
    public static String getassemblyPlanStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"assemblyPlanStatus");
    }
    public static void setassemblyPlanStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"assemblyPlanStatus",propertyValue);
    }
    public static String getapsSubmit(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"apsSubmit");
    }
    public static void setapsSubmit(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"apsSubmit",propertyValue);
    }
    public static String getcompilationStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"compilationStatus");
    }
    public static void setcompilationStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"compilationStatus",propertyValue);
    }
    public static String getcompiler(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"compiler");
    }
    public static void setcompiler(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"compiler",propertyValue);
    }
    public static Date getstartCompilationDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"startCompilationDate");
    }
    public static void setstartCompilationDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"startCompilationDate",propertyValue);
    }
    public static Date getendCompilationDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"endCompilationDate");
    }
    public static void setendCompilationDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"endCompilationDate",propertyValue);
    }
    public static String getparentOrderId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"parentOrderId");
    }
    public static void setparentOrderId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"parentOrderId",propertyValue);
    }
    public static String getmaterialPlan(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"materialPlan");
    }
    public static void setmaterialPlan(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"materialPlan",propertyValue);
    }
    public static String getcncPlan(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"cncPlan");
    }
    public static void setcncPlan(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"cncPlan",propertyValue);
    }
    public static String getplstatue(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"plstatue");
    }
    public static void setplstatue(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"plstatue",propertyValue);
    }
    public static String getyclstatue(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"yclstatue");
    }
    public static void setyclstatue(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"yclstatue",propertyValue);
    }
    public static String getupgradedLog(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"upgradedLog");
    }
    public static void setupgradedLog(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"upgradedLog",propertyValue);
    }
    public static String getblankingErrMsg(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"blankingErrMsg");
    }
    public static void setblankingErrMsg(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"blankingErrMsg",propertyValue);
    }
    public static String getorderStatusOs(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"orderStatusOs");
    }
    public static void setorderStatusOs(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"orderStatusOs",propertyValue);
    }
    public static String getDocumentCount(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"DocumentCount");
    }
    public static void setDocumentCount(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"DocumentCount",propertyValue);
    }
    public static String getIsGenerateFile(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"IsGenerateFile");
    }
    public static void setIsGenerateFile(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"IsGenerateFile",propertyValue);
    }
    public static String getQualityCertificateId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"QualityCertificateId");
    }
    public static void setQualityCertificateId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"QualityCertificateId",propertyValue);
    }
    public static String getcompileSsbjid(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"compileSsbjid");
    }
    public static void setcompileSsbjid(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"compileSsbjid",propertyValue);
    }
    public static String getisUpdatedVersion(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"isUpdatedVersion");
    }
    public static void setisUpdatedVersion(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"isUpdatedVersion",propertyValue);
    }
    public static String getsettlementType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"settlementType");
    }
    public static void setsettlementType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"settlementType",propertyValue);
    }
    public static String gethas3DParameters(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"has3DParameters");
    }
    public static void sethas3DParameters(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"has3DParameters",propertyValue);
    }
    public static String gethasParse(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasParse");
    }
    public static void sethasParse(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasParse",propertyValue);
    }
    public static Date getdispatchDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"dispatchDate");
    }
    public static void setdispatchDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"dispatchDate",propertyValue);
    }
    public static String getplanningStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"planningStatus");
    }
    public static void setplanningStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"planningStatus",propertyValue);
    }
    public static String getweldDiagram104(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"weldDiagram104");
    }
    public static void setweldDiagram104(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"weldDiagram104",propertyValue);
    }
    public static String getljqtSet(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ljqtSet");
    }
    public static void setljqtSet(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ljqtSet",propertyValue);
    }
    public static String getfinishWeldTs(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"finishWeldTs");
    }
    public static void setfinishWeldTs(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"finishWeldTs",propertyValue);
    }
    public static String getlineName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"lineName");
    }
    public static void setlineName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"lineName",propertyValue);
    }
    public static String getMonthlyProduct(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MonthlyProduct");
    }
    public static void setMonthlyProduct(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MonthlyProduct",propertyValue);
    }
    public static String getWorkshopDueDate(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"WorkshopDueDate");
    }
    public static void setWorkshopDueDate(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"WorkshopDueDate",propertyValue);
    }
    public static String getProductTypeLv1(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ProductTypeLv1");
    }
    public static void setProductTypeLv1(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ProductTypeLv1",propertyValue);
    }
    public static String getProductTypeLv2(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ProductTypeLv2");
    }
    public static void setProductTypeLv2(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ProductTypeLv2",propertyValue);
    }
    public static String getMaintainer(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"Maintainer");
    }
    public static void setMaintainer(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"Maintainer",propertyValue);
    }
    public static String getMaintenanceTime(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MaintenanceTime");
    }
    public static void setMaintenanceTime(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MaintenanceTime",propertyValue);
    }
}