package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.internal.AbstractC18405i;
import kotlinx.coroutines.internal.C18403h;

/* renamed from: kotlinx.coroutines.c3 */
/* loaded from: classes6.dex */
public abstract class AbstractC18200c3 {
    /* renamed from: a */
    public static final Object m58331a(Continuation continuation) {
        Object coroutine_suspended;
        CoroutineContext coroutineContext = continuation.get$context();
        AbstractC18520x1.m59422i(coroutineContext);
        Continuation continuationIntercepted = IntrinsicsKt.intercepted(continuation);
        C18403h c18403h = continuationIntercepted instanceof C18403h ? (C18403h) continuationIntercepted : null;
        if (c18403h == null) {
            coroutine_suspended = Unit.INSTANCE;
        } else {
            if (AbstractC18405i.m59031d(c18403h.f53605d, coroutineContext)) {
                c18403h.m59022k(coroutineContext, Unit.INSTANCE);
            } else {
                C18195b3 c18195b3 = new C18195b3();
                CoroutineContext coroutineContextPlus = coroutineContext.plus(c18195b3);
                Unit unit = Unit.INSTANCE;
                c18403h.m59022k(coroutineContextPlus, unit);
                coroutine_suspended = (!c18195b3.f53315a || AbstractC18405i.m59032e(c18403h)) ? IntrinsicsKt.getCOROUTINE_SUSPENDED() : unit;
            }
            coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return coroutine_suspended == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.INSTANCE;
    }
}
