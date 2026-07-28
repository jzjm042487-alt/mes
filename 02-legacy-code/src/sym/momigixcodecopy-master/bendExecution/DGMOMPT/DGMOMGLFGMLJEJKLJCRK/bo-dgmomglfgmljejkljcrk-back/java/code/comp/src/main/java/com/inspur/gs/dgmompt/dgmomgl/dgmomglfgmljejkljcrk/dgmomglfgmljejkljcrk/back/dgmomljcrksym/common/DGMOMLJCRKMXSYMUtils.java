package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.back.dgmomljcrksym.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class DGMOMLJCRKMXSYMUtils{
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
    public static AssoInfoBase getMomPartList(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomPartList");
    }
    public static void setMomPartList(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomPartList",propertyValue);
    }
    public static Integer getMomCurrentInventory(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomCurrentInventory");
    }
    public static void setMomCurrentInventory(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomCurrentInventory",propertyValue);
    }
    public static AssoInfoBase getMomGoodsAllocation(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomGoodsAllocation");
    }
    public static void setMomGoodsAllocation(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomGoodsAllocation",propertyValue);
    }
    public static AssoInfoBase getMomReservoirArea(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomReservoirArea");
    }
    public static void setMomReservoirArea(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomReservoirArea",propertyValue);
    }
    public static Integer getMomNumber(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomNumber");
    }
    public static void setMomNumber(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomNumber",propertyValue);
    }
    public static String getMomBoxNo(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBoxNo");
    }
    public static void setMomBoxNo(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBoxNo",propertyValue);
    }
    public static String getMomNotes(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomNotes");
    }
    public static void setMomNotes(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomNotes",propertyValue);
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
    public static String getMomRedRush(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomRedRush");
    }
    public static void setMomRedRush(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomRedRush",propertyValue);
    }
    public static Date getMomlnOrOutBoundTime(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"MomlnOrOutBoundTime");
    }
    public static void setMomlnOrOutBoundTime(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"MomlnOrOutBoundTime",propertyValue);
    }
    public static String getMomFlag(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomFlag");
    }
    public static void setMomFlag(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomFlag",propertyValue);
    }
}