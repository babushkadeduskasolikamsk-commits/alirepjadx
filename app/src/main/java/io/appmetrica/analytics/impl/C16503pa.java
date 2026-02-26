package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.HostRetryInfoProvider;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.pa */
/* loaded from: classes6.dex */
public final class C16503pa implements HostRetryInfoProvider {

    /* renamed from: a */
    public final C16657ve f48347a;

    /* renamed from: b */
    public final EnumC16531qd f48348b;

    public C16503pa(@NotNull C16657ve c16657ve, @NotNull EnumC16531qd enumC16531qd) {
        this.f48347a = c16657ve;
        this.f48348b = enumC16531qd;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.HostRetryInfoProvider
    public final long getLastAttemptTimeSeconds() {
        return this.f48347a.m55509a(this.f48348b, 0L);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.HostRetryInfoProvider
    public final int getNextSendAttemptNumber() {
        return this.f48347a.m55506a(this.f48348b, 1);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.HostRetryInfoProvider
    public final void saveLastAttemptTimeSeconds(long j11) {
        this.f48347a.m55513b(this.f48348b, j11).m55441b();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.HostRetryInfoProvider
    public final void saveNextSendAttemptNumber(int i11) {
        this.f48347a.m55512b(this.f48348b, i11).m55441b();
    }
}
