package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgjtwh.dgmomglhqywgjtwh.back.dgmomglhqywgjtwh.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import com.inspur.edp.common.commonudt.udt.attachmentinfo.attachmentinfo.entity.IAttachmentInfo;
import java.math.BigDecimal;
import java.util.Date;

public final class DGMOMGLHQYWGJTWHUtils{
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
    public static String getMombendCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MombendCode");
    }
    public static void setMombendCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MombendCode",propertyValue);
    }
    public static String getMombendName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MombendName");
    }
    public static void setMombendName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MombendName",propertyValue);
    }
    public static BigDecimal getMomLeftStrSecLength(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"MomLeftStrSecLength");
    }
    public static void setMomLeftStrSecLength(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"MomLeftStrSecLength",propertyValue);
    }
    public static BigDecimal getMomRightStrSecLength(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"MomRightStrSecLength");
    }
    public static void setMomRightStrSecLength(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"MomRightStrSecLength",propertyValue);
    }
    public static String getMomBendingRadius(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBendingRadius");
    }
    public static void setMomBendingRadius(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBendingRadius",propertyValue);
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
    public static IAttachmentInfo getMomDrawFileUP(IEntityData data){
        return (IAttachmentInfo)EntityDataUtils.getValue(data,"MomDrawFileUP");
    }
    public static void setMomDrawFileUP(IEntityData data,IAttachmentInfo propertyValue){
        EntityDataUtils.setValue(data,"MomDrawFileUP",propertyValue);
    }
    public static String getMomImg(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomImg");
    }
    public static void setMomImg(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomImg",propertyValue);
    }
    public static String getMomTemplateValue(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomTemplateValue");
    }
    public static void setMomTemplateValue(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomTemplateValue",propertyValue);
    }
}