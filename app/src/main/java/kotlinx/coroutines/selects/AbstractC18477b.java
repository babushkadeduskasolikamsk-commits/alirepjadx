package kotlinx.coroutines.selects;

import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DelayKt;

/* renamed from: kotlinx.coroutines.selects.b */
/* loaded from: classes3.dex */
public abstract class AbstractC18477b {
    /* renamed from: a */
    public static final void m59299a(InterfaceC18478c interfaceC18478c, long j11, Function1 function1) {
        interfaceC18478c.mo59278a(new OnTimeout(j11).m59265c(), function1);
    }

    /* renamed from: b */
    public static final void m59300b(InterfaceC18478c interfaceC18478c, long j11, Function1 function1) {
        m59299a(interfaceC18478c, DelayKt.m58193e(j11), function1);
    }
}
