package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyblcn.dgmomglhqyblcn.back.dgmomglhqyblcn.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.math.BigDecimal;
import java.util.Date;

public final class DGMOMGLHQYBLCNUtils{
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
    public static String getMomMaterial(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomMaterial");
    }
    public static void setMomMaterial(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomMaterial",propertyValue);
    }
    public static BigDecimal getMomLowerLimitWallThickness(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"MomLowerLimitWallThickness");
    }
    public static void setMomLowerLimitWallThickness(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"MomLowerLimitWallThickness",propertyValue);
    }
    public static String getMomLowerLimitOperator(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomLowerLimitOperator");
    }
    public static void setMomLowerLimitOperator(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomLowerLimitOperator",propertyValue);
    }
    public static BigDecimal getMomUpperLimitWallThickness(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"MomUpperLimitWallThickness");
    }
    public static void setMomUpperLimitWallThickness(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"MomUpperLimitWallThickness",propertyValue);
    }
    public static String getMomUpperLimitOperator(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomUpperLimitOperator");
    }
    public static void setMomUpperLimitOperator(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomUpperLimitOperator",propertyValue);
    }
    public static Integer getMomSingleProcessingTime(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomSingleProcessingTime");
    }
    public static void setMomSingleProcessingTime(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomSingleProcessingTime",propertyValue);
    }
    public static Boolean getMomDataState(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomDataState",propertyValue);
    }
    public static IAdministrativeInfo getMomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreateEdit");
    }
    public static void setMomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreateEdit",propertyValue);
    }
    public static Integer getMomCapacity(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomCapacity");
    }
    public static void setMomCapacity(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomCapacity",propertyValue);
    }
    public static String getMomLineType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomLineType");
    }
    public static void setMomLineType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomLineType",propertyValue);
    }
    public static String getMomProcessingType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomProcessingType");
    }
    public static void setMomProcessingType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomProcessingType",propertyValue);
    }
    public static AssoInfoBase getMomMaterialnew(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomMaterialnew");
    }
    public static void setMomMaterialnew(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomMaterialnew",propertyValue);
    }
}