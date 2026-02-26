package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.C18403h;

/* renamed from: kotlinx.coroutines.p0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18456p0 {
    /* renamed from: a */
    public static final String m59194a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    /* renamed from: b */
    public static final String m59195b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* renamed from: c */
    public static final String m59196c(Continuation continuation) {
        Object objM74317constructorimpl;
        if (continuation instanceof C18403h) {
            return ((C18403h) continuation).toString();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(continuation + '@' + m59195b(continuation));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74320exceptionOrNullimpl(objM74317constructorimpl) != null) {
            objM74317constructorimpl = continuation.getClass().getName() + '@' + m59195b(continuation);
        }
        return (String) objM74317constructorimpl;
    }
}
