package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.FlowCoroutineKt;

/* loaded from: classes6.dex */
public abstract /* synthetic */ class FlowKt__DelayKt {
    /* renamed from: b */
    public static final InterfaceC18294d m58655b(InterfaceC18294d interfaceC18294d, final long j11) {
        if (j11 >= 0) {
            return j11 == 0 ? interfaceC18294d : m58657d(interfaceC18294d, new Function1() { // from class: kotlinx.coroutines.flow.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Long.valueOf(FlowKt__DelayKt.m58656c(j11, obj));
                }
            });
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative");
    }

    /* renamed from: c */
    public static final long m58656c(long j11, Object obj) {
        return j11;
    }

    /* renamed from: d */
    public static final InterfaceC18294d m58657d(InterfaceC18294d interfaceC18294d, Function1 function1) {
        return FlowCoroutineKt.m58858b(new FlowKt__DelayKt$debounceInternal$1(function1, interfaceC18294d, null));
    }

    /* renamed from: e */
    public static final ReceiveChannel m58658e(InterfaceC18448n0 interfaceC18448n0, long j11) {
        return ProduceKt.m58528d(interfaceC18448n0, null, 0, new FlowKt__DelayKt$fixedPeriodTicker$1(j11, null), 1, null);
    }
}
