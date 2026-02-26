package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.Ch */
/* loaded from: classes6.dex */
public final class RunnableC15552Ch implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f45967a;

    /* renamed from: b */
    public final /* synthetic */ C15627Fh f45968b;

    public RunnableC15552Ch(C15627Fh c15627Fh, String str) {
        this.f45968b = c15627Fh;
        this.f45967a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f45968b;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).reportEvent(this.f45967a);
    }
}
