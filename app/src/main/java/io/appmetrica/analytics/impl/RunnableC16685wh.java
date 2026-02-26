package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.wh */
/* loaded from: classes6.dex */
public final class RunnableC16685wh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f48827a;

    /* renamed from: b */
    public final /* synthetic */ byte[] f48828b;

    /* renamed from: c */
    public final /* synthetic */ C15627Fh f48829c;

    public RunnableC16685wh(C15627Fh c15627Fh, String str, byte[] bArr) {
        this.f48829c = c15627Fh;
        this.f48827a = str;
        this.f48828b = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f48829c;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).setSessionExtra(this.f48827a, this.f48828b);
    }
}
