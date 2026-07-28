package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.gcjmhqygsgl.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import com.inspur.edp.common.commonudt.billstate.entity.IBillState;
import com.inspur.edp.common.commonudt.processinstance.entity.IProcessInstance;
import java.util.Date;

public final class GCJMHQYGSGLUtils{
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
    public static String getMomSerialNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomSerialNumber");
    }
    public static void setMomSerialNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomSerialNumber",propertyValue);
    }
    public static String getMomCompanyCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomCompanyCode");
    }
    public static void setMomCompanyCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomCompanyCode",propertyValue);
    }
    public static String getMomCompanyName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomCompanyName");
    }
    public static void setMomCompanyName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomCompanyName",propertyValue);
    }
    public static String getMomCompanyAddress(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomCompanyAddress");
    }
    public static void setMomCompanyAddress(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomCompanyAddress",propertyValue);
    }
    public static String getMomCompanyTel(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomCompanyTel");
    }
    public static void setMomCompanyTel(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomCompanyTel",propertyValue);
    }
    public static String getMomCompanyType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomCompanyType");
    }
    public static void setMomCompanyType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomCompanyType",propertyValue);
    }
    public static IAdministrativeInfo getMomCreate(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreate");
    }
    public static void setMomCreate(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreate",propertyValue);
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
    public static String getMomremarks(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"Momremarks");
    }
    public static void setMomremarks(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"Momremarks",propertyValue);
    }
    public static String getMomIsAbandom(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomIsAbandom");
    }
    public static void setMomIsAbandom(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomIsAbandom",propertyValue);
    }
    public static Integer getMomDataState(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomDataState",propertyValue);
    }
    public static Boolean getMomDataStatus(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomDataStatus");
    }
    public static void setMomDataStatus(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomDataStatus",propertyValue);
    }
}