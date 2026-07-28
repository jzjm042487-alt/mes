package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyzpcn.dgmomglhqyzpcn.back.dgmomglhqyzpcn.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class DGMOMGLHQYZPCNUtils{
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
    public static Integer getMomLowerLimitTurns(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomLowerLimitTurns");
    }
    public static void setMomLowerLimitTurns(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomLowerLimitTurns",propertyValue);
    }
    public static String getMomLowerLimitOperator(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomLowerLimitOperator");
    }
    public static void setMomLowerLimitOperator(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomLowerLimitOperator",propertyValue);
    }
    public static Integer getMomUpperLimitTurns(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomUpperLimitTurns");
    }
    public static void setMomUpperLimitTurns(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomUpperLimitTurns",propertyValue);
    }
    public static String getMomUpperLimitOperator(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomUpperLimitOperator");
    }
    public static void setMomUpperLimitOperator(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomUpperLimitOperator",propertyValue);
    }
    public static Integer getMomWeldingScreensNumber(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomWeldingScreensNumber");
    }
    public static void setMomWeldingScreensNumber(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomWeldingScreensNumber",propertyValue);
    }
    public static Integer getMomSingleScreenTime(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomSingleScreenTime");
    }
    public static void setMomSingleScreenTime(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomSingleScreenTime",propertyValue);
    }
    public static String getMomDataState(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,String propertyValue){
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
}