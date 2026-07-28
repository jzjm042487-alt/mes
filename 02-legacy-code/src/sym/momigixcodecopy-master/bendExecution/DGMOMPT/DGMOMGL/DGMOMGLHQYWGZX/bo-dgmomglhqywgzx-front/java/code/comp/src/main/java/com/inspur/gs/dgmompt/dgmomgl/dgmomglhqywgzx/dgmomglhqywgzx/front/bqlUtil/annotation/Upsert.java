package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.annotation;

/**
 * 新增、更新映射
 * @author guozy
 */
public @interface Upsert {
    /**
     * 原名称(数据库表字段)
     * @return
     */
    String sourceName() default "";

    /**
     * 忽略处理
     * @return
     */
    boolean ignore() default false;
    Association association() default @Association(associationBe = false);
}
