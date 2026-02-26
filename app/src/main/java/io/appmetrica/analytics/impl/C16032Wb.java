package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AnrListener;

/* renamed from: io.appmetrica.analytics.impl.Wb */
/* loaded from: classes6.dex */
public final class C16032Wb implements InterfaceC16192d {

    /* renamed from: a */
    public final /* synthetic */ AnrListener f47020a;

    public C16032Wb(AnrListener anrListener) {
        this.f47020a = anrListener;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16192d
    public final void onAppNotResponding() {
        this.f47020a.onAppNotResponding();
    }
}
