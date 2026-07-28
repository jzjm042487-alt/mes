package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.dgmomglsymwtqdfk104.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import com.inspur.edp.common.commonudt.billstate.entity.IBillState;
import com.inspur.edp.common.commonudt.processinstance.entity.IProcessInstance;
import java.util.Date;

public final class DGMOMGLSYMWTQDFK104Utils{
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
    public static IBillState getBillStatus(IEntityData data){
        return (IBillState)EntityDataUtils.getValue(data,"BillStatus");
    }
    public static void setBillStatus(IEntityData data,IBillState propertyValue){
        EntityDataUtils.setValue(data,"BillStatus",propertyValue);
    }
    public static IProcessInstance getProcessInstance(IEntityData data){
        return (IProcessInstance)EntityDataUtils.getValue(data,"ProcessInstance");
    }
    public static void setProcessInstance(IEntityData data,IProcessInstance propertyValue){
        EntityDataUtils.setValue(data,"ProcessInstance",propertyValue);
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
    public static AssoInfoBase getMomWorkshopId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomWorkshopId");
    }
    public static void setMomWorkshopId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomWorkshopId",propertyValue);
    }
    public static String getMomCodeNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomCodeNumber");
    }
    public static void setMomCodeNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomCodeNumber",propertyValue);
    }
    public static String getMomJobNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomJobNumber");
    }
    public static void setMomJobNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomJobNumber",propertyValue);
    }
    public static String getMomPartNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomPartNumber");
    }
    public static void setMomPartNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomPartNumber",propertyValue);
    }
    public static String getInspectionProcess(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"InspectionProcess");
    }
    public static void setInspectionProcess(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"InspectionProcess",propertyValue);
    }
    public static String getProblemDescription(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ProblemDescription");
    }
    public static void setProblemDescription(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ProblemDescription",propertyValue);
    }
    public static String getMomChecker(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomChecker");
    }
    public static void setMomChecker(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomChecker",propertyValue);
    }
    public static Date getMomCheckTime(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"MomCheckTime");
    }
    public static void setMomCheckTime(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"MomCheckTime",propertyValue);
    }
    public static Date getMomConfirmTime(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"MomConfirmTime");
    }
    public static void setMomConfirmTime(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"MomConfirmTime",propertyValue);
    }
    public static String getMomConfirmUser(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomConfirmUser");
    }
    public static void setMomConfirmUser(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomConfirmUser",propertyValue);
    }
    public static String getHandlingSituation(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"HandlingSituation");
    }
    public static void setHandlingSituation(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"HandlingSituation",propertyValue);
    }
    public static String getCJShortName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"CJShortName");
    }
    public static void setCJShortName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"CJShortName",propertyValue);
    }
    public static String getRectificationMeasures(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"RectificationMeasures");
    }
    public static void setRectificationMeasures(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"RectificationMeasures",propertyValue);
    }
    public static IEntityDataCollection getPictureBefores(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"PictureBefore");
    }
    public static IEntityDataCollection getPictureAfters(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"PictureAfter");
    }
}