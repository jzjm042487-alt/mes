package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.back.dgmomglsymxtsjsbtz.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import com.inspur.edp.common.commonudt.billstate.entity.IBillState;
import com.inspur.edp.common.commonudt.processinstance.entity.IProcessInstance;
import java.math.BigDecimal;
import java.util.Date;

public final class DGMOMGLSYMXTSJSBTZUtils{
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
    public static IBillState getBillStatus(IEntityData data){
        return (IBillState)EntityDataUtils.getValue(data,"BillStatus");
    }
    public static void setBillStatus(IEntityData data,IBillState propertyValue){
        EntityDataUtils.setValue(data,"BillStatus",propertyValue);
    }
    public static IProcessInstance getProcessInstance(IEntityData data){
        return (IProcessInstance)EntityDataUtils.getValue(data,"ProcessInstance");
    }
    public static void setProcessInstance(IEntityData data,IProcessInstance propertyValue){
        EntityDataUtils.setValue(data,"ProcessInstance",propertyValue);
    }
    public static String getMomEquipmentNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomEquipmentNumber");
    }
    public static void setMomEquipmentNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomEquipmentNumber",propertyValue);
    }
    public static String getMomEquipmentName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomEquipmentName");
    }
    public static void setMomEquipmentName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomEquipmentName",propertyValue);
    }
    public static String getMomSpecificationModel(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomSpecificationModel");
    }
    public static void setMomSpecificationModel(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomSpecificationModel",propertyValue);
    }
    public static String getMomTypeNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomTypeNumber");
    }
    public static void setMomTypeNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomTypeNumber",propertyValue);
    }
    public static String getMomTypeName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomTypeName");
    }
    public static void setMomTypeName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomTypeName",propertyValue);
    }
    public static String getMomEquipmentPrimarySecondary(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomEquipmentPrimarySecondary");
    }
    public static void setMomEquipmentPrimarySecondary(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomEquipmentPrimarySecondary",propertyValue);
    }
    public static String getMomFunctionLocation(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomFunctionLocation");
    }
    public static void setMomFunctionLocation(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomFunctionLocation",propertyValue);
    }
    public static String getMomInstallationLocation(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomInstallationLocation");
    }
    public static void setMomInstallationLocation(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomInstallationLocation",propertyValue);
    }
    public static AssoInfoBase getMomWorkshop(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomWorkshop");
    }
    public static void setMomWorkshop(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomWorkshop",propertyValue);
    }
    public static String getMomDepartmentCharge(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDepartmentCharge");
    }
    public static void setMomDepartmentCharge(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomDepartmentCharge",propertyValue);
    }
    public static String getMomSupplier(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomSupplier");
    }
    public static void setMomSupplier(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomSupplier",propertyValue);
    }
    public static String getMomDateManufacture(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDateManufacture");
    }
    public static void setMomDateManufacture(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomDateManufacture",propertyValue);
    }
    public static String getMomDeviceStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDeviceStatus");
    }
    public static void setMomDeviceStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomDeviceStatus",propertyValue);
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
    public static IAdministrativeInfo getMomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreateEdit");
    }
    public static void setMomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreateEdit",propertyValue);
    }
    public static String getMomlsAbandon(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomlsAbandon");
    }
    public static void setMomlsAbandon(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomlsAbandon",propertyValue);
    }
    public static String getMomDataState(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomDataState",propertyValue);
    }
    public static String getMomRemarks(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomRemarks");
    }
    public static void setMomRemarks(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomRemarks",propertyValue);
    }
    public static AssoInfoBase getMomOrgMy(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomOrgMy");
    }
    public static void setMomOrgMy(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomOrgMy",propertyValue);
    }
    public static Boolean getMomBy11(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomBy11");
    }
    public static void setMomBy11(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomBy11",propertyValue);
    }
    public static String getMomUpdateUser(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomUpdateUser");
    }
    public static void setMomUpdateUser(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomUpdateUser",propertyValue);
    }
    public static AssoInfoBase getMomproductionine(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"Momproductionine");
    }
    public static void setMomproductionine(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"Momproductionine",propertyValue);
    }
    public static String getMomEnableStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomEnableStatus");
    }
    public static void setMomEnableStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomEnableStatus",propertyValue);
    }
    public static String getMomEquipment(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomEquipment");
    }
    public static void setMomEquipment(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomEquipment",propertyValue);
    }
    public static String getMomEquipmentSize(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomEquipmentSize");
    }
    public static void setMomEquipmentSize(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomEquipmentSize",propertyValue);
    }
    public static AssoInfoBase getMomInstallationSitePlace(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomInstallationSitePlace");
    }
    public static void setMomInstallationSitePlace(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomInstallationSitePlace",propertyValue);
    }
    public static AssoInfoBase getMomLationSiteJob(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomLationSiteJob");
    }
    public static void setMomLationSiteJob(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomLationSiteJob",propertyValue);
    }
    public static BigDecimal getMomHeatLength(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"MomHeatLength");
    }
    public static void setMomHeatLength(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"MomHeatLength",propertyValue);
    }
    public static BigDecimal getMomHeatHeight(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"MomHeatHeight");
    }
    public static void setMomHeatHeight(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"MomHeatHeight",propertyValue);
    }
    public static BigDecimal getMomHeatWidth(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"MomHeatWidth");
    }
    public static void setMomHeatWidth(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"MomHeatWidth",propertyValue);
    }
    public static BigDecimal getMomMaxiWeighing(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"MomMaxiWeighing");
    }
    public static void setMomMaxiWeighing(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"MomMaxiWeighing",propertyValue);
    }
    public static IEntityDataCollection getsbcnxqs(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"sbcnxq");
    }
}