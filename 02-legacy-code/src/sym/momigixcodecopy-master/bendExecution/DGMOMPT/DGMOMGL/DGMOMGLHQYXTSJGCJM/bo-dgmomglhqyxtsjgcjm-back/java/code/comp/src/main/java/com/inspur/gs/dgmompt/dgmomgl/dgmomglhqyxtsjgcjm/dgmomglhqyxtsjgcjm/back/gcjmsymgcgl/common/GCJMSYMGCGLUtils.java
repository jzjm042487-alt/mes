package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.gcjmsymgcgl.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import com.inspur.edp.common.commonudt.billstate.entity.IBillState;
import com.inspur.edp.common.commonudt.processinstance.entity.IProcessInstance;
import java.math.BigDecimal;
import java.util.Date;

public final class GCJMSYMGCGLUtils{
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
    public static String getMomFactoryCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomFactoryCode");
    }
    public static void setMomFactoryCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomFactoryCode",propertyValue);
    }
    public static String getMomFactoryName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomFactoryName");
    }
    public static void setMomFactoryName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomFactoryName",propertyValue);
    }
    public static String getMomFactoryShortName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomFactoryShortName");
    }
    public static void setMomFactoryShortName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomFactoryShortName",propertyValue);
    }
    public static String getMomFactoryType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomFactoryType");
    }
    public static void setMomFactoryType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomFactoryType",propertyValue);
    }
    public static String getMomFactoryAddress(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomFactoryAddress");
    }
    public static void setMomFactoryAddress(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomFactoryAddress",propertyValue);
    }
    public static String getMomAffiliatedCompany(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomAffiliatedCompany");
    }
    public static void setMomAffiliatedCompany(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomAffiliatedCompany",propertyValue);
    }
    public static String getMomDataType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDataType");
    }
    public static void setMomDataType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomDataType",propertyValue);
    }
    public static String getMomRemarks(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomRemarks");
    }
    public static void setMomRemarks(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomRemarks",propertyValue);
    }
    public static IAdministrativeInfo getMomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreateEdit");
    }
    public static void setMomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreateEdit",propertyValue);
    }
    public static Integer getMomDataState(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomDataState",propertyValue);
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
    public static String getMomAffiliatedBase(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomAffiliatedBase");
    }
    public static void setMomAffiliatedBase(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomAffiliatedBase",propertyValue);
    }
    public static AssoInfoBase getAssociatedCompany(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"AssociatedCompany");
    }
    public static void setAssociatedCompany(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"AssociatedCompany",propertyValue);
    }
    public static AssoInfoBase getAssociatedArea(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"AssociatedArea");
    }
    public static void setAssociatedArea(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"AssociatedArea",propertyValue);
    }
    public static Boolean getMomDataStatus(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomDataStatus");
    }
    public static void setMomDataStatus(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomDataStatus",propertyValue);
    }
    public static String getMomSysId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomSysId");
    }
    public static void setMomSysId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomSysId",propertyValue);
    }
    public static String getunitCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"unitCode");
    }
    public static void setunitCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"unitCode",propertyValue);
    }
    public static String getregisteredNo(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"registeredNo");
    }
    public static void setregisteredNo(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"registeredNo",propertyValue);
    }
    public static String getlegalPersonName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"legalPersonName");
    }
    public static void setlegalPersonName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"legalPersonName",propertyValue);
    }
    public static String getlegalIdCardNum(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"legalIdCardNum");
    }
    public static void setlegalIdCardNum(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"legalIdCardNum",propertyValue);
    }
    public static String getlegalPhone(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"legalPhone");
    }
    public static void setlegalPhone(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"legalPhone",propertyValue);
    }
    public static String getenterpriseId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"enterpriseId");
    }
    public static void setenterpriseId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"enterpriseId",propertyValue);
    }
    public static String getauthType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"authType");
    }
    public static void setauthType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"authType",propertyValue);
    }
    public static String getauthResult(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"authResult");
    }
    public static void setauthResult(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"authResult",propertyValue);
    }
    public static BigDecimal getcertId(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"certId");
    }
    public static void setcertId(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"certId",propertyValue);
    }
    public static String getsocialCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"socialCode");
    }
    public static void setsocialCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"socialCode",propertyValue);
    }
    public static String getelectronicSeal(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"electronicSeal");
    }
    public static void setelectronicSeal(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"electronicSeal",propertyValue);
    }
    public static String getlegalUserId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"legalUserId");
    }
    public static void setlegalUserId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"legalUserId",propertyValue);
    }
    public static String getintentionId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"intentionId");
    }
    public static void setintentionId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"intentionId",propertyValue);
    }
}