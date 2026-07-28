package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.annotation;

import java.lang.annotation.*;

/**
 * 1、IEntityData 单表查询结果(附带有主子集关联关系)
 * 2、DynamicResultRow 通过bql或sql多表查询结果(需要单独处理主子集关系)
 * 关联注解
 *
 * @author guozy
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Association {
    /**
     * 是否需要处理关联关联
     *
     * @return
     */
    boolean associationBe() default true;

    /**
     * 关联关系类型
     *     PropertyType.COLLECTION
     * @return
     */
    PropertyType propertyType() default PropertyType.PRIMITIVE;

    /**
     * 别名
     *
     * @return
     */
    String sourceName() default "";

    /**
     * 子对象编码
     * @return
     */
    String nodeCode() default "";

    /**
     * 类型转换格式(暂用于日期格式)
     *
     * @return
     */
    String regular() default "";
}
