package com.gbox.fake.hook;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.jar:com/gbox/fake/hook/ProxyMethods.class */
public @interface ProxyMethods {
    String[] value() default {};
}
