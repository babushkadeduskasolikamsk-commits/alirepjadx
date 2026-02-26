package io.appmetrica.analytics.impl;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* renamed from: io.appmetrica.analytics.impl.m0 */
/* loaded from: classes6.dex */
public final class C16418m0 implements InterfaceC16628ua {

    /* renamed from: a */
    public final Handler f48118a;

    /* renamed from: b */
    public final ICommonExecutor f48119b;

    /* renamed from: c */
    public final ICommonExecutor f48120c;

    /* renamed from: d */
    public final C16672w4 f48121d;

    public C16418m0(@NonNull C16472o4 c16472o4) {
        this(c16472o4.m55176b(), c16472o4.m55176b().getHandler(), c16472o4.m55175a(), new C16672w4());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16628ua
    /* renamed from: a */
    public final void mo54966a(@NonNull AppMetricaConfig appMetricaConfig, @NonNull InterfaceC15792Ma interfaceC15792Ma) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16628ua
    @NonNull
    /* renamed from: b */
    public final C16070Y1 mo54967b() {
        return new C16070Y1(C16647v4.m55487h().m55490b(), this.f48120c);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16628ua
    @NonNull
    /* renamed from: c */
    public final ICommonExecutor mo54968c() {
        return this.f48119b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16628ua
    @NonNull
    /* renamed from: d */
    public final Handler mo54969d() {
        return this.f48118a;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16628ua
    @NonNull
    /* renamed from: e */
    public final InterfaceC16603ta mo54970e() {
        return new C15996V();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16628ua
    @NonNull
    /* renamed from: a */
    public final C16672w4 mo54965a() {
        return this.f48121d;
    }

    @VisibleForTesting
    public C16418m0(@NonNull ICommonExecutor iCommonExecutor, @NonNull Handler handler, @NonNull ICommonExecutor iCommonExecutor2, @NonNull C16672w4 c16672w4) {
        this.f48119b = iCommonExecutor;
        this.f48118a = handler;
        this.f48120c = iCommonExecutor2;
        this.f48121d = c16672w4;
    }
}
