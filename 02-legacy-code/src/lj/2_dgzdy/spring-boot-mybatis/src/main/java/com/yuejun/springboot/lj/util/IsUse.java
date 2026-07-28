package com.yuejun.springboot.lj.util;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface IsUse {
    int value() default 0;
}
