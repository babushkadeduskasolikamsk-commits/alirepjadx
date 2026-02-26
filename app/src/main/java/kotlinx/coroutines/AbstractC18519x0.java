package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.AbstractC18405i;
import kotlinx.coroutines.internal.AbstractC18408j0;
import kotlinx.coroutines.internal.C18403h;

/* renamed from: kotlinx.coroutines.x0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18519x0 {
    /* renamed from: a */
    public static final void m59409a(AbstractC18515w0 abstractC18515w0, int i11) {
        Continuation continuationMo59018c = abstractC18515w0.mo59018c();
        boolean z11 = i11 == 4;
        if (z11 || !(continuationMo59018c instanceof C18403h) || m59410b(i11) != m59410b(abstractC18515w0.f53786c)) {
            m59412d(abstractC18515w0, continuationMo59018c, z11);
            return;
        }
        C18403h c18403h = (C18403h) continuationMo59018c;
        AbstractC18385i0 abstractC18385i0 = c18403h.f53605d;
        CoroutineContext context = c18403h.get$context();
        if (AbstractC18405i.m59031d(abstractC18385i0, context)) {
            AbstractC18405i.m59030c(abstractC18385i0, context, abstractC18515w0);
        } else {
            m59413e(abstractC18515w0);
        }
    }

    /* renamed from: b */
    public static final boolean m59410b(int i11) {
        return i11 == 1 || i11 == 2;
    }

    /* renamed from: c */
    public static final boolean m59411c(int i11) {
        return i11 == 2;
    }

    /* renamed from: d */
    public static final void m59412d(AbstractC18515w0 abstractC18515w0, Continuation continuation, boolean z11) {
        Object objMo59170e;
        Object objMo59019g = abstractC18515w0.mo59019g();
        Throwable thMo59169d = abstractC18515w0.mo59169d(objMo59019g);
        if (thMo59169d != null) {
            Result.Companion companion = Result.INSTANCE;
            objMo59170e = ResultKt.createFailure(thMo59169d);
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            objMo59170e = abstractC18515w0.mo59170e(objMo59019g);
        }
        Object objM74317constructorimpl = Result.m74317constructorimpl(objMo59170e);
        if (!z11) {
            continuation.resumeWith(objM74317constructorimpl);
            return;
        }
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C18403h c18403h = (C18403h) continuation;
        Continuation continuation2 = c18403h.f53606e;
        Object obj = c18403h.f53608g;
        CoroutineContext context = continuation2.get$context();
        Object objM59044i = AbstractC18408j0.m59044i(context, obj);
        C18525y2 c18525y2M58916m = objM59044i != AbstractC18408j0.f53611a ? AbstractC18377g0.m58916m(continuation2, context, objM59044i) : null;
        try {
            c18403h.f53606e.resumeWith(objM74317constructorimpl);
            Unit unit = Unit.INSTANCE;
            if (c18525y2M58916m == null || c18525y2M58916m.m59433f1()) {
                AbstractC18408j0.m59041f(context, objM59044i);
            }
        } catch (Throwable th2) {
            if (c18525y2M58916m == null || c18525y2M58916m.m59433f1()) {
                AbstractC18408j0.m59041f(context, objM59044i);
            }
            throw th2;
        }
    }

    /* renamed from: e */
    public static final void m59413e(AbstractC18515w0 abstractC18515w0) {
        AbstractC18235f1 abstractC18235f1M59208b = C18462q2.f53679a.m59208b();
        if (abstractC18235f1M59208b.m58623W0()) {
            abstractC18235f1M59208b.m58620F0(abstractC18515w0);
            return;
        }
        abstractC18235f1M59208b.m58622Q0(true);
        try {
            m59412d(abstractC18515w0, abstractC18515w0.mo59018c(), true);
            do {
            } while (abstractC18235f1M59208b.m58626f1());
        } finally {
            try {
            } finally {
            }
        }
    }
}
