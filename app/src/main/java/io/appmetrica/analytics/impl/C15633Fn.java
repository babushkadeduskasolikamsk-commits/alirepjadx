package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;

/* renamed from: io.appmetrica.analytics.impl.Fn */
/* loaded from: classes6.dex */
public final class C15633Fn implements Consumer {

    /* renamed from: a */
    public final /* synthetic */ String f46126a;

    public C15633Fn(String str) {
        this.f46126a = str;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        C16408lf c16408lf = (C16408lf) obj;
        if (c16408lf.f46585b) {
            c16408lf.m54080a(5, this.f46126a);
        }
    }
}
