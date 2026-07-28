package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.util;

import java.lang.reflect.Field;
import java.nio.file.NoSuchFileException;
import java.util.LinkedHashMap;
import java.util.Set;

/**
 * @Author sym
 * @name ObjectToEntityConverter
 * @title null.java
 * @Date 2024:07:05 10:01:25
 **/
public class ObjectToEntityConverter {

    public static <T> T converterObjectToEntity(Object obj, Class<T> clazz) {
        try {
            T entity = clazz.newInstance();
            Field[] fields = clazz.getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                Set set = ((LinkedHashMap) obj).keySet();
                for (Object f : set) {
                    if (field.getName().toUpperCase().equals(f.toString().toUpperCase())) {
                        Field objectFieid = obj.getClass().getDeclaredField(field.getName());
                        objectFieid.setAccessible(true);
                        field.set(entity, ((LinkedHashMap) obj).get(f));
                    }
                }
            }
            return entity;
        } catch (InstantiationException | IllegalStateException | IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }


    public static <T> T convertToEntity(LinkedHashMap<String, Object> map, Class<T> entityClass) {
        T entity;
        try {
            entity = entityClass.newInstance();
            for (String key : map.keySet()) {
                if (key.equals("List")||key.equals("childEntityList")){
                    continue;
                }
                Field field = entityClass.getDeclaredField(key);
                field.setAccessible(true);
                field.set(entity, map.get(key));
            }
        } catch (Exception e) {
            throw new RuntimeException("Error converting LinkedHashMap to entity", e);
        }
        return entity;
    }

    public static void main(String[] args) {
        LinkedHashMap<String, Object> map = new LinkedHashMap<>();
        map.put("name", "John Doe");
        map.put("age", 30);

        // 假设有一个实体类Person
        class Person {
            private String name;
            private int age;

            // 省略getter和setter方法
        }

        Person person = convertToEntity(map, Person.class);
        // 现在person对象包含了map中的数据
    }

}
