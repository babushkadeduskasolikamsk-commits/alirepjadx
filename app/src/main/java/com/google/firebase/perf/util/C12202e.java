package com.google.firebase.perf.util;

import java.util.NoSuchElementException;

/* renamed from: com.google.firebase.perf.util.e */
/* loaded from: classes.dex */
public final class C12202e {

    /* renamed from: a */
    public final Object f36704a;

    public C12202e() {
        this.f36704a = null;
    }

    /* renamed from: a */
    public static C12202e m43877a() {
        return new C12202e();
    }

    /* renamed from: b */
    public static C12202e m43878b(Object obj) {
        return obj == null ? m43877a() : m43879e(obj);
    }

    /* renamed from: e */
    public static C12202e m43879e(Object obj) {
        return new C12202e(obj);
    }

    /* renamed from: c */
    public Object m43880c() {
        Object obj = this.f36704a;
        if (obj != null) {
            return obj;
        }
        throw new NoSuchElementException("No value present");
    }

    /* renamed from: d */
    public boolean m43881d() {
        return this.f36704a != null;
    }

    public C12202e(Object obj) {
        if (obj != null) {
            this.f36704a = obj;
            return;
        }
        throw new NullPointerException("value for optional is empty.");
    }
}
