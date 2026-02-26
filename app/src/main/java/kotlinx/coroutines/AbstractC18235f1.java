package kotlinx.coroutines;

import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.LongCompanionObject;
import kotlinx.coroutines.internal.AbstractC18411l;

/* renamed from: kotlinx.coroutines.f1 */
/* loaded from: classes3.dex */
public abstract class AbstractC18235f1 extends AbstractC18385i0 {

    /* renamed from: b */
    public long f53391b;

    /* renamed from: c */
    public boolean f53392c;

    /* renamed from: d */
    public ArrayDeque f53393d;

    /* renamed from: T0 */
    public static /* synthetic */ void m58617T0(AbstractC18235f1 abstractC18235f1, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        abstractC18235f1.m58622Q0(z11);
    }

    /* renamed from: x0 */
    public static /* synthetic */ void m58618x0(AbstractC18235f1 abstractC18235f1, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        abstractC18235f1.m58628w0(z11);
    }

    /* renamed from: D0 */
    public final long m58619D0(boolean z11) {
        return z11 ? 4294967296L : 1L;
    }

    /* renamed from: F0 */
    public final void m58620F0(AbstractC18515w0 abstractC18515w0) {
        ArrayDeque arrayDeque = this.f53393d;
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            this.f53393d = arrayDeque;
        }
        arrayDeque.addLast(abstractC18515w0);
    }

    /* renamed from: L0 */
    public long mo58621L0() {
        ArrayDeque arrayDeque = this.f53393d;
        if (arrayDeque == null || arrayDeque.isEmpty()) {
            return LongCompanionObject.MAX_VALUE;
        }
        return 0L;
    }

    /* renamed from: Q0 */
    public final void m58622Q0(boolean z11) {
        this.f53391b += m58619D0(z11);
        if (z11) {
            return;
        }
        this.f53392c = true;
    }

    /* renamed from: W0 */
    public final boolean m58623W0() {
        return this.f53391b >= m58619D0(true);
    }

    /* renamed from: Y0 */
    public final boolean m58624Y0() {
        ArrayDeque arrayDeque = this.f53393d;
        if (arrayDeque != null) {
            return arrayDeque.isEmpty();
        }
        return true;
    }

    /* renamed from: Z0 */
    public abstract long mo58625Z0();

    /* renamed from: f1 */
    public final boolean m58626f1() {
        AbstractC18515w0 abstractC18515w0;
        ArrayDeque arrayDeque = this.f53393d;
        if (arrayDeque == null || (abstractC18515w0 = (AbstractC18515w0) arrayDeque.removeFirstOrNull()) == null) {
            return false;
        }
        abstractC18515w0.run();
        return true;
    }

    /* renamed from: k1 */
    public boolean m58627k1() {
        return false;
    }

    public abstract void shutdown();

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: t0 */
    public final AbstractC18385i0 mo58329t0(int i11, String str) {
        AbstractC18411l.m59054a(i11);
        return AbstractC18411l.m59055b(this, str);
    }

    /* renamed from: w0 */
    public final void m58628w0(boolean z11) {
        long jM58619D0 = this.f53391b - m58619D0(z11);
        this.f53391b = jM58619D0;
        if (jM58619D0 <= 0 && this.f53392c) {
            shutdown();
        }
    }
}
