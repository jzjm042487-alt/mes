package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.mappingHandle;

import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IConverToListFunc;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author guozy
 * @projectName code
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
        List<Map<String, Object>> allPropertyName2Values = ConvertUtils.getAllValue(drr);
        CustomConvertUtils customConvertUtils = new CustomConvertUtils();
        customConvertUtils.buildResult(result,entityClass,allPropertyName2Values);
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
