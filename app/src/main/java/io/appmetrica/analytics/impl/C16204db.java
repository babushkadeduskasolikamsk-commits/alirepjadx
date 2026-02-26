package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.SystemClock;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* renamed from: io.appmetrica.analytics.impl.db */
/* loaded from: classes6.dex */
public final class C16204db {

    /* renamed from: a */
    public final Handler f47528a;

    /* renamed from: b */
    public final AbstractC16095Z2 f47529b;

    /* renamed from: c */
    public final RunnableC16229eb f47530c;

    public C16204db(Handler handler, AbstractC16095Z2 abstractC16095Z2) {
        this.f47528a = handler;
        this.f47529b = abstractC16095Z2;
        this.f47530c = new RunnableC16229eb(handler, abstractC16095Z2);
    }

    /* renamed from: a */
    public static void m54707a(Handler handler, AbstractC16095Z2 abstractC16095Z2, Runnable runnable) {
        handler.removeCallbacks(runnable, abstractC16095Z2.f47166b.f47799b.getApiKey());
        handler.postAtTime(runnable, abstractC16095Z2.f47166b.f47799b.getApiKey(), SystemClock.uptimeMillis() + (((Integer) WrapUtils.getOrDefault(abstractC16095Z2.f47166b.f47799b.getSessionTimeout(), 10)).intValue() * 500));
    }
}
