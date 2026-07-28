package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outsourcingplan.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import com.inspur.edp.common.commonudt.billstate.entity.IBillState;
import com.inspur.edp.common.commonudt.processinstance.entity.IProcessInstance;
import com.inspur.edp.common.commonudt.udt.attachmentinfo.attachmentinfo.entity.IAttachmentInfo;
import java.util.Date;

public final class OutsourcingPlanUtils{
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
    public static String getplanType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"planType");
    }
    public static void setplanType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"planType",propertyValue);
    }
    public static String getbalanceOrderNo(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"balanceOrderNo");
    }
    public static void setbalanceOrderNo(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"balanceOrderNo",propertyValue);
    }
    public static String getdrawingMsg(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"drawingMsg");
    }
    public static void setdrawingMsg(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"drawingMsg",propertyValue);
    }
    public static String getexecStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"execStatus");
    }
    public static void setexecStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"execStatus",propertyValue);
    }
    public static String getrecipient(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"recipient");
    }
    public static void setrecipient(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"recipient",propertyValue);
    }
    public static String getremark(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"remark");
    }
    public static void setremark(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"remark",propertyValue);
    }
    public static String getworkshopld(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"workshopld");
    }
    public static void setworkshopld(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"workshopld",propertyValue);
    }
    public static IAdministrativeInfo getMomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreateEdit");
    }
    public static void setMomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreateEdit",propertyValue);
    }
    public static String getrejectStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"rejectStatus");
    }
    public static void setrejectStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"rejectStatus",propertyValue);
    }
    public static String getpartsOrderId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"partsOrderId");
    }
    public static void setpartsOrderId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"partsOrderId",propertyValue);
    }
    public static String getpreBillStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"preBillStatus");
    }
    public static void setpreBillStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"preBillStatus",propertyValue);
    }
    public static String gethasRemark(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"hasRemark");
    }
    public static void sethasRemark(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"hasRemark",propertyValue);
    }
    public static String getrecipientNames(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"recipientNames");
    }
    public static void setrecipientNames(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"recipientNames",propertyValue);
    }
    public static String getsuddenChange(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"suddenChange");
    }
    public static void setsuddenChange(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"suddenChange",propertyValue);
    }
    public static String getoutSourcingFactory(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"outSourcingFactory");
    }
    public static void setoutSourcingFactory(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"outSourcingFactory",propertyValue);
    }
    public static String getpdfId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"pdfId");
    }
    public static void setpdfId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"pdfId",propertyValue);
    }
    public static Date getcreateOnTime(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"createOnTime");
    }
    public static void setcreateOnTime(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"createOnTime",propertyValue);
    }
    public static IAttachmentInfo getattInfo(IEntityData data){
        return (IAttachmentInfo)EntityDataUtils.getValue(data,"attInfo");
    }
    public static void setattInfo(IEntityData data,IAttachmentInfo propertyValue){
        EntityDataUtils.setValue(data,"attInfo",propertyValue);
    }
    public static IEntityDataCollection getOutsourcingDatas(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"OutsourcingData");
    }
}