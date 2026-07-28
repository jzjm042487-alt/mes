package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver;

import java.lang.annotation.*;

/**
 *
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface TypeConversion {
    Class source() default Class.class;

    Class target() default Class.class;

    String dataPropertyName() default "";
    boolean ignore() default false;

    Association association() default @Association(associationBe = false,propertyName = "");

    Child child() default @Child(isChild = false, childName = "");

    ConversionRule conversionRule() default @ConversionRule(type = "",regular = "");
}
