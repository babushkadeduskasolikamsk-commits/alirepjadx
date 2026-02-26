package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.InterfaceC18379g2;

/* renamed from: kotlinx.coroutines.internal.z */
/* loaded from: classes3.dex */
public abstract class AbstractC18430z extends AbstractC18393c implements InterfaceC18379g2 {

    /* renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53652d = AtomicIntegerFieldUpdater.newUpdater(AbstractC18430z.class, "cleanedAndPointers$volatile");

    /* renamed from: c */
    public final long f53653c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public AbstractC18430z(long j11, AbstractC18430z abstractC18430z, int i11) {
        super(abstractC18430z);
        this.f53653c = j11;
        this.cleanedAndPointers$volatile = i11 << 16;
    }

    @Override // kotlinx.coroutines.internal.AbstractC18393c
    /* renamed from: k */
    public boolean mo58991k() {
        return f53652d.get(this) == mo58567r() && !m58992l();
    }

    /* renamed from: p */
    public final boolean m59110p() {
        return f53652d.addAndGet(this, -65536) == mo58567r() && !m58992l();
    }

    /* renamed from: r */
    public abstract int mo58567r();

    /* renamed from: s */
    public abstract void mo58568s(int i11, Throwable th2, CoroutineContext coroutineContext);

    /* renamed from: t */
    public final void m59111t() {
        if (f53652d.incrementAndGet(this) == mo58567r()) {
            m58994n();
        }
    }

    /* renamed from: u */
    public final boolean m59112u() {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f53652d;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 == mo58567r() && !m58992l()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, 65536 + i11));
        return true;
    }
}
