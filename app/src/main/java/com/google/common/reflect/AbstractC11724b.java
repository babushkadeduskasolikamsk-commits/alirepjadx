package com.google.common.reflect;

import com.google.common.base.AbstractC11267o;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/* renamed from: com.google.common.reflect.b */
/* loaded from: classes5.dex */
public abstract class AbstractC11724b {
    /* renamed from: a */
    public static Object m41820a(Class cls, InvocationHandler invocationHandler) {
        AbstractC11267o.m40615p(invocationHandler);
        AbstractC11267o.m40610k(cls.isInterface(), "%s is not an interface", cls);
        return cls.cast(Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, invocationHandler));
    }
}
