package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import lombok.extern.slf4j.Slf4j;
import org.apache.cxf.common.util.CollectionUtils;
import org.apache.cxf.common.util.PropertyUtils;
import org.springframework.cglib.beans.BeanMap;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author: liuzhengjian
 * @date: 2020/9/24 12:09 下午
 * @description: MAP工具类 主要实现一系列MAP相关的转换
 */
@Slf4j
public class MapUtils {

    /**
     * @param bean: 被转换的实体
     * @return: java.util.Map<java.lang.String, java.lang.Object>
     * @author: liuzhengjian
     * @date: 2020/9/24 2:05 下午
     * @description: 将实体对象转换为Map集合 P.S.此方法较快，但仅适合属性名称与最终Map的Key匹配的情况
     */
    public <T> Map<String, Object> beanToMapFromBeanMap(T bean) {
        // 通过BeanMap的create将实体对象转换为Map集合，但此集合无法增删改
        Map map = BeanMap.create(bean);
        // 新建一个集合用于接住创建后的Map集合
        Map resMap = new HashMap(map.size());
        // putAll方法将集合同步到结果Map集合
        resMap.putAll(map);
        // 返回结果Map集合
        return resMap;
    }

    /**
     * @param bean: 被转换的实体类
     * @return: java.util.Map<java.lang.String, java.lang.Object>
     * @author: liuzhengjian
     * @date: 2020/9/24 6:34 下午
     * @description: 使用fastjson将实体对象转换为Map集合 P.S.此方法相对较慢，但转换后JSON串的属性名可以转换
     */
    public <T> Map<String, Object> beanToMapFromJson(T bean) {
        Map<String, Object> resultMap =
                JSON.parseObject(JSON.toJSONString(bean,
                        SerializerFeature.WriteNullStringAsEmpty,
                        SerializerFeature.WriteNullNumberAsZero,
                        SerializerFeature.WriteNullBooleanAsFalse,
                        SerializerFeature.WriteNullListAsEmpty,
                        SerializerFeature.WriteMapNullValue), Map.class);
        return resultMap;
    }

    public <T> T mapToBeanFromJson(Map map, Class<T> c) throws IllegalAccessException, InstantiationException {
        T t = c.newInstance();
        t = JSON.parseObject(JSON.toJSONString(map), c);
        return t;
    }

    /**
    * @Description: 实体对象转成List
    * @Param: [obj, clazz]
    * @return: java.util.List<T>
    * @Author: LiuXu
    * @Date: 2022/5/12
    */
    public <T> List<T> castList(Object obj, Class<T> clazz) {
        List<T> result = new ArrayList<T>();
        if (obj instanceof List<?>) {
            for (Object o : (List<?>) obj) {
                result.add(clazz.cast(o));
            }
            return result;
        }
        return null;
    }

    /**
    * @Description: 实体对象转成Map
    * @Param: [obj]
    * @return: java.util.Map<java.lang.String,java.lang.Object>
    * @Author: LiuXu
    * @Date: 2022/5/12
    */
    public Map<String, Object> object2Map(Object obj) {
        Map<String, Object> map = new HashMap<>();
        if (obj == null) {
            return map;
        }
        Class clazz = obj.getClass();
        Field[] fields = clazz.getDeclaredFields();
        try {
            for (Field field : fields) {
                field.setAccessible(true);
                map.put(field.getName(), field.get(obj));
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return map;
    }

    /**
    * @Description: Map转成实体对象
    * @Param: [map, clazz]
    * @return: java.lang.Object
    * @Author: LiuXu
    * @Date: 2022/5/12
    */
    public Object map2Object(Map<String, Object> map, Class<?> clazz) {
        if (map == null) {
            return null;
        }
        Object obj = null;
        try {
            obj = clazz.newInstance();


            Field[] fields = obj.getClass().getDeclaredFields();
            for (Field field : fields) {
                int mod = field.getModifiers();
                if (Modifier.isStatic(mod) || Modifier.isFinal(mod)) {
                    continue;
                }
                field.setAccessible(true);
                field.set(obj, map.get(field.getName()));
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return obj;
    }

    public <T> T mapToObject(Map<String, Object> map, Class<T> clazz) {
        return JSON.parseObject(JSON.toJSONString(map), clazz);
    }

}
