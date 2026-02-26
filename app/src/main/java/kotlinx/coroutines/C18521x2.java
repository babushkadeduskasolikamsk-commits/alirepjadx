package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* renamed from: kotlinx.coroutines.x2 */
/* loaded from: classes3.dex */
public final class C18521x2 extends AbstractC18385i0 {

    /* renamed from: b */
    public static final C18521x2 f53789b = new C18521x2();

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: i0 */
    public void mo10332i0(CoroutineContext coroutineContext, Runnable runnable) {
        C18195b3 c18195b3 = (C18195b3) coroutineContext.get(C18195b3.f53314b);
        if (c18195b3 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        c18195b3.f53315a = true;
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: r0 */
    public boolean mo10333r0(CoroutineContext coroutineContext) {
        return false;
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: t0 */
    public AbstractC18385i0 mo58329t0(int i11, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
