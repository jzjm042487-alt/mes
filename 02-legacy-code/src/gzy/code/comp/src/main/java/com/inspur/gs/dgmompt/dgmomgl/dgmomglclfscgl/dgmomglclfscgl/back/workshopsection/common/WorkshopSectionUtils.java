package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.workshopsection.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class WorkshopSectionUtils{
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
    public static AssoInfoBase getpartOrderPlanId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"partOrderPlanId");
    }
    public static void setpartOrderPlanId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"partOrderPlanId",propertyValue);
    }
    public static String getissuedStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"issuedStatus");
    }
    public static void setissuedStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"issuedStatus",propertyValue);
    }
    public static String getholeDigging(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"holeDigging");
    }
    public static void setholeDigging(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"holeDigging",propertyValue);
    }
    public static String getbuttJoint(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"buttJoint");
    }
    public static void setbuttJoint(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"buttJoint",propertyValue);
    }
    public static Integer getholeDiggingNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"holeDiggingNum");
    }
    public static void setholeDiggingNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"holeDiggingNum",propertyValue);
    }
    public static Integer getbuttJointNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"buttJointNum");
    }
    public static void setbuttJointNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"buttJointNum",propertyValue);
    }
    public static Integer getweldingJointTotalNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"weldingJointTotalNum");
    }
    public static void setweldingJointTotalNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"weldingJointTotalNum",propertyValue);
    }
    public static Integer gettubePanelTotalNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"tubePanelTotalNum");
    }
    public static void settubePanelTotalNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"tubePanelTotalNum",propertyValue);
    }
    public static String getmrl(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"mrl");
    }
    public static void setmrl(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"mrl",propertyValue);
    }
    public static String getspec(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"spec");
    }
    public static void setspec(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"spec",propertyValue);
    }
    public static IAdministrativeInfo getmomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"momCreateEdit");
    }
    public static void setmomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"momCreateEdit",propertyValue);
    }
    public static Boolean gethasDeleted(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"hasDeleted");
    }
    public static void sethasDeleted(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"hasDeleted",propertyValue);
    }
    public static String getmomWorkshopId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"momWorkshopId");
    }
    public static void setmomWorkshopId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"momWorkshopId",propertyValue);
    }
    public static Integer getblTotalNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"blTotalNum");
    }
    public static void setblTotalNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"blTotalNum",propertyValue);
    }
    public static Integer getfinishTotalNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"finishTotalNum");
    }
    public static void setfinishTotalNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"finishTotalNum",propertyValue);
    }
    public static Date getplanDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"planDate");
    }
    public static void setplanDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"planDate",propertyValue);
    }
    public static Date getfinishDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"finishDate");
    }
    public static void setfinishDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"finishDate",propertyValue);
    }
    public static String getgdhXf(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"gdhXf");
    }
    public static void setgdhXf(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"gdhXf",propertyValue);
    }
    public static String getworkGroupNames(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"workGroupNames");
    }
    public static void setworkGroupNames(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"workGroupNames",propertyValue);
    }
    public static Integer getissuedNum(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"issuedNum");
    }
    public static void setissuedNum(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"issuedNum",propertyValue);
    }
    public static String getredeliveryStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"redeliveryStatus");
    }
    public static void setredeliveryStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"redeliveryStatus",propertyValue);
    }
    public static Integer getaddWeldsNumber(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"addWeldsNumber");
    }
    public static void setaddWeldsNumber(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"addWeldsNumber",propertyValue);
    }
}