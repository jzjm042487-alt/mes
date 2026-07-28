package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.annotation;

/**
 * 查询映射
 *
 * @author guozy
 */
public @interface Query {
    /**
     * 原类型(数据库表字段)
     *
     * @return
     */
    Class source() default Class.class;

    /**
     * 目标类型(实体属性)
     *
     * @return
     */
    Class target() default Class.class;

    /**
     * 原名称(数据库表字段)
     *
     * @return
     */
    String sourceName() default "";

    /**
     * 忽略处理
     *
     * @return
     */
    boolean ignore() default false;

    /**
     * 关联注解
     *
     * @return
     */
    Association association() default @Association(associationBe = false);
}
