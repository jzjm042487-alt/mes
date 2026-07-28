package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver;

import java.lang.annotation.*;

/**
 * @author guozy
 * @date 2023年06月19日 15:03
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
