package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outsourcingplan.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.math.BigDecimal;
import java.util.Date;

public final class OutsourcingDataUtils{
    public static String getID(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ID");
    }
    public static void setID(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ID",propertyValue);
    }
    public static String getParentID(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ParentID");
    }
    public static void setParentID(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ParentID",propertyValue);
    }
    public static String getjobNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"jobNumber");
    }
    public static void setjobNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"jobNumber",propertyValue);
    }
    public static String getpartsDrawingNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"partsDrawingNumber");
    }
    public static void setpartsDrawingNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"partsDrawingNumber",propertyValue);
    }
    public static String getcomponentDrawing(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"componentDrawing");
    }
    public static void setcomponentDrawing(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"componentDrawing",propertyValue);
    }
    public static String getcomponentName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"componentName");
    }
    public static void setcomponentName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"componentName",propertyValue);
    }
    public static IAdministrativeInfo getMomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreateEdit");
    }
    public static void setMomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreateEdit",propertyValue);
    }
    public static String getunit(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"unit");
    }
    public static void setunit(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"unit",propertyValue);
    }
    public static BigDecimal getqty(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"qty");
    }
    public static void setqty(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"qty",propertyValue);
    }
    public static BigDecimal getworkingHours(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"workingHours");
    }
    public static void setworkingHours(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"workingHours",propertyValue);
    }
    public static BigDecimal getweight(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"weight");
    }
    public static void setweight(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"weight",propertyValue);
    }
    public static String getworkshop(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"workshop");
    }
    public static void setworkshop(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"workshop",propertyValue);
    }
    public static String getprocessContext(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"processContext");
    }
    public static void setprocessContext(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"processContext",propertyValue);
    }
    public static String getoutSourcingFactory(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"outSourcingFactory");
    }
    public static void setoutSourcingFactory(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"outSourcingFactory",propertyValue);
    }
    public static Date getcompletedDate(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"completedDate");
    }
    public static void setcompletedDate(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"completedDate",propertyValue);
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
    public static String getbatchOrderId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"batchOrderId");
    }
    public static void setbatchOrderId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"batchOrderId",propertyValue);
    }
    public static BigDecimal getfinishNum(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"finishNum");
    }
    public static void setfinishNum(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"finishNum",propertyValue);
    }
    public static String getdispatchOrderIds(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"dispatchOrderIds");
    }
    public static void setdispatchOrderIds(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"dispatchOrderIds",propertyValue);
    }
    public static String getworkingHoursAll(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"workingHoursAll");
    }
    public static void setworkingHoursAll(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"workingHoursAll",propertyValue);
    }
    public static String getbidNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"bidNumber");
    }
    public static void setbidNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"bidNumber",propertyValue);
    }
}