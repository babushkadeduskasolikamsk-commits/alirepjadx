package la0;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.internal.AbstractC18405i;

/* renamed from: la0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC18904a {
    /* renamed from: a */
    public static final void m60769a(Continuation continuation, Throwable th2) throws Throwable {
        if (th2 instanceof DispatchException) {
            th2 = ((DispatchException) th2).getCause();
        }
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(th2)));
        throw th2;
    }

    /* renamed from: b */
    public static final void m60770b(Continuation continuation, Continuation continuation2) throws Throwable {
        try {
            Continuation continuationIntercepted = IntrinsicsKt.intercepted(continuation);
            Result.Companion companion = Result.INSTANCE;
            AbstractC18405i.m59029b(continuationIntercepted, Result.m74317constructorimpl(Unit.INSTANCE));
        } catch (Throwable th2) {
            m60769a(continuation2, th2);
        }
    }

    /* renamed from: c */
    public static final void m60771c(Function2 function2, Object obj, Continuation continuation) {
        try {
            Continuation continuationIntercepted = IntrinsicsKt.intercepted(IntrinsicsKt.createCoroutineUnintercepted(function2, obj, continuation));
            Result.Companion companion = Result.INSTANCE;
            AbstractC18405i.m59029b(continuationIntercepted, Result.m74317constructorimpl(Unit.INSTANCE));
        } catch (Throwable th2) {
            m60769a(continuation, th2);
        }
    }
}
