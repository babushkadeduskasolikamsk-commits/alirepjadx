package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.internal.AbstractC18405i;
import kotlinx.coroutines.internal.C18429y;

/* renamed from: kotlinx.coroutines.v0 */
/* loaded from: classes3.dex */
public final class C18511v0 extends C18429y {

    /* renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53780e = AtomicIntegerFieldUpdater.newUpdater(C18511v0.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public C18511v0(CoroutineContext coroutineContext, Continuation continuation) {
        super(coroutineContext, continuation);
    }

    @Override // kotlinx.coroutines.internal.C18429y, kotlinx.coroutines.JobSupport
    /* renamed from: P */
    public void mo58236P(Object obj) {
        mo58312a1(obj);
    }

    @Override // kotlinx.coroutines.internal.C18429y, kotlinx.coroutines.AbstractC18186a
    /* renamed from: a1 */
    public void mo58312a1(Object obj) {
        if (m59394h1()) {
            return;
        }
        AbstractC18405i.m59029b(IntrinsicsKt.intercepted(this.f53651d), AbstractC18197c0.m58325a(obj, this.f53651d));
    }

    /* renamed from: f1 */
    public final Object m59393f1() {
        if (m59395i1()) {
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        Object objM59446h = AbstractC18528z1.m59446h(m58276o0());
        if (objM59446h instanceof C18192b0) {
            throw ((C18192b0) objM59446h).f53312a;
        }
        return objM59446h;
    }

    /* renamed from: h1 */
    public final boolean m59394h1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f53780e;
        do {
            int i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f53780e.compareAndSet(this, 0, 2));
        return true;
    }

    /* renamed from: i1 */
    public final boolean m59395i1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f53780e;
        do {
            int i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f53780e.compareAndSet(this, 0, 1));
        return true;
    }
}
