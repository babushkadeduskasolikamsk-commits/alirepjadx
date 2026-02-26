package ma0;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18445m1;
import kotlinx.coroutines.internal.AbstractC18396d0;
import kotlinx.coroutines.internal.AbstractC18400f0;

/* renamed from: ma0.a */
/* loaded from: classes3.dex */
public final class ExecutorC19070a extends AbstractC18445m1 implements Executor {

    /* renamed from: c */
    public static final ExecutorC19070a f55537c = new ExecutorC19070a();

    /* renamed from: d */
    public static final AbstractC18385i0 f55538d = AbstractC18385i0.m58951v0(C19079j.f55555b, AbstractC18400f0.m59014e("kotlinx.coroutines.io.parallelism", RangesKt.coerceAtLeast(64, AbstractC18396d0.m58998a()), 0, 0, 12, null), null, 2, null);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        mo10332i0(EmptyCoroutineContext.INSTANCE, runnable);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: i0 */
    public void mo10332i0(CoroutineContext coroutineContext, Runnable runnable) {
        f55538d.mo10332i0(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: q0 */
    public void mo58952q0(CoroutineContext coroutineContext, Runnable runnable) {
        f55538d.mo58952q0(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: t0 */
    public AbstractC18385i0 mo58329t0(int i11, String str) {
        return C19079j.f55555b.mo58329t0(i11, str);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // kotlinx.coroutines.AbstractC18445m1
    /* renamed from: w0 */
    public Executor mo59138w0() {
        return this;
    }
}
