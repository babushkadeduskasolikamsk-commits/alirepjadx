package io.appmetrica.analytics.impl;

import android.app.Activity;

/* renamed from: io.appmetrica.analytics.impl.k */
/* loaded from: classes6.dex */
public final class RunnableC16367k implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Activity f48022a;

    /* renamed from: b */
    public final /* synthetic */ C16417m f48023b;

    public RunnableC16367k(C16417m c16417m, Activity activity) {
        this.f48023b = c16417m;
        this.f48022a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f48023b.m55095a(this.f48022a);
    }
}
