package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.dgmomglljjcsjgxgl.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;

public final class DGMOMGLLJJCSJGXMXUtils{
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
    public static AssoInfoBase getMomProcessId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomProcessId");
    }
    public static void setMomProcessId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomProcessId",propertyValue);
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
    public static String getMomControlPoint(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomControlPoint");
    }
    public static void setMomControlPoint(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomControlPoint",propertyValue);
    }
    public static String getMomNotes(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomNotes");
    }
    public static void setMomNotes(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomNotes",propertyValue);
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
    public static Boolean getMomDataState(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomDataState",propertyValue);
    }
    public static String getWorkshopld(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"Workshopld");
    }
    public static void setWorkshopld(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"Workshopld",propertyValue);
    }
    public static String getMomSerialNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomSerialNumber");
    }
    public static void setMomSerialNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomSerialNumber",propertyValue);
    }
}