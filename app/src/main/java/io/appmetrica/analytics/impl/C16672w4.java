package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* renamed from: io.appmetrica.analytics.impl.w4 */
/* loaded from: classes6.dex */
public final class C16672w4 {

    /* renamed from: a */
    public final SystemTimeProvider f48807a;

    public C16672w4() {
        this(new SystemTimeProvider());
    }

    /* renamed from: a */
    public final void m55534a() {
        this.f48807a.elapsedRealtime();
    }

    public C16672w4(SystemTimeProvider systemTimeProvider) {
        this.f48807a = systemTimeProvider;
    }
}
