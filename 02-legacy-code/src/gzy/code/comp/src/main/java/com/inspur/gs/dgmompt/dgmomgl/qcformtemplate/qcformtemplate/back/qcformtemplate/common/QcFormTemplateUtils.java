package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.qcformtemplate.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class QcFormTemplateUtils{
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
    public static String getname(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"name");
    }
    public static void setname(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"name",propertyValue);
    }
    public static String getperformType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"performType");
    }
    public static void setperformType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"performType",propertyValue);
    }
    public static AssoInfoBase getflawDetecTypeId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"flawDetecTypeId");
    }
    public static void setflawDetecTypeId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"flawDetecTypeId",propertyValue);
    }
    public static String getflawDetecTypeName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"flawDetecTypeName");
    }
    public static void setflawDetecTypeName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"flawDetecTypeName",propertyValue);
    }
    public static String getpartTypeId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"partTypeId");
    }
    public static void setpartTypeId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"partTypeId",propertyValue);
    }
    public static String getpartTypeName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"partTypeName");
    }
    public static void setpartTypeName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"partTypeName",propertyValue);
    }
    public static String getremark(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"remark");
    }
    public static void setremark(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"remark",propertyValue);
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
    public static String gethasDisable(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasDisable");
    }
    public static void sethasDisable(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasDisable",propertyValue);
    }
    public static String getapprovalSignature(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"approvalSignature");
    }
    public static void setapprovalSignature(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"approvalSignature",propertyValue);
    }
    public static String getreportUrl(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"reportUrl");
    }
    public static void setreportUrl(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"reportUrl",propertyValue);
    }
    public static String gethasDisplay(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasDisplay");
    }
    public static void sethasDisplay(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasDisplay",propertyValue);
    }
    public static String gethasArchive(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasArchive");
    }
    public static void sethasArchive(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasArchive",propertyValue);
    }
}