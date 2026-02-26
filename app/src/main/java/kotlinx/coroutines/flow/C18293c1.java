package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.internal.AbstractC18321c;

/* renamed from: kotlinx.coroutines.flow.c1 */
/* loaded from: classes3.dex */
public final class C18293c1 extends AbstractC18321c {

    /* renamed from: a */
    public long f53506a = -1;

    /* renamed from: b */
    public Continuation f53507b;

    @Override // kotlinx.coroutines.flow.internal.AbstractC18321c
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo58771a(SharedFlowImpl sharedFlowImpl) {
        if (this.f53506a >= 0) {
            return false;
        }
        this.f53506a = sharedFlowImpl.m58743Y();
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC18321c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Continuation[] mo58772b(SharedFlowImpl sharedFlowImpl) {
        long j11 = this.f53506a;
        this.f53506a = -1L;
        this.f53507b = null;
        return sharedFlowImpl.m58742X(j11);
    }
}
