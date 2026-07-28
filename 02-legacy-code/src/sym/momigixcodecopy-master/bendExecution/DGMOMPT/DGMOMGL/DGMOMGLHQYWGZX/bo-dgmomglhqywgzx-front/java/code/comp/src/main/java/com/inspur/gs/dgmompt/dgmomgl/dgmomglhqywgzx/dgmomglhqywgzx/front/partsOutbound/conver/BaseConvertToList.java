package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver;

import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IConverToListFunc;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.ConvertUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.TypeConversion;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static io.iec.edp.caf.commons.utils.InvokeService.createInstance;

/**
 *
 */
public class BaseConvertToList<T> implements IConverToListFunc<T> {


    public BaseConvertToList() {
    }


    @Override
    public List<T> convert(List<DynamicResultRow> drr) {
        List<T> result = new ArrayList<>();
        if (drr.isEmpty()) {
            return result;
        }
        Class entityClass = getSuperclassTypeParameter();
        Map<Field, TypeConversion> fieldName2Annotation = ConvertUtils.getEntityProperties(entityClass);
        for (int i = 0; i < drr.size(); i++) {
            DynamicResultRow dynamicResultRow = drr.get(i);
            Object instance = createInstance(entityClass);
            ConvertUtils.setPropertyValue(fieldName2Annotation, instance, dynamicResultRow);
            result.add((T) instance);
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
