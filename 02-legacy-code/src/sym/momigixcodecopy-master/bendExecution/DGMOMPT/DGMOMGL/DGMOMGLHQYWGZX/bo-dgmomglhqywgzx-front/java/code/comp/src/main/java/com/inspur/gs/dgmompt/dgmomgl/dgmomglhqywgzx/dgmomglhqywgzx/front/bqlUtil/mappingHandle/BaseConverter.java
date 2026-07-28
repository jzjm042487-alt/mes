package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.mappingHandle;

import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.annotation.TypeConversion;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static io.iec.edp.caf.commons.utils.InvokeService.createInstance;

/**
 * @author guozy
 * @title: ConvertToComponentOrder
 * @projectName code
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


    public List<T> convertList(List<IEntityData> drr) {
        List<T> result = new ArrayList<>();
        if (Objects.isNull(drr)) {
            return result;
        }
        for (int i = 0; i < drr.size(); i++) {
            T convert = convert(drr.get(i));
            if (convert == null) {
                continue;
            }
            result.add(convert);
        }
        return result;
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
