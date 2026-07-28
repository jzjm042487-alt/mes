package com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjbzgx.dgmomglyjyjcsjbzgx.back.dgyjystandardprocess.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.math.BigDecimal;

public final class DGYJYMaterCoefficientUtils{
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
    public static AssoInfoBase getMomMaterialQuality(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomMaterialQuality");
    }
    public static void setMomMaterialQuality(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomMaterialQuality",propertyValue);
    }
    public static BigDecimal getMomWorkHourCoefficient(IEntityData data){
        return (BigDecimal)EntityDataUtils.getValue(data,"MomWorkHourCoefficient");
    }
    public static void setMomWorkHourCoefficient(IEntityData data,BigDecimal propertyValue){
        EntityDataUtils.setValue(data,"MomWorkHourCoefficient",propertyValue);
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
}