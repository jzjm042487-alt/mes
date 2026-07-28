package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjjtwh.dgmomglhqyhjjtwh.back.dgmomglhqyhjjttk.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import com.inspur.edp.common.commonudt.udt.attachmentinfo.attachmentinfo.entity.IAttachmentInfo;
import java.util.Date;

public final class DGMOMGLHQYHJJTTKUtils{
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
    public static String getDiagramName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"DiagramName");
    }
    public static void setDiagramName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"DiagramName",propertyValue);
    }
    public static String getDiagramCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"DiagramCode");
    }
    public static void setDiagramCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"DiagramCode",propertyValue);
    }
    public static IAttachmentInfo getDiagramFileUP(IEntityData data){
        return (IAttachmentInfo)EntityDataUtils.getValue(data,"DiagramFileUP");
    }
    public static void setDiagramFileUP(IEntityData data,IAttachmentInfo propertyValue){
        EntityDataUtils.setValue(data,"DiagramFileUP",propertyValue);
    }
    public static String getDiagramFileimg(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"DiagramFileimg");
    }
    public static void setDiagramFileimg(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"DiagramFileimg",propertyValue);
    }
    public static Boolean getMomISendVal(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomISendVal");
    }
    public static void setMomISendVal(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomISendVal",propertyValue);
    }
    public static IAdministrativeInfo getMomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreateEdit");
    }
    public static void setMomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreateEdit",propertyValue);
    }
    public static Boolean getMomlsAbandon(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomlsAbandon");
    }
    public static void setMomlsAbandon(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomlsAbandon",propertyValue);
    }
    public static Boolean getMomDataState(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomDataState",propertyValue);
    }
    public static String getMomTemplateValue(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomTemplateValue");
    }
    public static void setMomTemplateValue(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomTemplateValue",propertyValue);
    }
}