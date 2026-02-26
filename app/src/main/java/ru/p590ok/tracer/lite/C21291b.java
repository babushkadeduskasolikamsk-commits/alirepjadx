package ru.p590ok.tracer.lite;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.ok.tracer.lite.b */
/* loaded from: classes6.dex */
public final class C21291b {

    /* renamed from: a */
    public final String f63198a;

    /* renamed from: b */
    public final String f63199b;

    /* renamed from: c */
    public final String f63200c;

    public C21291b(String packageName, String versionName, String str) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        this.f63198a = packageName;
        this.f63199b = versionName;
        this.f63200c = str;
    }

    /* renamed from: a */
    public final String m68462a() {
        return this.f63200c;
    }

    /* renamed from: b */
    public final String m68463b() {
        return this.f63198a;
    }

    /* renamed from: c */
    public final String m68464c() {
        return this.f63199b;
    }
}
