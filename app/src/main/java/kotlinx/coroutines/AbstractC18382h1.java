package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.AbstractC18378g1;

/* renamed from: kotlinx.coroutines.h1 */
/* loaded from: classes3.dex */
public abstract class AbstractC18382h1 extends AbstractC18235f1 {
    /* renamed from: n1 */
    public abstract Thread mo58903n1();

    /* renamed from: r1 */
    public void mo58947r1(long j11, AbstractC18378g1.c cVar) {
        RunnableC18460q0.f53676h.m58930e2(j11, cVar);
    }

    /* renamed from: u1 */
    public final void m58948u1() {
        Thread threadMo58903n1 = mo58903n1();
        if (Thread.currentThread() != threadMo58903n1) {
            AbstractC18196c.m58324a();
            LockSupport.unpark(threadMo58903n1);
        }
    }
}
