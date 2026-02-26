package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* renamed from: kotlinx.coroutines.l2 */
/* loaded from: classes3.dex */
public class C18442l2 extends AbstractC18186a {
    public C18442l2(CoroutineContext coroutineContext, boolean z11) {
        super(coroutineContext, true, z11);
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: r0 */
    public boolean mo58277r0(Throwable th2) {
        AbstractC18436k0.m59122a(getContext(), th2);
        return true;
    }
}
