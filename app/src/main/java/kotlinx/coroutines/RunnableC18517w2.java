package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.C18429y;

/* renamed from: kotlinx.coroutines.w2 */
/* loaded from: classes3.dex */
public final class RunnableC18517w2 extends C18429y implements Runnable {

    /* renamed from: e */
    public final long f53788e;

    public RunnableC18517w2(long j11, Continuation continuation) {
        super(continuation.get$context(), continuation);
        this.f53788e = j11;
    }

    @Override // kotlinx.coroutines.AbstractC18186a, kotlinx.coroutines.JobSupport
    /* renamed from: B0 */
    public String mo58221B0() {
        return super.mo58221B0() + "(timeMillis=" + this.f53788e + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        m58244T(TimeoutKt.m58306a(this.f53788e, DelayKt.m58192d(get$context()), this));
    }
}
