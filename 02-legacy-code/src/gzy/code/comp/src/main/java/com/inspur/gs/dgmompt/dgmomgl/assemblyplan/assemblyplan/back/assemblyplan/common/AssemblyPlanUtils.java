package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.assemblyplan.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class AssemblyPlanUtils{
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
    public static String getlineId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"lineId");
    }
    public static void setlineId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"lineId",propertyValue);
    }
    public static Integer getdailyDischargeNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"dailyDischargeNum");
    }
    public static void setdailyDischargeNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"dailyDischargeNum",propertyValue);
    }
    public static String getlineName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"lineName");
    }
    public static void setlineName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"lineName",propertyValue);
    }
    public static AssoInfoBase getcomponentOrderId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"componentOrderId");
    }
    public static void setcomponentOrderId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"componentOrderId",propertyValue);
    }
    public static Date getcurrentDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"currentDate");
    }
    public static void setcurrentDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"currentDate",propertyValue);
    }
    public static Date getbeginDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"beginDate");
    }
    public static void setbeginDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"beginDate",propertyValue);
    }
    public static Date getendDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"endDate");
    }
    public static void setendDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"endDate",propertyValue);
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
    public static String getproductionStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"productionStatus");
    }
    public static void setproductionStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"productionStatus",propertyValue);
    }
    public static Integer getreportNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"reportNum");
    }
    public static void setreportNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"reportNum",propertyValue);
    }
    public static String getgenerateType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"generateType");
    }
    public static void setgenerateType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"generateType",propertyValue);
    }
}