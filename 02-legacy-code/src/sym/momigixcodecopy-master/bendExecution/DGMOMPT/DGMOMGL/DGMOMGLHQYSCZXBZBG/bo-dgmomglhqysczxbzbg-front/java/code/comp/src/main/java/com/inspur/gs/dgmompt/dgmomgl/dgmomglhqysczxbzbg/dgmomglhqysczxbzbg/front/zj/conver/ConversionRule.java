package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.zj.conver;

import java.lang.annotation.*;

/**
 * @author guozy
 * @date 2023年06月19日 15:03
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ConversionRule {
    String type() default "";
    String regular() default "";
}
