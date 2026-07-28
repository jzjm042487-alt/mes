package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybcglgl.dgmomglhqybcglgl.back.dgmomhqybcgl.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import com.inspur.edp.common.commonudt.billstate.entity.IBillState;
import com.inspur.edp.common.commonudt.processinstance.entity.IProcessInstance;
import java.util.Date;

public final class DGMOMHQYBCGLUtils{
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
    public static String getMomClassesCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomClassesCode");
    }
    public static void setMomClassesCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomClassesCode",propertyValue);
    }
    public static String getMomClassesName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomClassesName");
    }
    public static void setMomClassesName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomClassesName",propertyValue);
    }
    public static Date getMomAttendanceStart(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"MomAttendanceStart");
    }
    public static void setMomAttendanceStart(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"MomAttendanceStart",propertyValue);
    }
    public static Date getMomAttendanceEnd(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"MomAttendanceEnd");
    }
    public static void setMomAttendanceEnd(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"MomAttendanceEnd",propertyValue);
    }
    public static String getMomAffiliatedCompany(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomAffiliatedCompany");
    }
    public static void setMomAffiliatedCompany(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomAffiliatedCompany",propertyValue);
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
    public static String getMomDataState(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomDataState",propertyValue);
    }
    public static Boolean getMomDataStatus(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomDataStatus");
    }
    public static void setMomDataStatus(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomDataStatus",propertyValue);
    }
}