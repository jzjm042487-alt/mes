package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver;

import java.lang.annotation.*;

/**
 * @author guozy
 * @date 2023年06月19日 15:03
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Association {
    boolean associationBe() default true;

    String propertyName() default "";
    boolean isInstance() default false;

}
