package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentbatchorder.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.math.BigDecimal;
import java.util.Date;

public final class componentBatchOrderUtils{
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
    public static String getbatchNo(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"batchNo");
    }
    public static void setbatchNo(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"batchNo",propertyValue);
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
    public static Integer getcomponetOrderQty(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"componetOrderQty");
    }
    public static void setcomponetOrderQty(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"componetOrderQty",propertyValue);
    }
    public static String getbeginDate(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"beginDate");
    }
    public static void setbeginDate(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"beginDate",propertyValue);
    }
    public static String getendDate(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"endDate");
    }
    public static void setendDate(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"endDate",propertyValue);
    }
    public static String getorderType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"orderType");
    }
    public static void setorderType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"orderType",propertyValue);
    }
    public static String gethasReplenishmented(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasReplenishmented");
    }
    public static void sethasReplenishmented(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasReplenishmented",propertyValue);
    }
    public static AssoInfoBase getcomponentOrderId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"componentOrderId");
    }
    public static void setcomponentOrderId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"componentOrderId",propertyValue);
    }
    public static String getbatchOrCombined(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"batchOrCombined");
    }
    public static void setbatchOrCombined(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"batchOrCombined",propertyValue);
    }
    public static String getcomponentOrderIds(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"componentOrderIds");
    }
    public static void setcomponentOrderIds(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"componentOrderIds",propertyValue);
    }
    public static String getorderStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"orderStatus");
    }
    public static void setorderStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"orderStatus",propertyValue);
    }
    public static String getMomWorkshopld(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomWorkshopld");
    }
    public static void setMomWorkshopld(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomWorkshopld",propertyValue);
    }
    public static String gethasSynchronized(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasSynchronized");
    }
    public static void sethasSynchronized(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasSynchronized",propertyValue);
    }
    public static String getnoneSyncReason(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"noneSyncReason");
    }
    public static void setnoneSyncReason(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"noneSyncReason",propertyValue);
    }
    public static String getseqNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"seqNumber");
    }
    public static void setseqNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"seqNumber",propertyValue);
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
    public static Boolean gethasDeleted(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"hasDeleted");
    }
    public static void sethasDeleted(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"hasDeleted",propertyValue);
    }
    public static IAdministrativeInfo getMomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreateEdit");
    }
    public static void setMomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreateEdit",propertyValue);
    }
    public static String gethasIssued(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasIssued");
    }
    public static void sethasIssued(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasIssued",propertyValue);
    }
    public static AssoInfoBase getpartOrderPlanId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"partOrderPlanId");
    }
    public static void setpartOrderPlanId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"partOrderPlanId",propertyValue);
    }
    public static AssoInfoBase getmaterialId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"materialId");
    }
    public static void setmaterialId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"materialId",propertyValue);
    }
    public static String getssbjGuid(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ssbjGuid");
    }
    public static void setssbjGuid(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ssbjGuid",propertyValue);
    }
    public static AssoInfoBase getcomponentGid(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"componentGid");
    }
    public static void setcomponentGid(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"componentGid",propertyValue);
    }
    public static String getcomponentPgid(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"componentPgid");
    }
    public static void setcomponentPgid(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"componentPgid",propertyValue);
    }
    public static String getcraftFileNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"craftFileNumber");
    }
    public static void setcraftFileNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"craftFileNumber",propertyValue);
    }
    public static String getlayoutStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"layoutStatus");
    }
    public static void setlayoutStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"layoutStatus",propertyValue);
    }
    public static AssoInfoBase getpartTypeId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"partTypeId");
    }
    public static void setpartTypeId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"partTypeId",propertyValue);
    }
    public static AssoInfoBase gettubePanel(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"tubePanel");
    }
    public static void settubePanel(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"tubePanel",propertyValue);
    }
    public static AssoInfoBase getworkGroupId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"workGroupId");
    }
    public static void setworkGroupId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"workGroupId",propertyValue);
    }
    public static AssoInfoBase gettubePanelLv(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"tubePanelLv");
    }
    public static void settubePanelLv(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"tubePanelLv",propertyValue);
    }
    public static AssoInfoBase getworkshopSectionId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"workshopSectionId");
    }
    public static void setworkshopSectionId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"workshopSectionId",propertyValue);
    }
    public static String getsectionStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"sectionStatus");
    }
    public static void setsectionStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"sectionStatus",propertyValue);
    }
    public static String getMomDischargeId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDischargeId");
    }
    public static void setMomDischargeId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomDischargeId",propertyValue);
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
    public static String getmaterial(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"material");
    }
    public static void setmaterial(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"material",propertyValue);
    }
    public static String getspecification(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"specification");
    }
    public static void setspecification(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"specification",propertyValue);
    }
    public static BigDecimal getlengthNum(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"lengthNum");
    }
    public static void setlengthNum(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"lengthNum",propertyValue);
    }
    public static String getleftPolish(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"leftPolish");
    }
    public static void setleftPolish(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"leftPolish",propertyValue);
    }
    public static String getleftChamfer(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"leftChamfer");
    }
    public static void setleftChamfer(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"leftChamfer",propertyValue);
    }
    public static String getleftInsideBoring(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"leftInsideBoring");
    }
    public static void setleftInsideBoring(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"leftInsideBoring",propertyValue);
    }
    public static String getleftWeld(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"leftWeld");
    }
    public static void setleftWeld(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"leftWeld",propertyValue);
    }
    public static String getrightPolish(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"rightPolish");
    }
    public static void setrightPolish(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"rightPolish",propertyValue);
    }
    public static String getrightChamfer(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"rightChamfer");
    }
    public static void setrightChamfer(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"rightChamfer",propertyValue);
    }
    public static String getrightInsideBoring(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"rightInsideBoring");
    }
    public static void setrightInsideBoring(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"rightInsideBoring",propertyValue);
    }
    public static String getrightWeld(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"rightWeld");
    }
    public static void setrightWeld(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"rightWeld",propertyValue);
    }
    public static String getleftNecking(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"leftNecking");
    }
    public static void setleftNecking(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"leftNecking",propertyValue);
    }
    public static String getrightNecking(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"rightNecking");
    }
    public static void setrightNecking(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"rightNecking",propertyValue);
    }
    public static BigDecimal getoutDiameter(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"outDiameter");
    }
    public static void setoutDiameter(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"outDiameter",propertyValue);
    }
    public static BigDecimal getwallThickness(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"wallThickness");
    }
    public static void setwallThickness(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"wallThickness",propertyValue);
    }
    public static String getljlb(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ljlb");
    }
    public static void setljlb(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ljlb",propertyValue);
    }
    public static String getleftChamferAngle(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"leftChamferAngle");
    }
    public static void setleftChamferAngle(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"leftChamferAngle",propertyValue);
    }
    public static String getrightChamferAngle(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"rightChamferAngle");
    }
    public static void setrightChamferAngle(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"rightChamferAngle",propertyValue);
    }
    public static String getcdpandxpstaue(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"cdpandxpstaue");
    }
    public static void setcdpandxpstaue(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"cdpandxpstaue",propertyValue);
    }
    public static String getgenerateProductList(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"generateProductList");
    }
    public static void setgenerateProductList(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"generateProductList",propertyValue);
    }
    public static String getstartStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"startStatus");
    }
    public static void setstartStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"startStatus",propertyValue);
    }
    public static String getjxdkpkxs(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"jxdkpkxs");
    }
    public static void setjxdkpkxs(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"jxdkpkxs",propertyValue);
    }
    public static String getgddkpkxs(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"gddkpkxs");
    }
    public static void setgddkpkxs(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"gddkpkxs",propertyValue);
    }
    public static String gethasBend(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasBend");
    }
    public static void sethasBend(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasBend",propertyValue);
    }
    public static String getmomStockDemand(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momStockDemand");
    }
    public static void setmomStockDemand(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momStockDemand",propertyValue);
    }
    public static String getybsyStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ybsyStatus");
    }
    public static void setybsyStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ybsyStatus",propertyValue);
    }
    public static String getvalueRatio(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"valueRatio");
    }
    public static void setvalueRatio(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"valueRatio",propertyValue);
    }
    public static String getoperationSequence(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"operationSequence");
    }
    public static void setoperationSequence(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"operationSequence",propertyValue);
    }
    public static Integer getdcsProductionSchedule(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"dcsProductionSchedule");
    }
    public static void setdcsProductionSchedule(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"dcsProductionSchedule",propertyValue);
    }
    public static String getzpProductionStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"zpProductionStatus");
    }
    public static void setzpProductionStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"zpProductionStatus",propertyValue);
    }
    public static String getmomLevelCodeCJ(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momLevelCodeCJ");
    }
    public static void setmomLevelCodeCJ(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momLevelCodeCJ",propertyValue);
    }
    public static String getmergeLength(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"mergeLength");
    }
    public static void setmergeLength(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"mergeLength",propertyValue);
    }
    public static String getcncPlan(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"cncPlan");
    }
    public static void setcncPlan(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"cncPlan",propertyValue);
    }
    public static String getpbstyle(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"pbstyle");
    }
    public static void setpbstyle(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"pbstyle",propertyValue);
    }
    public static String getpbbl(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"pbbl");
    }
    public static void setpbbl(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"pbbl",propertyValue);
    }
    public static String getmomby11(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momby11");
    }
    public static void setmomby11(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momby11",propertyValue);
    }
    public static String getmomby12(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momby12");
    }
    public static void setmomby12(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momby12",propertyValue);
    }
    public static String getmomby13(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momby13");
    }
    public static void setmomby13(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momby13",propertyValue);
    }
    public static String getmomby14(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momby14");
    }
    public static void setmomby14(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momby14",propertyValue);
    }
    public static String getmomby15(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momby15");
    }
    public static void setmomby15(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momby15",propertyValue);
    }
    public static String getmomby16(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momby16");
    }
    public static void setmomby16(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momby16",propertyValue);
    }
    public static String getmomby17(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momby17");
    }
    public static void setmomby17(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momby17",propertyValue);
    }
    public static String getmomby18(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momby18");
    }
    public static void setmomby18(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momby18",propertyValue);
    }
    public static String getmomby19(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momby19");
    }
    public static void setmomby19(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momby19",propertyValue);
    }
    public static String getmomby20(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momby20");
    }
    public static void setmomby20(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momby20",propertyValue);
    }
}