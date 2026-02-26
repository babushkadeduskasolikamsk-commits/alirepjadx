package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.mh */
/* loaded from: classes6.dex */
public final class RunnableC16435mh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f48159a;

    /* renamed from: b */
    public final /* synthetic */ C15627Fh f48160b;

    public RunnableC16435mh(C15627Fh c15627Fh, String str) {
        this.f48160b = c15627Fh;
        this.f48159a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f48160b;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).setUserProfileID(this.f48159a);
    }
}
