package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.mappingHandle;


import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Association;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.PropertyType;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.mappingHandle.nested.CacheKey;
import io.iec.edp.caf.commons.utils.InvokeService;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import sun.reflect.generics.reflectiveObjects.ParameterizedTypeImpl;

import java.lang.reflect.Field;
import java.util.*;

import static io.iec.edp.caf.commons.utils.InvokeService.createInstance;

/**
 * @author guozy
 * @title: CustomConvertUtils
 */
public class CustomConvertUtils {
    private static Logger logger = LoggerFactory.getLogger(CustomConvertUtils.class);
    private final Map<CacheKey, Object> nestedResultObjects = new HashMap<CacheKey, Object>();

    private final Map<String, Object> ancestorObjects = new HashMap<String, Object>();

    public <T> void buildResult(List<T> result
            , Class entityClass
            , List<Map<String, Object>> allPropertyName2Values) {
        Map<Field, TypeConversion> fieldName2Annotation = ConvertUtils.getEntityProperties(entityClass);
        boolean isNestedQuery = isNestedQuery(fieldName2Annotation);
        for (int i = 0; i < allPropertyName2Values.size(); i++) {
            Map<String, Object> propertyName2Value = allPropertyName2Values.get(i);
            Object instance = null;
            if (isNestedQuery) {
                /**
                 * 1、普通对象
                 * 2、一对一关联
                 * 3、一对多关联
                 */
                final CacheKey rowKey = createCacheKey(fieldName2Annotation, entityClass.getName(), propertyName2Value);
                Object partialObject = nestedResultObjects.get(rowKey);
                instance = getInstance(entityClass, propertyName2Value, rowKey, partialObject);
                if (Objects.isNull(partialObject)) {
                    result.add((T) instance);
                }
            } else {
                instance = getNormalInstance(fieldName2Annotation, entityClass, propertyName2Value);
                result.add((T) instance);
            }
        }
        if (isNestedQuery) {
            nestedResultObjects.clear();
        }
    }

    private Object getNormalInstance(Map<Field, TypeConversion> fieldName2Annotation, Class entityClass, Map<String, Object> propertyName2Value) {
        Object instance = createInstance(entityClass);
        setNormalValue(instance, fieldName2Annotation, propertyName2Value);
        return instance;
    }


    private boolean isNestedQuery(Map<Field, TypeConversion> fieldName2Annotation) {
        for (Field field : fieldName2Annotation.keySet()) {
            TypeConversion typeConversion = fieldName2Annotation.get(field);
            if (Objects.nonNull(typeConversion)) {
                Association association = typeConversion.query().association();
                if (association.associationBe() && !PropertyType.PRIMITIVE.equals(association.propertyType())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    private Object getInstance(Class entityClass, Map<String, Object> propertyName2Value, CacheKey rowKey, Object partialObject) {
        Object rowValue = partialObject;
        String nameKey = entityClass.getName();
        Map<Field, TypeConversion> fieldName2Annotation = ConvertUtils.getEntityProperties(entityClass);
        if (Objects.nonNull(rowValue)) {
            ancestorObjects.put(nameKey, rowValue);
            setNestedValue(rowValue, fieldName2Annotation, propertyName2Value, false, rowKey);
            ancestorObjects.remove(nameKey);
        } else {
            rowValue = createInstance(entityClass);
            setNormalValue(rowValue, fieldName2Annotation, propertyName2Value);
            ancestorObjects.put(nameKey, rowValue);
            setNestedValue(rowValue, fieldName2Annotation, propertyName2Value, true, rowKey);
            ancestorObjects.remove(nameKey);
            nestedResultObjects.put(rowKey, rowValue);
        }
        return rowValue;
    }

    private void setNestedValue(Object instance, Map<Field, TypeConversion> fieldName2Annotation
            , Map<String, Object> propertyName2Value, Boolean newObject, CacheKey parentRowKey) {
        for (Field field : fieldName2Annotation.keySet()) {
            TypeConversion annotation = fieldName2Annotation.get(field);
            if (Objects.nonNull(annotation)) {
                Association a = annotation.query().association();
                if (a.associationBe()) {
                    PropertyType propertyType = a.propertyType();
                    doSetNestedValue(propertyType, instance, propertyName2Value, newObject, parentRowKey, field);
                }
            }
        }
    }

    private void doSetNestedValue(PropertyType propertyType, Object instance
            , Map<String, Object> propertyName2Value, Boolean newObject
            , CacheKey parentRowKey, Field field) {
        if (PropertyType.PRIMITIVE.equals(propertyType)) {
            return;
        }
        Class<? extends Field> aClass = PropertyType.COLLECTION.equals(propertyType) ? (Class) ((ParameterizedTypeImpl) field.getGenericType()).getActualTypeArguments()[0] : (Class<? extends Field>) field.getType();
        String nameKey = aClass.getName();
        Object cv = ancestorObjects.get(nameKey);
        String property = field.getName();
        Map<Field, TypeConversion> fieldName2Annotation = ConvertUtils.getEntityProperties(aClass);
        TypeConversion annotation = fieldName2Annotation.get(field);
        if (Objects.nonNull(cv)) {
            if (newObject) {
                cv = toListValueIfNecessary(propertyType, instance, property, cv);
                BeanWrapper wrapper = new BeanWrapperImpl(instance);
                ConvertUtils.invokeSetter(wrapper, annotation, property, cv);
            }
            return;
        }

        final CacheKey rowKey = createCacheKey(fieldName2Annotation, nameKey, propertyName2Value);
        final CacheKey combinedKey = combineKeys(rowKey, parentRowKey);
        Object rowValue = nestedResultObjects.get(combinedKey);
        boolean alreadyHasValue = Objects.nonNull(rowValue);
        //getInstance
        rowValue = getInstance(aClass, propertyName2Value, combinedKey, rowValue);
        if (Objects.nonNull(rowValue) && !alreadyHasValue) {
            rowValue = toListValueIfNecessary(propertyType, instance, property, rowValue);
            BeanWrapper wrapper = new BeanWrapperImpl(instance);
            ConvertUtils.invokeSetter(wrapper, annotation, property, rowValue);
        }
    }

    private Object toListValueIfNecessary(PropertyType propertyType, Object instance, String property, Object rowValue) {
        if (PropertyType.COLLECTION.equals(propertyType)) {
            List<Object> childs = null;
            Object o = InvokeService.invokeMethod(instance, LcpEntityDataUtils.getMethodName(property, LcpEntityDataUtils.GETTER));
            if (Objects.isNull(o)) {
                childs = new ArrayList<>();
            } else {
                childs = (ArrayList) o;
            }
            childs.add(rowValue);
            rowValue = childs;
        }
        return rowValue;
    }

    private CacheKey combineKeys(CacheKey rowKey, CacheKey parentRowKey) {
        if (rowKey.getUpdateCount() > 1 && parentRowKey.getUpdateCount() > 1) {
            CacheKey combinedKey;
            try {
                combinedKey = rowKey.clone();
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException("Error cloning cache key.  Cause: " + e, e);
            }
            combinedKey.update(parentRowKey);
            return combinedKey;
        }
        return null;
    }

    private void setNormalValue(Object instance, Map<Field, TypeConversion> fieldName2Annotation, Map<String, Object> propertyName2Value) {
        BeanWrapper wrapper = new BeanWrapperImpl(instance);
        for (Field field : fieldName2Annotation.keySet()) {
            TypeConversion annotation = fieldName2Annotation.get(field);
            String sn = "";
            if (Objects.nonNull(annotation)) {
                Query query = annotation.query();
                sn = query.sourceName();
                if (query.ignore()) {
                    continue;
                }
            }
            String property = field.getName();
            Object value = propertyName2Value.get(StringUtils.lowerCase(StringUtils.isBlank(sn) ? property : sn));
            ConvertUtils.invokeSetter(wrapper, annotation, property, value);
        }
    }

    @NotNull
    private CacheKey createCacheKey(Map<Field, TypeConversion> fieldName2Annotation, String simpleName, Map<String, Object> propertyName2Value) {
        final CacheKey rowKey = new CacheKey();
        rowKey.update(simpleName);
        for (Field field : fieldName2Annotation.keySet()) {

            TypeConversion annotation = fieldName2Annotation.get(field);
            String sn = "";
            if (Objects.nonNull(annotation)) {
                Query query = annotation.query();
                sn = query.sourceName();
            }

            if (Objects.nonNull(annotation) && annotation.query().association().associationBe()) {
                continue;
            }
            String property = field.getName();
            Object value = propertyName2Value.get(StringUtils.lowerCase(StringUtils.isBlank(sn) ? property : sn));
            if (Objects.nonNull(value)) {
                rowKey.update(property);
                rowKey.update(value);
            }
        }
        if (rowKey.getUpdateCount() < 2) {
            return CacheKey.NULL_CACHE_KEY;
        }
        return rowKey;
    }

}
