package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.annotation;

import java.lang.annotation.*;

/**
 * 字段-属性映射入口注解
 * @author guozy
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface TypeConversion {
    Query query() default @Query;
    Upsert upsert() default @Upsert;
}
