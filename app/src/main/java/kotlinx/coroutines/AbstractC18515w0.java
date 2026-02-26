package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.AbstractC18408j0;
import kotlinx.coroutines.internal.C18403h;
import ma0.AbstractRunnableC19076g;

/* renamed from: kotlinx.coroutines.w0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18515w0 extends AbstractRunnableC19076g {

    /* renamed from: c */
    public int f53786c;

    public AbstractC18515w0(int i11) {
        this.f53786c = i11;
    }

    /* renamed from: a */
    public void mo59168a(Object obj, Throwable th2) {
    }

    /* renamed from: c */
    public abstract Continuation mo59018c();

    /* renamed from: d */
    public Throwable mo59169d(Object obj) {
        C18192b0 c18192b0 = obj instanceof C18192b0 ? (C18192b0) obj : null;
        if (c18192b0 != null) {
            return c18192b0.f53312a;
        }
        return null;
    }

    /* renamed from: e */
    public Object mo59170e(Object obj) {
        return obj;
    }

    /* renamed from: f */
    public final void m59407f(Throwable th2) {
        AbstractC18436k0.m59122a(mo59018c().get$context(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
    }

    /* renamed from: g */
    public abstract Object mo59019g();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation continuationMo59018c = mo59018c();
            Intrinsics.checkNotNull(continuationMo59018c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C18403h c18403h = (C18403h) continuationMo59018c;
            Continuation continuation = c18403h.f53606e;
            Object obj = c18403h.f53608g;
            CoroutineContext context = continuation.get$context();
            Object objM59044i = AbstractC18408j0.m59044i(context, obj);
            InterfaceC18512v1 interfaceC18512v1 = null;
            C18525y2 c18525y2M58916m = objM59044i != AbstractC18408j0.f53611a ? AbstractC18377g0.m58916m(continuation, context, objM59044i) : null;
            try {
                CoroutineContext context2 = continuation.get$context();
                Object objMo59019g = mo59019g();
                Throwable thMo59169d = mo59169d(objMo59019g);
                if (thMo59169d == null && AbstractC18519x0.m59410b(this.f53786c)) {
                    interfaceC18512v1 = (InterfaceC18512v1) context2.get(InterfaceC18512v1.f53781m0);
                }
                if (interfaceC18512v1 != null && !interfaceC18512v1.isActive()) {
                    CancellationException cancellationExceptionMo58269j = interfaceC18512v1.mo58269j();
                    mo59168a(objMo59019g, cancellationExceptionMo58269j);
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(cancellationExceptionMo58269j)));
                } else if (thMo59169d != null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(thMo59169d)));
                } else {
                    Result.Companion companion3 = Result.INSTANCE;
                    continuation.resumeWith(Result.m74317constructorimpl(mo59170e(objMo59019g)));
                }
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
        } catch (DispatchException e11) {
            AbstractC18436k0.m59122a(mo59018c().get$context(), e11.getCause());
        } catch (Throwable th3) {
            m59407f(th3);
        }
    }
}
