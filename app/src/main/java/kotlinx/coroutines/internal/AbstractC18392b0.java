package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import p001a.C0001a;

/* renamed from: kotlinx.coroutines.internal.b0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18392b0 {

    /* renamed from: a */
    public static final StackTraceElement f53595a = new C0001a().m1a();

    /* renamed from: b */
    public static final String f53596b;

    /* renamed from: c */
    public static final String f53597c;

    static {
        Object objM74317constructorimpl;
        Object objM74317constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74320exceptionOrNullimpl(objM74317constructorimpl) != null) {
            objM74317constructorimpl = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f53596b = (String) objM74317constructorimpl;
        try {
            objM74317constructorimpl2 = Result.m74317constructorimpl(AbstractC18392b0.class.getCanonicalName());
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            objM74317constructorimpl2 = Result.m74317constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m74320exceptionOrNullimpl(objM74317constructorimpl2) != null) {
            objM74317constructorimpl2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f53597c = (String) objM74317constructorimpl2;
    }

    /* renamed from: a */
    public static final Throwable m58981a(Throwable th2) {
        return th2;
    }
}
