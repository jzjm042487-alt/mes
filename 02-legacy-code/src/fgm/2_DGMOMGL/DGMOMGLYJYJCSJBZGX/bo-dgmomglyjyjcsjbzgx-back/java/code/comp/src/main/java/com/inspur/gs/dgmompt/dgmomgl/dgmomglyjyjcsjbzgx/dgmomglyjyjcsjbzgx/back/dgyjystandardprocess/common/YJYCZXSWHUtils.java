package com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjbzgx.dgmomglyjyjcsjbzgx.back.dgyjystandardprocess.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.math.BigDecimal;

public final class YJYCZXSWHUtils{
    public static String getID(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ID");
    }
    public static void setID(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ID",propertyValue);
    }
    public static String getParentID(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ParentID");
    }
    public static void setParentID(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ParentID",propertyValue);
    }
    public static String getMomMaterialQuality(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomMaterialQuality");
    }
    public static void setMomMaterialQuality(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomMaterialQuality",propertyValue);
    }
    public static BigDecimal getMomWorkHourCoef(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"MomWorkHourCoef");
    }
    public static void setMomWorkHourCoef(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"MomWorkHourCoef",propertyValue);
    }
    public static IAdministrativeInfo getMomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreateEdit");
    }
    public static void setMomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreateEdit",propertyValue);
    }
    public static Boolean getMomDataState(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomDataState",propertyValue);
    }
    public static String getMomMaterialQualityids(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomMaterialQualityids");
    }
    public static void setMomMaterialQualityids(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomMaterialQualityids",propertyValue);
    }
}