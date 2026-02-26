package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.StartupParamsCallback;

/* renamed from: io.appmetrica.analytics.impl.Wk */
/* loaded from: classes6.dex */
public final class C16041Wk implements InterfaceC15516B6 {

    /* renamed from: a */
    public final /* synthetic */ StartupParamsCallback f47050a;

    /* renamed from: b */
    public final /* synthetic */ C16065Xk f47051b;

    public C16041Wk(C16065Xk c16065Xk, StartupParamsCallback startupParamsCallback) {
        this.f47051b = c16065Xk;
        this.f47050a = startupParamsCallback;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15516B6
    /* renamed from: a */
    public final void mo53660a(int i11, Bundle bundle) {
        this.f47051b.m54466b(bundle, this.f47050a);
    }
}
