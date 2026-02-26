package ru.aliexpress.mobile.performance;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.aliexpress.mobile.performance.f */
/* loaded from: classes3.dex */
public final class C20992f {

    /* renamed from: a */
    public final String f62308a;

    /* renamed from: b */
    public final String f62309b;

    /* renamed from: c */
    public long f62310c;

    public C20992f(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f62308a = name;
        this.f62309b = str;
    }

    /* renamed from: a */
    public final long m67298a() {
        return this.f62310c;
    }

    /* renamed from: b */
    public final void m67299b(int i11) {
        this.f62310c += i11;
    }
}
