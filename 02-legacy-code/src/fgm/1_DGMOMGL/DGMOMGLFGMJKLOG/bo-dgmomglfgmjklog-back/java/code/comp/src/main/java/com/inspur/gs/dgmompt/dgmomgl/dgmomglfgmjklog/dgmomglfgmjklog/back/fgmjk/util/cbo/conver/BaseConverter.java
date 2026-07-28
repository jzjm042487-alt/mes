package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.cbo.conver;

import com.inspur.edp.cef.entity.entity.IEntityData;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Objects;

import static io.iec.edp.caf.commons.utils.InvokeService.createInstance;

/**
 * @author guozy
 * @title: ConvertToComponentOrder
 * @projectName code
 * @date 2023年06月16日 15:23
 */
public class BaseConverter<T> {

    public BaseConverter() {
    }

    public T convert(IEntityData data) {
        if (Objects.isNull(data)) {
            return null;
        }
        Class entityClass = getSuperclassTypeParameter();
        Map<Field, TypeConversion> fieldName2Annotation = ConvertUtils.getEntityProperties(entityClass);
        Object instance = createInstance(entityClass);
        ConvertUtils.setPropertyValue(fieldName2Annotation, instance, data);
        return (T)instance;
    }

    public Class getSuperclassTypeParameter() {
        Class entityClass = null;
        Type superclass = getClass().getGenericSuperclass();
        if (superclass instanceof Class) {
            throw new RuntimeException("泛型获取失败.");
        } else {
            ParameterizedType parameterized = (ParameterizedType) superclass;
            entityClass = (Class<T>) parameterized.getActualTypeArguments()[0];
        }
        return entityClass;
    }
}
