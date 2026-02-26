package com.google.firebase.components;

import k40.InterfaceC17676b;

/* renamed from: com.google.firebase.components.u */
/* loaded from: classes.dex */
public class C11950u implements InterfaceC17676b {

    /* renamed from: c */
    public static final Object f36117c = new Object();

    /* renamed from: a */
    public volatile Object f36118a = f36117c;

    /* renamed from: b */
    public volatile InterfaceC17676b f36119b;

    public C11950u(InterfaceC17676b interfaceC17676b) {
        this.f36119b = interfaceC17676b;
    }

    @Override // k40.InterfaceC17676b
    public Object get() {
        Object obj;
        Object obj2 = this.f36118a;
        Object obj3 = f36117c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f36118a;
                if (obj == obj3) {
                    obj = this.f36119b.get();
                    this.f36118a = obj;
                    this.f36119b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
