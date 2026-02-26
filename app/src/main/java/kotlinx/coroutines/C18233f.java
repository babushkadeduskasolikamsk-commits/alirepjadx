package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* renamed from: kotlinx.coroutines.f */
/* loaded from: classes3.dex */
public final class C18233f extends AbstractC18186a {

    /* renamed from: d */
    public final Thread f53389d;

    /* renamed from: e */
    public final AbstractC18235f1 f53390e;

    public C18233f(CoroutineContext coroutineContext, Thread thread, AbstractC18235f1 abstractC18235f1) {
        super(coroutineContext, true, true);
        this.f53389d = thread;
        this.f53390e = abstractC18235f1;
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: P */
    public void mo58236P(Object obj) {
        if (Intrinsics.areEqual(Thread.currentThread(), this.f53389d)) {
            return;
        }
        Thread thread = this.f53389d;
        AbstractC18196c.m58324a();
        LockSupport.unpark(thread);
    }

    /* renamed from: e1 */
    public final Object m58616e1() throws Throwable {
        AbstractC18196c.m58324a();
        try {
            AbstractC18235f1 abstractC18235f1 = this.f53390e;
            if (abstractC18235f1 != null) {
                AbstractC18235f1.m58617T0(abstractC18235f1, false, 1, null);
            }
            while (true) {
                try {
                    AbstractC18235f1 abstractC18235f12 = this.f53390e;
                    long jMo58625Z0 = abstractC18235f12 != null ? abstractC18235f12.mo58625Z0() : LongCompanionObject.MAX_VALUE;
                    if (mo58265h()) {
                        break;
                    }
                    AbstractC18196c.m58324a();
                    LockSupport.parkNanos(this, jMo58625Z0);
                    if (Thread.interrupted()) {
                        m58244T(new InterruptedException());
                    }
                } catch (Throwable th2) {
                    AbstractC18235f1 abstractC18235f13 = this.f53390e;
                    if (abstractC18235f13 != null) {
                        AbstractC18235f1.m58618x0(abstractC18235f13, false, 1, null);
                    }
                    throw th2;
                }
            }
            AbstractC18235f1 abstractC18235f14 = this.f53390e;
            if (abstractC18235f14 != null) {
                AbstractC18235f1.m58618x0(abstractC18235f14, false, 1, null);
            }
            AbstractC18196c.m58324a();
            Object objM59446h = AbstractC18528z1.m59446h(m58276o0());
            C18192b0 c18192b0 = objM59446h instanceof C18192b0 ? (C18192b0) objM59446h : null;
            if (c18192b0 == null) {
                return objM59446h;
            }
            throw c18192b0.f53312a;
        } catch (Throwable th3) {
            AbstractC18196c.m58324a();
            throw th3;
        }
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: v0 */
    public boolean mo58282v0() {
        return true;
    }
}
