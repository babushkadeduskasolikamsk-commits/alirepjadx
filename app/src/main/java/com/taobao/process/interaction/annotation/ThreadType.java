package com.taobao.process.interaction.annotation;

import com.taobao.process.interaction.utils.executor.ExecutorType;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes5.dex */
public @interface ThreadType {
    ExecutorType value() default ExecutorType.SYNC;
}
