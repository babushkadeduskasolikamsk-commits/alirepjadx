package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.Ah */
/* loaded from: classes6.dex */
public final class RunnableC15502Ah implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f45881a;

    /* renamed from: b */
    public final /* synthetic */ String f45882b;

    /* renamed from: c */
    public final /* synthetic */ C15627Fh f45883c;

    public RunnableC15502Ah(C15627Fh c15627Fh, String str, String str2) {
        this.f45883c = c15627Fh;
        this.f45881a = str;
        this.f45882b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f45883c;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).putAppEnvironmentValue(this.f45881a, this.f45882b);
    }
}
