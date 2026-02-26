package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import la0.AbstractC18904a;

/* renamed from: kotlinx.coroutines.b2 */
/* loaded from: classes6.dex */
public final class C18194b2 extends C18442l2 {

    /* renamed from: d */
    public final Continuation f53313d;

    public C18194b2(CoroutineContext coroutineContext, Function2 function2) {
        super(coroutineContext, false);
        this.f53313d = IntrinsicsKt.createCoroutineUnintercepted(function2, this, this);
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: K0 */
    public void mo58230K0() throws Throwable {
        AbstractC18904a.m60770b(this.f53313d, this);
    }
}
