package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.ih */
/* loaded from: classes6.dex */
public final class RunnableC16335ih implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f47914a;

    /* renamed from: b */
    public final /* synthetic */ String f47915b;

    /* renamed from: c */
    public final /* synthetic */ Throwable f47916c;

    /* renamed from: d */
    public final /* synthetic */ C15627Fh f47917d;

    public RunnableC16335ih(C15627Fh c15627Fh, String str, String str2, Throwable th2) {
        this.f47917d = c15627Fh;
        this.f47914a = str;
        this.f47915b = str2;
        this.f47916c = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f47917d;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).reportError(this.f47914a, this.f47915b, this.f47916c);
    }
}
