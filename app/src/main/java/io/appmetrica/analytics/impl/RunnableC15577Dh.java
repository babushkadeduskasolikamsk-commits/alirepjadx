package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.Dh */
/* loaded from: classes6.dex */
public final class RunnableC15577Dh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f46016a;

    /* renamed from: b */
    public final /* synthetic */ String f46017b;

    /* renamed from: c */
    public final /* synthetic */ C15627Fh f46018c;

    public RunnableC15577Dh(C15627Fh c15627Fh, String str, String str2) {
        this.f46018c = c15627Fh;
        this.f46016a = str;
        this.f46017b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f46018c;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).reportEvent(this.f46016a, this.f46017b);
    }
}
