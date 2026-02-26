package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;

/* renamed from: io.appmetrica.analytics.impl.fa */
/* loaded from: classes6.dex */
public final class C16253fa implements InterfaceC15529Bj {
    @Override // io.appmetrica.analytics.impl.InterfaceC15529Bj
    public final void onCreate() {
        NetworkServiceLocator.getInstance().onCreate();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15529Bj
    public final void onDestroy() {
        NetworkServiceLocator.getInstance().onDestroy();
    }
}
