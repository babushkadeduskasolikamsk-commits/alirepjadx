package kotlinx.coroutines;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.AbstractC18408j0;
import kotlinx.coroutines.internal.C18429y;

/* renamed from: kotlinx.coroutines.y2 */
/* loaded from: classes3.dex */
public final class C18525y2 extends C18429y {

    /* renamed from: e */
    public final ThreadLocal f53792e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public C18525y2(CoroutineContext coroutineContext, Continuation continuation) {
        C18529z2 c18529z2 = C18529z2.f53803a;
        super(coroutineContext.get(c18529z2) == null ? coroutineContext.plus(c18529z2) : coroutineContext, continuation);
        this.f53792e = new ThreadLocal();
        if (continuation.get$context().get(ContinuationInterceptor.INSTANCE) instanceof AbstractC18385i0) {
            return;
        }
        Object objM59044i = AbstractC18408j0.m59044i(coroutineContext, null);
        AbstractC18408j0.m59041f(coroutineContext, objM59044i);
        m59435h1(coroutineContext, objM59044i);
    }

    @Override // kotlinx.coroutines.internal.C18429y, kotlinx.coroutines.AbstractC18186a
    /* renamed from: a1 */
    public void mo58312a1(Object obj) {
        m59434g1();
        Object objM58325a = AbstractC18197c0.m58325a(obj, this.f53651d);
        Continuation continuation = this.f53651d;
        CoroutineContext context = continuation.get$context();
        Object objM59044i = AbstractC18408j0.m59044i(context, null);
        C18525y2 c18525y2M58916m = objM59044i != AbstractC18408j0.f53611a ? AbstractC18377g0.m58916m(continuation, context, objM59044i) : null;
        try {
            this.f53651d.resumeWith(objM58325a);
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

    @Override // kotlinx.coroutines.internal.C18429y
    /* renamed from: e1 */
    public void mo59108e1() {
        m59434g1();
    }

    /* renamed from: f1 */
    public final boolean m59433f1() {
        boolean z11 = this.threadLocalIsSet && this.f53792e.get() == null;
        this.f53792e.remove();
        return !z11;
    }

    /* renamed from: g1 */
    public final void m59434g1() {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.f53792e.get();
            if (pair != null) {
                AbstractC18408j0.m59041f((CoroutineContext) pair.component1(), pair.component2());
            }
            this.f53792e.remove();
        }
    }

    /* renamed from: h1 */
    public final void m59435h1(CoroutineContext coroutineContext, Object obj) {
        this.threadLocalIsSet = true;
        this.f53792e.set(TuplesKt.m57998to(coroutineContext, obj));
    }
}
