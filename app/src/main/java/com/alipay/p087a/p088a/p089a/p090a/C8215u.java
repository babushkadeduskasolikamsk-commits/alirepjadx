package com.alipay.p087a.p088a.p089a.p090a;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: com.alipay.a.a.a.a.u */
/* loaded from: classes.dex */
public final class C8215u implements InvocationHandler {

    /* renamed from: a */
    public InterfaceC8197c f25309a;

    /* renamed from: b */
    public Class f25310b;

    /* renamed from: c */
    public C8216v f25311c;

    public C8215u(InterfaceC8197c interfaceC8197c, Class cls, C8216v c8216v) {
        this.f25309a = interfaceC8197c;
        this.f25310b = cls;
        this.f25311c = c8216v;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return this.f25311c.m30935a(method, objArr);
    }
}
