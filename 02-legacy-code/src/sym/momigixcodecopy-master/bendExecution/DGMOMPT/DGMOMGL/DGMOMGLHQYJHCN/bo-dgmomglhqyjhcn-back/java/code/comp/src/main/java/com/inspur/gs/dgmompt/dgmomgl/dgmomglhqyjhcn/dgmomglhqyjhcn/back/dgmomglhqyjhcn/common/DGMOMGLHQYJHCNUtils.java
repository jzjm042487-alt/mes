package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyjhcn.dgmomglhqyjhcn.back.dgmomglhqyjhcn.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.math.BigDecimal;
import java.util.Date;

public final class DGMOMGLHQYJHCNUtils{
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
    public static Integer getMomHeadNumber(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomHeadNumber");
    }
    public static void setMomHeadNumber(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomHeadNumber",propertyValue);
    }
    public static Integer getMomSingleHeadWeldTime(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomSingleHeadWeldTime");
    }
    public static void setMomSingleHeadWeldTime(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomSingleHeadWeldTime",propertyValue);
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
    public static BigDecimal getMomRangeUpper(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"MomRangeUpper");
    }
    public static void setMomRangeUpper(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"MomRangeUpper",propertyValue);
    }
    public static BigDecimal getMomRangeLower(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"MomRangeLower");
    }
    public static void setMomRangeLower(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"MomRangeLower",propertyValue);
    }
    public static String getMomRangeUpperOperator(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomRangeUpperOperator");
    }
    public static void setMomRangeUpperOperator(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomRangeUpperOperator",propertyValue);
    }
    public static String getMomRangeLowerOperator(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomRangeLowerOperator");
    }
    public static void setMomRangeLowerOperator(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomRangeLowerOperator",propertyValue);
    }
}