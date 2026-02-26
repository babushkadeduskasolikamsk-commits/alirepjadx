package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.hh */
/* loaded from: classes6.dex */
public final class RunnableC16310hh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f47835a;

    /* renamed from: b */
    public final /* synthetic */ Throwable f47836b;

    /* renamed from: c */
    public final /* synthetic */ C15627Fh f47837c;

    public RunnableC16310hh(C15627Fh c15627Fh, String str, Throwable th2) {
        this.f47837c = c15627Fh;
        this.f47835a = str;
        this.f47836b = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f47837c;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).reportError(this.f47835a, this.f47836b);
    }
}
