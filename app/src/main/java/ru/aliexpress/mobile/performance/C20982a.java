package ru.aliexpress.mobile.performance;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.aliexpress.mobile.performance.a */
/* loaded from: classes3.dex */
public final class C20982a {

    /* renamed from: a */
    public final String f62302a;

    /* renamed from: b */
    public final String f62303b;

    /* renamed from: c */
    public final String f62304c;

    public C20982a(String platform, String packageName, String version) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(version, "version");
        this.f62302a = platform;
        this.f62303b = packageName;
        this.f62304c = version;
    }

    /* renamed from: a */
    public final String m67283a() {
        return this.f62303b;
    }

    /* renamed from: b */
    public final String m67284b() {
        return this.f62302a;
    }

    /* renamed from: c */
    public final String m67285c() {
        return this.f62304c;
    }
}
