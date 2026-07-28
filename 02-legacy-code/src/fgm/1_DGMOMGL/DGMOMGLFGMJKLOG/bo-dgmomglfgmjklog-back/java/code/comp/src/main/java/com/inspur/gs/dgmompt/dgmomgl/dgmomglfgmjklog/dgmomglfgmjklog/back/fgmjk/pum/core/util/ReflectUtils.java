package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.util;

import java.lang.reflect.Method;

/**
 * @author: liuzhengjian
 * @date: 2020/9/29 4:04 下午
 * @description: 反射工具类 主要用于校验
 */
public class ReflectUtils {

    /**
     * @param ob: 实际对象
     * @param name: 属性名
     * @return: java.lang.Object
     * @author: liuzhengjian
     * @date: 2020/9/29 4:06 下午
     * @description: 通过对象和属性名 调用get方法获取属性值
     */
    public Object getGetMethod(Object ob, String name) throws Exception {
        // 根据对象的反射 获取所有的方法
        Method[] m = ob.getClass().getMethods();
        // 遍历所有的方法
        for (int i = 0; i < m.length; i++) {
            // 将get+属性名转换小写 然后与当前方法的全小写名称比较
            if (("get" + name).toLowerCase().equals(m[i].getName().toLowerCase())) {
                // 直接返回执行get方法后的结果
                return m[i].invoke(ob);
            }
        }
        // 没有的情况下返回为空
        return null;
    }

}
