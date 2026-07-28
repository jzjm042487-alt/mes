package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgjtwh.dgmomglhqywgjtwh.back.dgmomglhqyzdssc.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class DGMOMGLHQYZDSSCUtils{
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
    public static String getInstructorCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"InstructorCode");
    }
    public static void setInstructorCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"InstructorCode",propertyValue);
    }
    public static String getInstructorName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"InstructorName");
    }
    public static void setInstructorName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"InstructorName",propertyValue);
    }
    public static IAdministrativeInfo getCreateInfo(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"CreateInfo");
    }
    public static void setCreateInfo(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"CreateInfo",propertyValue);
    }
    public static AssoInfoBase getFlawDetection(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"FlawDetection");
    }
    public static void setFlawDetection(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"FlawDetection",propertyValue);
    }
    public static String getInstructorType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"InstructorType");
    }
    public static void setInstructorType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"InstructorType",propertyValue);
    }
    public static IEntityDataCollection getdatafiless(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"datafiles");
    }
}