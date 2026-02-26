package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.AbstractC18408j0;
import kotlinx.coroutines.internal.C18429y;
import la0.AbstractC18904a;
import la0.AbstractC18905b;

/* renamed from: kotlinx.coroutines.j */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC18431j {
    /* renamed from: a */
    public static final InterfaceC18468s0 m59113a(InterfaceC18448n0 interfaceC18448n0, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        CoroutineContext coroutineContextM58914k = AbstractC18377g0.m58914k(interfaceC18448n0, coroutineContext);
        C18503t0 c18189a2 = coroutineStart.isLazy() ? new C18189a2(coroutineContextM58914k, function2) : new C18503t0(coroutineContextM58914k, true);
        c18189a2.m58315d1(coroutineStart, c18189a2, function2);
        return c18189a2;
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC18468s0 m59114b(InterfaceC18448n0 interfaceC18448n0, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return AbstractC18380h.m58940a(interfaceC18448n0, coroutineContext, coroutineStart, function2);
    }

    /* renamed from: c */
    public static final InterfaceC18512v1 m59115c(InterfaceC18448n0 interfaceC18448n0, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        CoroutineContext coroutineContextM58914k = AbstractC18377g0.m58914k(interfaceC18448n0, coroutineContext);
        C18442l2 c18194b2 = coroutineStart.isLazy() ? new C18194b2(coroutineContextM58914k, function2) : new C18442l2(coroutineContextM58914k, true);
        c18194b2.m58315d1(coroutineStart, c18194b2, function2);
        return c18194b2;
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceC18512v1 m59116d(InterfaceC18448n0 interfaceC18448n0, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return AbstractC18380h.m58942c(interfaceC18448n0, coroutineContext, coroutineStart, function2);
    }

    /* renamed from: e */
    public static final Object m59117e(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) {
        Object objM59393f1;
        CoroutineContext context = continuation.get$context();
        CoroutineContext coroutineContextM58913j = AbstractC18377g0.m58913j(context, coroutineContext);
        AbstractC18520x1.m59422i(coroutineContextM58913j);
        if (coroutineContextM58913j == context) {
            C18429y c18429y = new C18429y(coroutineContextM58913j, continuation);
            objM59393f1 = AbstractC18905b.m60775d(c18429y, c18429y, function2);
        } else {
            ContinuationInterceptor.Companion key = ContinuationInterceptor.INSTANCE;
            if (Intrinsics.areEqual(coroutineContextM58913j.get(key), context.get(key))) {
                C18525y2 c18525y2 = new C18525y2(coroutineContextM58913j, continuation);
                CoroutineContext context2 = c18525y2.get$context();
                Object objM59044i = AbstractC18408j0.m59044i(context2, null);
                try {
                    Object objM60775d = AbstractC18905b.m60775d(c18525y2, c18525y2, function2);
                    AbstractC18408j0.m59041f(context2, objM59044i);
                    objM59393f1 = objM60775d;
                } catch (Throwable th2) {
                    AbstractC18408j0.m59041f(context2, objM59044i);
                    throw th2;
                }
            } else {
                C18511v0 c18511v0 = new C18511v0(coroutineContextM58913j, continuation);
                AbstractC18904a.m60771c(function2, c18511v0, c18511v0);
                objM59393f1 = c18511v0.m59393f1();
            }
        }
        if (objM59393f1 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59393f1;
    }
}
