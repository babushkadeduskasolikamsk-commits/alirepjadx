package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;

/* renamed from: io.appmetrica.analytics.impl.G */
/* loaded from: classes6.dex */
public final class C15634G implements Provider {

    /* renamed from: a */
    public final /* synthetic */ Context f46127a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC16211di f46128b;

    /* renamed from: c */
    public final /* synthetic */ C15659H f46129c;

    public C15634G(C15659H c15659h, Context context, InterfaceC16211di interfaceC16211di) {
        this.f46129c = c15659h;
        this.f46127a = context;
        this.f46128b = interfaceC16211di;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Provider
    public final Object get() {
        return this.f46129c.f46164a.mo53759a(this.f46127a, this.f46128b);
    }
}
