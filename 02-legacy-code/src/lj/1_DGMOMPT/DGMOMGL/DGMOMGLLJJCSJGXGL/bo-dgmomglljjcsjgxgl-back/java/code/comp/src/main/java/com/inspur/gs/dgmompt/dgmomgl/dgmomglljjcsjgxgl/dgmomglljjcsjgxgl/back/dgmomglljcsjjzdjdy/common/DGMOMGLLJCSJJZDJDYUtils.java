package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.dgmomglljcsjjzdjdy.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class DGMOMGLLJCSJJZDJDYUtils{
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
    public static String getMomType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomType");
    }
    public static void setMomType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomType",propertyValue);
    }
    public static String getMomNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomNumber");
    }
    public static void setMomNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomNumber",propertyValue);
    }
    public static String getMomGrade(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomGrade");
    }
    public static void setMomGrade(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomGrade",propertyValue);
    }
    public static String getMomTonnageUnivalent(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomTonnageUnivalent");
    }
    public static void setMomTonnageUnivalent(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomTonnageUnivalent",propertyValue);
    }
    public static AssoInfoBase getMomEffectiveWorkshop(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomEffectiveWorkshop");
    }
    public static void setMomEffectiveWorkshop(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomEffectiveWorkshop",propertyValue);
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
    public static IEntityDataCollection getDGMOMGLLJCSJGPLXs(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"DGMOMGLLJCSJGPLX");
    }
}