package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;

/* renamed from: io.appmetrica.analytics.impl.Gn */
/* loaded from: classes6.dex */
public final class C15658Gn implements Consumer {

    /* renamed from: a */
    public final /* synthetic */ Throwable f46162a;

    /* renamed from: b */
    public final /* synthetic */ String f46163b = "WebView interface setup failed because of an exception.";

    public C15658Gn(Throwable th2) {
        this.f46162a = th2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        C16408lf c16408lf = (C16408lf) obj;
        if (c16408lf.f46585b) {
            c16408lf.m54084a(this.f46162a, this.f46163b);
        }
    }
}
