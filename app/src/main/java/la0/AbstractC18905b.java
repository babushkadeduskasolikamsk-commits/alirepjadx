package la0;

import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.AbstractC18528z1;
import kotlinx.coroutines.C18192b0;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.AbstractC18408j0;
import kotlinx.coroutines.internal.C18429y;

/* renamed from: la0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC18905b {
    /* renamed from: a */
    public static final Void m60772a(C18429y c18429y, DispatchException dispatchException) throws Throwable {
        c18429y.m58286z0(new C18192b0(dispatchException.getCause(), false, 2, null));
        throw dispatchException.getCause();
    }

    /* renamed from: b */
    public static final boolean m60773b(C18429y c18429y, Throwable th2) {
        return ((th2 instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th2).coroutine == c18429y) ? false : true;
    }

    /* renamed from: c */
    public static final void m60774c(Function2 function2, Object obj, Continuation continuation) {
        Continuation continuationProbeCoroutineCreated = DebugProbesKt.probeCoroutineCreated(continuation);
        try {
            CoroutineContext context = continuationProbeCoroutineCreated.get$context();
            Object objM59044i = AbstractC18408j0.m59044i(context, null);
            try {
                DebugProbesKt.probeCoroutineResumed(continuationProbeCoroutineCreated);
                Object objWrapWithContinuationImpl = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt.wrapWithContinuationImpl(function2, obj, continuationProbeCoroutineCreated) : ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(obj, continuationProbeCoroutineCreated);
                AbstractC18408j0.m59041f(context, objM59044i);
                if (objWrapWithContinuationImpl != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    continuationProbeCoroutineCreated.resumeWith(Result.m74317constructorimpl(objWrapWithContinuationImpl));
                }
            } catch (Throwable th2) {
                AbstractC18408j0.m59041f(context, objM59044i);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            if (th instanceof DispatchException) {
                th = ((DispatchException) th).getCause();
            }
            Result.Companion companion = Result.INSTANCE;
            continuationProbeCoroutineCreated.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(th)));
        }
    }

    /* renamed from: d */
    public static final Object m60775d(C18429y c18429y, Object obj, Function2 function2) {
        return m60777f(c18429y, true, obj, function2);
    }

    /* renamed from: e */
    public static final Object m60776e(C18429y c18429y, Object obj, Function2 function2) {
        return m60777f(c18429y, false, obj, function2);
    }

    /* renamed from: f */
    public static final Object m60777f(C18429y c18429y, boolean z11, Object obj, Function2 function2) throws Throwable {
        Object c18192b0;
        try {
            c18192b0 = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt.wrapWithContinuationImpl(function2, obj, c18429y) : ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(obj, c18429y);
        } catch (DispatchException e11) {
            m60772a(c18429y, e11);
            throw new KotlinNothingValueException();
        } catch (Throwable th2) {
            c18192b0 = new C18192b0(th2, false, 2, null);
        }
        if (c18192b0 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        Object objM58220A0 = c18429y.m58220A0(c18192b0);
        if (objM58220A0 == AbstractC18528z1.f53797b) {
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        c18429y.mo59108e1();
        if (!(objM58220A0 instanceof C18192b0)) {
            return AbstractC18528z1.m59446h(objM58220A0);
        }
        if (z11 || m60773b(c18429y, ((C18192b0) objM58220A0).f53312a)) {
            throw ((C18192b0) objM58220A0).f53312a;
        }
        if (c18192b0 instanceof C18192b0) {
            throw ((C18192b0) c18192b0).f53312a;
        }
        return c18192b0;
    }
}
