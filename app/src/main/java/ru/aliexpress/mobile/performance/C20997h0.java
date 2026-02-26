package ru.aliexpress.mobile.performance;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19730t;

/* renamed from: ru.aliexpress.mobile.performance.h0 */
/* loaded from: classes3.dex */
public final class C20997h0 {

    /* renamed from: a */
    public final String f62314a;

    /* renamed from: b */
    public final C19730t f62315b;

    public C20997h0(String baseUrl) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.f62314a = baseUrl;
        this.f62315b = C19730t.f58162l.m63354d(baseUrl);
    }

    /* renamed from: a */
    public final C19730t m67305a() {
        return this.f62315b.m63300k().m63318c("api/v0/upload").m63321f();
    }
}
