package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* renamed from: kotlinx.coroutines.c0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18197c0 {
    /* renamed from: a */
    public static final Object m58325a(Object obj, Continuation continuation) {
        if (!(obj instanceof C18192b0)) {
            return Result.m74317constructorimpl(obj);
        }
        Result.Companion companion = Result.INSTANCE;
        return Result.m74317constructorimpl(ResultKt.createFailure(((C18192b0) obj).f53312a));
    }

    /* renamed from: b */
    public static final Object m58326b(Object obj) {
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(obj);
        return thM74320exceptionOrNullimpl == null ? obj : new C18192b0(thM74320exceptionOrNullimpl, false, 2, null);
    }

    /* renamed from: c */
    public static final Object m58327c(Object obj, InterfaceC18443m interfaceC18443m) {
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(obj);
        return thM74320exceptionOrNullimpl == null ? obj : new C18192b0(thM74320exceptionOrNullimpl, false, 2, null);
    }
}
