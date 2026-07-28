package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.back.dgmomglhqysymsczxbzbg.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import java.util.Date;

public final class DGMOMGLSCZXBZBGUtils{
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
    public static AssoInfoBase getMomDispatchOrder(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomDispatchOrder");
    }
    public static void setMomDispatchOrder(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomDispatchOrder",propertyValue);
    }
    public static AssoInfoBase getMomDispatchOrderDetail(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomDispatchOrderDetail");
    }
    public static void setMomDispatchOrderDetail(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomDispatchOrderDetail",propertyValue);
    }
    public static AssoInfoBase getMomPartID(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomPartID");
    }
    public static void setMomPartID(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomPartID",propertyValue);
    }
    public static AssoInfoBase getMomPartOrder(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomPartOrder");
    }
    public static void setMomPartOrder(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomPartOrder",propertyValue);
    }
    public static AssoInfoBase getMomClassesId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomClassesId");
    }
    public static void setMomClassesId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomClassesId",propertyValue);
    }
    public static String getMomCompletedQuantNo(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomCompletedQuantNo");
    }
    public static void setMomCompletedQuantNo(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomCompletedQuantNo",propertyValue);
    }
    public static Date getMomEndTime(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"MomEndTime");
    }
    public static void setMomEndTime(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"MomEndTime",propertyValue);
    }
    public static String getMomDetailID(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDetailID");
    }
    public static void setMomDetailID(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomDetailID",propertyValue);
    }
    public static Integer getMomTotalHours(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomTotalHours");
    }
    public static void setMomTotalHours(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomTotalHours",propertyValue);
    }
    public static AssoInfoBase getMomDeviceId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomDeviceId");
    }
    public static void setMomDeviceId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomDeviceId",propertyValue);
    }
    public static String getUUID(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"UUID");
    }
    public static void setUUID(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"UUID",propertyValue);
    }
    public static IEntityDataCollection getDGMOMHQYBZBGDMXs(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"DGMOMHQYBZBGDMX");
    }
}