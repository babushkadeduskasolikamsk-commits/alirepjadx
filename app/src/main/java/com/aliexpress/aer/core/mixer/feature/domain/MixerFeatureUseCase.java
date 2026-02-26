package com.aliexpress.aer.core.mixer.feature.domain;

import android.os.SystemClock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18512v1;
import p391lg.C18922a;

/* loaded from: classes4.dex */
public final class MixerFeatureUseCase {

    /* renamed from: a */
    public InterfaceC18512v1 f17864a;

    /* renamed from: b */
    public long f17865b;

    /* renamed from: e */
    public static /* synthetic */ void m20929e(MixerFeatureUseCase mixerFeatureUseCase, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = -1;
        }
        mixerFeatureUseCase.m20933d(j11);
    }

    /* renamed from: f */
    public static final Unit m20930f(MixerFeatureUseCase mixerFeatureUseCase, Throwable th2) {
        mixerFeatureUseCase.f17864a = null;
        return Unit.INSTANCE;
    }

    /* renamed from: b */
    public final Object m20931b(Continuation continuation) {
        return C18922a.f55258a.m60826a().m20927a(continuation);
    }

    /* renamed from: c */
    public final void m20932c() {
        m20929e(this, 0L, 1, null);
    }

    /* renamed from: d */
    public final void m20933d(long j11) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InterfaceC18512v1 interfaceC18512v1 = this.f17864a;
        if ((interfaceC18512v1 == null || !interfaceC18512v1.isActive()) && jElapsedRealtime - this.f17865b >= j11) {
            this.f17865b = jElapsedRealtime;
            InterfaceC18512v1 interfaceC18512v1M59116d = AbstractC18431j.m59116d(C18457p1.f53675a, C18527z0.m59437b(), null, new MixerFeatureUseCase$fetchAsync$1(this, null), 2, null);
            interfaceC18512v1M59116d.mo58278s(new Function1() { // from class: com.aliexpress.aer.core.mixer.feature.domain.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MixerFeatureUseCase.m20930f(this.f17866a, (Throwable) obj);
                }
            });
            this.f17864a = interfaceC18512v1M59116d;
        }
    }

    public String toString() {
        InterfaceC18512v1 interfaceC18512v1 = this.f17864a;
        return "asyncJob=" + (interfaceC18512v1 != null ? Boolean.valueOf(interfaceC18512v1.isActive()) : null) + ";lastAsyncInvocationMillis=" + this.f17865b;
    }
}
