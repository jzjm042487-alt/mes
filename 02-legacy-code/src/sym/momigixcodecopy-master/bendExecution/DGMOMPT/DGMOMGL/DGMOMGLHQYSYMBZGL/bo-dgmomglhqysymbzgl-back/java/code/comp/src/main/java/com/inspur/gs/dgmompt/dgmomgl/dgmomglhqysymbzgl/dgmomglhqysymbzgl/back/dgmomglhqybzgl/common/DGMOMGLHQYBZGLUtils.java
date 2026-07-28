package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.back.dgmomglhqybzgl.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import com.inspur.edp.common.commonudt.billstate.entity.IBillState;
import com.inspur.edp.common.commonudt.processinstance.entity.IProcessInstance;
import java.util.Date;

public final class DGMOMGLHQYBZGLUtils{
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
    public static String getMomTeamCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomTeamCode");
    }
    public static void setMomTeamCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomTeamCode",propertyValue);
    }
    public static String getMomTeamName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomTeamName");
    }
    public static void setMomTeamName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomTeamName",propertyValue);
    }
    public static String getMomAffFactory(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomAffFactory");
    }
    public static void setMomAffFactory(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomAffFactory",propertyValue);
    }
    public static String getMomAffWorkCenter(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomAffWorkCenter");
    }
    public static void setMomAffWorkCenter(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomAffWorkCenter",propertyValue);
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
    public static Boolean getMomDataState(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomDataState",propertyValue);
    }
    public static String getMomremarks(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"Momremarks");
    }
    public static void setMomremarks(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"Momremarks",propertyValue);
    }
    public static AssoInfoBase getMomAssociatedFactory(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomAssociatedFactory");
    }
    public static void setMomAssociatedFactory(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomAssociatedFactory",propertyValue);
    }
    public static AssoInfoBase getMomAssociatedWorkCenter(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomAssociatedWorkCenter");
    }
    public static void setMomAssociatedWorkCenter(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomAssociatedWorkCenter",propertyValue);
    }
    public static AssoInfoBase getMomProductionLine(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomProductionLine");
    }
    public static void setMomProductionLine(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomProductionLine",propertyValue);
    }
    public static String getMomBy11(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy11");
    }
    public static void setMomBy11(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy11",propertyValue);
    }
    public static String getMomBy12(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy12");
    }
    public static void setMomBy12(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy12",propertyValue);
    }
    public static String getMomBy13(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy13");
    }
    public static void setMomBy13(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy13",propertyValue);
    }
    public static String getMomBy14(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy14");
    }
    public static void setMomBy14(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy14",propertyValue);
    }
    public static String getMomBy15(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomBy15");
    }
    public static void setMomBy15(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomBy15",propertyValue);
    }
    public static String getWorkshopCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"WorkshopCode");
    }
    public static void setWorkshopCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"WorkshopCode",propertyValue);
    }
    public static IEntityDataCollection getAboutUserss(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"AboutUsers");
    }
}