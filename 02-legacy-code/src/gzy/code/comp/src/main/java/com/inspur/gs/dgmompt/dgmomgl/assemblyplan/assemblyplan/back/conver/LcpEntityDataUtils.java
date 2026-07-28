package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver;

import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.utils.InvokeService;
import org.springframework.beans.BeanUtils;

import java.lang.reflect.Field;
import java.util.HashMap;

/**
 * @author guozy
 * @title: LcpEntityDataUtils
 * @projectName code
 * @Description Lcp 实体映射
 * @date 2023年06月19日 15:06
 */
public class LcpEntityDataUtils {
    public static final String SETTER = "set";
    public static final String GETTER = "get";
    public static String getMethodName(String property,String setterOrGetter) {
        StringBuilder sb = new StringBuilder();
        sb.append(setterOrGetter);
        char[] chars = property.toCharArray();
        if (chars[0] >= 'a' && chars[0] <= 'z') {
            chars[0] = (char) (chars[0] - 32);
        }
        return sb.append(String.valueOf(chars)).toString();
    }

    public static void generateByBe(HashMap<String, Object> propertyChanges, Object o) {
        doGenerateByBe(propertyChanges,null, o);
    }

    public static void generateByBe(IEntityData entityData, Object o) {
        doGenerateByBe(null,entityData, o);
    }

    private static void doGenerateByBe(HashMap<String, Object> propertyChanges,IEntityData entityData, Object o) {
        Class<?> beClass = o.getClass();
        handleBe(propertyChanges, entityData, o, beClass);
        // 处理父类
        Class<?> superclass = null;
        while ((superclass = beClass.getSuperclass()) != null) {
            beClass = superclass;
            Object supperInstance = InvokeService.createInstance(superclass);
            BeanUtils.copyProperties(o,supperInstance);
            handleBe(propertyChanges, entityData, supperInstance, superclass);
        }

    }

    private static void handleBe(HashMap<String, Object> propertyChanges, IEntityData entityData, Object o, Class<?> beClass) {
        Field[] declaredFields = beClass.getDeclaredFields();
        for (int i = 0; i < declaredFields.length; i++) {
            Field declaredField = declaredFields[i];
            String name = declaredField.getName();
            LcpIgnore lcpIgnore = declaredField.getDeclaredAnnotation(LcpIgnore.class);
            if (lcpIgnore != null && lcpIgnore.lcpInsertColumn()) {
                continue;
            }
            String getterMethodName = getMethodName(name,GETTER);
            Object propertyValue = InvokeService.invokeMethod(o, getterMethodName);
            Association association = declaredField.getDeclaredAnnotation(Association.class);
            if (propertyValue != null) {
                if (association != null && association.associationBe()) {
                    setAssociationValue(propertyChanges, entityData, name, propertyValue);
                } else {
                    setNormalValue(propertyChanges, entityData, name, propertyValue);
                }
            }
        }
    }

    private static void setNormalValue(HashMap<String, Object> propertyChanges, IEntityData entityData, String name, Object propertyValue) {
        name = LcpEntityDataUtils.upperCaseIfIdProperty(name);
        if (propertyChanges != null) {
            putValue(propertyChanges, name, propertyValue);
        } else {
            setValue(entityData, name, propertyValue);
        }
    }

    public static String upperCaseIfIdProperty(String name) {
        if (name.equalsIgnoreCase("id")) {
            return "ID";
        }
        return name;
    }

    private static void setAssociationValue(HashMap<String, Object> propertyChanges, IEntityData entityData, String name, Object propertyValue) {
        AssociationInfo associationInfo = new AssociationInfo();
        associationInfo.setValue(name, propertyValue);
        setNormalValue(propertyChanges, entityData, name, associationInfo);
    }


    public static void setValue(IEntityData entityData,String name,Object value) {
        entityData.setValue(name,value);
    }

    public static void putValue(HashMap<String, Object> propertyChanges,String name,Object value) {
        propertyChanges.put(name, value);
    }
}
