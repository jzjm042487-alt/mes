package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RetrieveParam;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.utils.InvokeService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.util.ClassUtils;

import java.lang.reflect.Field;
import java.util.*;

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

    public static void generateByBe(HashMap<String, Object> propertyChanges, Object o, IStandardLcp lcp) {
        doGenerateByBe(propertyChanges,null, o,lcp);
    }

    public static void generateByBe(IEntityData entityData, Object o,IStandardLcp lcp) {
        doGenerateByBe(null,entityData, o,lcp);
    }

    private static void doGenerateByBe(HashMap<String, Object> propertyChanges,IEntityData entityData, Object o,IStandardLcp lcp) {
        Class<?> beClass = o.getClass();
        handleBe(propertyChanges, entityData, o, beClass,lcp);
        // 处理父类
        Class<?> superclass = null;
        while ((superclass = beClass.getSuperclass()) != null) {
            beClass = superclass;
            Object supperInstance = InvokeService.createInstance(superclass);
            BeanUtils.copyProperties(o,supperInstance);
            handleBe(propertyChanges, entityData, supperInstance, superclass,lcp);
        }

    }

    private static void handleBe(HashMap<String, Object> propertyChanges, IEntityData entityData, Object o, Class<?> beClass,IStandardLcp lcp) {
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
                Class<?> propertyValueClass = propertyValue.getClass();
                boolean listType = ClassUtils.isAssignableValue(List.class, propertyValue);
                if (isJreClass(propertyValueClass) && !listType) {
                    if (association != null && association.associationBe()) {
                        setAssociationValue(propertyChanges, entityData, name, propertyValue);
                    } else {
                        setNormalValue(propertyChanges, entityData, name, propertyValue);
                    }
                } else {
                    if (Objects.nonNull(association)) {
                        String nodeCode = association.nodeCode();
                        if (StringUtils.isNotBlank(nodeCode)) {
                            if (listType) {
                                generateBySubBe(entityData, lcp, (List) propertyValue, nodeCode);
                            } else {
                                throw new RuntimeException("字段名:" + name + ",暂只支持ArrayList类型.");
                            }
                        }
                    }
                }
            }
        }
    }

    public static void generateBySubBe(IEntityData entityData, IStandardLcp lcp, List propertyValue, String nodeCode) {
        for (Object pv : propertyValue) {
            String subGetterMethodName = LcpEntityDataUtils.getMethodName("id", LcpEntityDataUtils.GETTER);
            Object idValue = InvokeService.invokeMethod(pv, subGetterMethodName);
            boolean newId = Objects.isNull(idValue) || StringUtils.isEmpty((String) idValue);
            if (newId) {
                IEntityData childDefaultEntityData = lcp.retrieveDefaultChild(Arrays.asList(nodeCode), Arrays.asList(entityData.getID()));
                doGenerateByBe(null, childDefaultEntityData, pv, lcp);
            } else {
                Collection<IEntityData> childEntityData = lcp.retrieveChild(Arrays.asList(nodeCode), Arrays.asList(entityData.getID()), new ArrayList<>(Arrays.asList((String) idValue)), new RetrieveParam()).getDatas().values();
                for (IEntityData childEntityDatum : childEntityData) {
                    doGenerateByBe(null, childEntityDatum, pv, lcp);
                }
            }
        }
    }

    public static boolean isJreClass(Class<?> clz) {
        return clz != null && clz.getClassLoader() == null;
    }

    private static void setNormalValue(HashMap<String, Object> propertyChanges, IEntityData entityData, String name, Object propertyValue) {
        if (propertyChanges != null) {
            putValue(propertyChanges, upperCaseIfIdProperty(name), propertyValue);
        } else {
            setValue(entityData, upperCaseIfIdProperty(name), propertyValue);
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
