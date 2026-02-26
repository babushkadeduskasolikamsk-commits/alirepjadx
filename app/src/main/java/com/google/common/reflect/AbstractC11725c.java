package com.google.common.reflect;

import com.google.common.base.AbstractC11267o;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* renamed from: com.google.common.reflect.c */
/* loaded from: classes5.dex */
public abstract class AbstractC11725c {
    public final Type capture() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        AbstractC11267o.m40610k(genericSuperclass instanceof ParameterizedType, "%s isn't parameterized", genericSuperclass);
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }
}
