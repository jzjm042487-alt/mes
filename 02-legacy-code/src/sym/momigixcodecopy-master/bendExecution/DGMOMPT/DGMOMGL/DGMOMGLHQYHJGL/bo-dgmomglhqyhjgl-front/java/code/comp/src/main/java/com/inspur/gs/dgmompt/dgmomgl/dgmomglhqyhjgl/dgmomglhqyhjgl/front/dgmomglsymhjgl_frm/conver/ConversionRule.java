package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.dgmomglsymhjgl_frm.conver;

import java.lang.annotation.*;

/**
 * 转换规则
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ConversionRule {
    String type() default "";
    String regular() default "";
}
