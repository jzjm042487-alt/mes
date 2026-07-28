package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.qcperformdoc.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.udt.attachmentinfo.attachmentinfo.entity.IAttachmentInfo;
import java.util.Date;

public final class QcPerformDocUtils{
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
    public static IAttachmentInfo getattachmentInfo(IEntityData data){
        return (IAttachmentInfo)EntityDataUtils.getValue(data,"attachmentInfo");
    }
    public static void setattachmentInfo(IEntityData data,IAttachmentInfo propertyValue){
        EntityDataUtils.setValue(data,"attachmentInfo",propertyValue);
    }
    public static String getweldQcTaskId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"weldQcTaskId");
    }
    public static void setweldQcTaskId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"weldQcTaskId",propertyValue);
    }
    public static String gethasDeleted(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasDeleted");
    }
    public static void sethasDeleted(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasDeleted",propertyValue);
    }
    public static String getcurUser(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"curUser");
    }
    public static void setcurUser(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"curUser",propertyValue);
    }
}