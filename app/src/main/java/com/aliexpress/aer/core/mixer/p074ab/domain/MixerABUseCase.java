package com.aliexpress.aer.core.mixer.p074ab.domain;

import android.os.SystemClock;
import bg.C3379a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18512v1;

/* loaded from: classes.dex */
public final class MixerABUseCase {

    /* renamed from: a */
    public static final MixerABUseCase f17508a = new MixerABUseCase();

    /* renamed from: b */
    public static InterfaceC18512v1 f17509b;

    /* renamed from: c */
    public static long f17510c;

    /* renamed from: c */
    public static final void m20469c() {
        m20471e(0L, 1, null);
    }

    /* renamed from: d */
    public static final void m20470d(long j11) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InterfaceC18512v1 interfaceC18512v1 = f17509b;
        if ((interfaceC18512v1 == null || !interfaceC18512v1.isActive()) && jElapsedRealtime - f17510c >= j11) {
            f17510c = jElapsedRealtime;
            InterfaceC18512v1 interfaceC18512v1M59116d = AbstractC18431j.m59116d(C18457p1.f53675a, C18527z0.m59437b(), null, new MixerABUseCase$fetchABAsync$1(null), 2, null);
            interfaceC18512v1M59116d.mo58278s(new Function1() { // from class: com.aliexpress.aer.core.mixer.ab.domain.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MixerABUseCase.m20472f((Throwable) obj);
                }
            });
            f17509b = interfaceC18512v1M59116d;
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m20471e(long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = -1;
        }
        m20470d(j11);
    }

    /* renamed from: f */
    public static final Unit m20472f(Throwable th2) {
        f17509b = null;
        return Unit.INSTANCE;
    }

    /* renamed from: b */
    public final Object m20473b(Continuation continuation) {
        return C3379a.f11918a.m15200a().m20467a(continuation);
    }
}
