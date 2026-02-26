package kotlinx.coroutines;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.AbstractCoroutineContextKey;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.internal.AbstractC18405i;
import kotlinx.coroutines.internal.AbstractC18411l;
import kotlinx.coroutines.internal.C18403h;
import kotlinx.coroutines.internal.C18409k;

/* renamed from: kotlinx.coroutines.i0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18385i0 extends AbstractCoroutineContextElement implements ContinuationInterceptor {

    /* renamed from: a */
    public static final a f53588a = new a(null);

    /* renamed from: kotlinx.coroutines.i0$a */
    public static final class a extends AbstractCoroutineContextKey {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static final AbstractC18385i0 m58955b(CoroutineContext.Element element) {
            if (element instanceof AbstractC18385i0) {
                return (AbstractC18385i0) element;
            }
            return null;
        }

        public a() {
            super(ContinuationInterceptor.INSTANCE, new Function1() { // from class: kotlinx.coroutines.h0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC18385i0.a.m58955b((CoroutineContext.Element) obj);
                }
            });
        }
    }

    public AbstractC18385i0() {
        super(ContinuationInterceptor.INSTANCE);
    }

    /* renamed from: v0 */
    public static /* synthetic */ AbstractC18385i0 m58951v0(AbstractC18385i0 abstractC18385i0, int i11, String str, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i12 & 2) != 0) {
            str = null;
        }
        return abstractC18385i0.mo58329t0(i11, str);
    }

    @Override // kotlin.coroutines.AbstractCoroutineContextElement, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return ContinuationInterceptor.DefaultImpls.get(this, key);
    }

    /* renamed from: i0 */
    public abstract void mo10332i0(CoroutineContext coroutineContext, Runnable runnable);

    @Override // kotlin.coroutines.ContinuationInterceptor
    public final Continuation interceptContinuation(Continuation continuation) {
        return new C18403h(this, continuation);
    }

    @Override // kotlin.coroutines.AbstractCoroutineContextElement, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return ContinuationInterceptor.DefaultImpls.minusKey(this, key);
    }

    /* renamed from: q0 */
    public void mo58952q0(CoroutineContext coroutineContext, Runnable runnable) {
        AbstractC18405i.m59030c(this, coroutineContext, runnable);
    }

    /* renamed from: r0 */
    public boolean mo10333r0(CoroutineContext coroutineContext) {
        return true;
    }

    @Override // kotlin.coroutines.ContinuationInterceptor
    public final void releaseInterceptedContinuation(Continuation continuation) {
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((C18403h) continuation).m59026u();
    }

    /* renamed from: s0 */
    public /* synthetic */ AbstractC18385i0 m58953s0(int i11) {
        return mo58329t0(i11, null);
    }

    /* renamed from: t0 */
    public AbstractC18385i0 mo58329t0(int i11, String str) {
        AbstractC18411l.m59054a(i11);
        return new C18409k(this, i11, str);
    }

    public String toString() {
        return AbstractC18456p0.m59194a(this) + '@' + AbstractC18456p0.m59195b(this);
    }
}
