package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.internal.C18429y;

/* renamed from: kotlinx.coroutines.flow.internal.p */
/* loaded from: classes3.dex */
public abstract class AbstractC18334p {
    /* renamed from: b */
    public static final void m58876b(final SafeCollector safeCollector, CoroutineContext coroutineContext) {
        if (((Number) coroutineContext.fold(0, new Function2() { // from class: kotlinx.coroutines.flow.internal.n
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AbstractC18334p.m58877c(safeCollector, ((Integer) obj).intValue(), (CoroutineContext.Element) obj2));
            }
        })).intValue() == safeCollector.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + safeCollector.collectContext + ",\n\t\tbut emission happened in " + coroutineContext + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* renamed from: c */
    public static final int m58877c(SafeCollector safeCollector, int i11, CoroutineContext.Element element) {
        CoroutineContext.Key<?> key = element.getKey();
        CoroutineContext.Element element2 = safeCollector.collectContext.get(key);
        if (key != InterfaceC18512v1.f53781m0) {
            if (element != element2) {
                return Integer.MIN_VALUE;
            }
            return i11 + 1;
        }
        InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) element2;
        Intrinsics.checkNotNull(element, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        InterfaceC18512v1 interfaceC18512v1M58878d = m58878d((InterfaceC18512v1) element, interfaceC18512v1);
        if (interfaceC18512v1M58878d == interfaceC18512v1) {
            return interfaceC18512v1 == null ? i11 : i11 + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC18512v1M58878d + ", expected child of " + interfaceC18512v1 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    /* renamed from: d */
    public static final InterfaceC18512v1 m58878d(InterfaceC18512v1 interfaceC18512v1, InterfaceC18512v1 interfaceC18512v12) {
        while (interfaceC18512v1 != null) {
            if (interfaceC18512v1 == interfaceC18512v12 || !(interfaceC18512v1 instanceof C18429y)) {
                return interfaceC18512v1;
            }
            interfaceC18512v1 = ((C18429y) interfaceC18512v1).m58274m0();
        }
        return null;
    }
}
