package ma0;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractC18445m1;
import kotlinx.coroutines.scheduling.CoroutineScheduler;

/* renamed from: ma0.e */
/* loaded from: classes3.dex */
public abstract class AbstractC19074e extends AbstractC18445m1 {

    /* renamed from: c */
    public final int f55541c;

    /* renamed from: d */
    public final int f55542d;

    /* renamed from: e */
    public final long f55543e;

    /* renamed from: f */
    public final String f55544f;

    /* renamed from: g */
    public CoroutineScheduler f55545g = m61157x0();

    public AbstractC19074e(int i11, int i12, long j11, String str) {
        this.f55541c = i11;
        this.f55542d = i12;
        this.f55543e = j11;
        this.f55544f = str;
    }

    /* renamed from: D0 */
    public final void m61156D0(Runnable runnable, boolean z11, boolean z12) {
        this.f55545g.m59238i(runnable, z11, z12);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: i0 */
    public void mo10332i0(CoroutineContext coroutineContext, Runnable runnable) {
        CoroutineScheduler.m59221j(this.f55545g, runnable, false, false, 6, null);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: q0 */
    public void mo58952q0(CoroutineContext coroutineContext, Runnable runnable) {
        CoroutineScheduler.m59221j(this.f55545g, runnable, false, true, 2, null);
    }

    @Override // kotlinx.coroutines.AbstractC18445m1
    /* renamed from: w0 */
    public Executor mo59138w0() {
        return this.f55545g;
    }

    /* renamed from: x0 */
    public final CoroutineScheduler m61157x0() {
        return new CoroutineScheduler(this.f55541c, this.f55542d, this.f55543e, this.f55544f);
    }
}
