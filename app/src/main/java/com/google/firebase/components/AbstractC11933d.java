package com.google.firebase.components;

import java.util.Set;
import k40.InterfaceC17675a;
import k40.InterfaceC17676b;

/* renamed from: com.google.firebase.components.d */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC11933d {
    /* renamed from: a */
    public static Object m42996a(InterfaceC11934e interfaceC11934e, Qualified qualified) {
        InterfaceC17676b interfaceC17676bMo42960b = interfaceC11934e.mo42960b(qualified);
        if (interfaceC17676bMo42960b == null) {
            return null;
        }
        return interfaceC17676bMo42960b.get();
    }

    /* renamed from: b */
    public static Object m42997b(InterfaceC11934e interfaceC11934e, Class cls) {
        return interfaceC11934e.mo42963e(Qualified.m42954b(cls));
    }

    /* renamed from: c */
    public static InterfaceC17675a m42998c(InterfaceC11934e interfaceC11934e, Class cls) {
        return interfaceC11934e.mo42966h(Qualified.m42954b(cls));
    }

    /* renamed from: d */
    public static InterfaceC17676b m42999d(InterfaceC11934e interfaceC11934e, Class cls) {
        return interfaceC11934e.mo42960b(Qualified.m42954b(cls));
    }

    /* renamed from: e */
    public static Set m43000e(InterfaceC11934e interfaceC11934e, Qualified qualified) {
        return (Set) interfaceC11934e.mo42962d(qualified).get();
    }

    /* renamed from: f */
    public static Set m43001f(InterfaceC11934e interfaceC11934e, Class cls) {
        return interfaceC11934e.mo42961c(Qualified.m42954b(cls));
    }
}
