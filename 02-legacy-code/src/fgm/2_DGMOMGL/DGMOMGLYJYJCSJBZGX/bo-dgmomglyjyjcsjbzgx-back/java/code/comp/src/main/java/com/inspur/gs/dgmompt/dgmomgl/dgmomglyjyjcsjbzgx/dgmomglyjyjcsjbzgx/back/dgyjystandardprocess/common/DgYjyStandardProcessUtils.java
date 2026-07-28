package com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjbzgx.dgmomglyjyjcsjbzgx.back.dgyjystandardprocess.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class DgYjyStandardProcessUtils{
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
    public static AssoInfoBase getMomAffiliatedFactory(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomAffiliatedFactory");
    }
    public static void setMomAffiliatedFactory(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomAffiliatedFactory",propertyValue);
    }
    public static String getMomProcessType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomProcessType");
    }
    public static void setMomProcessType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomProcessType",propertyValue);
    }
    public static String getMomProcessCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomProcessCode");
    }
    public static void setMomProcessCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomProcessCode",propertyValue);
    }
    public static String getMomProcessName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomProcessName");
    }
    public static void setMomProcessName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomProcessName",propertyValue);
    }
    public static String getMomProcessContent(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomProcessContent");
    }
    public static void setMomProcessContent(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomProcessContent",propertyValue);
    }
    public static AssoInfoBase getMomTypeOfWork(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomTypeOfWork");
    }
    public static void setMomTypeOfWork(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomTypeOfWork",propertyValue);
    }
    public static AssoInfoBase getMomDeviceType(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomDeviceType");
    }
    public static void setMomDeviceType(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomDeviceType",propertyValue);
    }
    public static String getMomHeatTreatmentType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomHeatTreatmentType");
    }
    public static void setMomHeatTreatmentType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomHeatTreatmentType",propertyValue);
    }
    public static String getMomControlPoint(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomControlPoint");
    }
    public static void setMomControlPoint(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomControlPoint",propertyValue);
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
    public static Boolean getMomDataState(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomDataState",propertyValue);
    }
    public static String getMomTubeCutting(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomTubeCutting");
    }
    public static void setMomTubeCutting(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomTubeCutting",propertyValue);
    }
    public static String getMomISProcessType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomISProcessType");
    }
    public static void setMomISProcessType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomISProcessType",propertyValue);
    }
    public static AssoInfoBase getMomTeam(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomTeam");
    }
    public static void setMomTeam(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomTeam",propertyValue);
    }
    public static String getMomProconfig(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomProconfig");
    }
    public static void setMomProconfig(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomProconfig",propertyValue);
    }
    public static String getMomProcessWeight(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomProcessWeight");
    }
    public static void setMomProcessWeight(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomProcessWeight",propertyValue);
    }
    public static IEntityDataCollection getDgYjyProcessTimes(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"DgYjyProcessTime");
    }
    public static IEntityDataCollection getYJYCZXSWHs(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"YJYCZXSWH");
    }
}