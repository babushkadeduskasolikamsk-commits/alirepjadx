package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function1;

/* renamed from: kotlinx.coroutines.t1 */
/* loaded from: classes6.dex */
public final class C18504t1 extends AbstractC18524y1 {

    /* renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53773f = AtomicIntegerFieldUpdater.newUpdater(C18504t1.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* renamed from: e */
    public final Function1 f53774e;

    public C18504t1(Function1 function1) {
        this.f53774e = function1;
    }

    @Override // kotlinx.coroutines.AbstractC18524y1
    /* renamed from: v */
    public boolean mo58289v() {
        return true;
    }

    @Override // kotlinx.coroutines.AbstractC18524y1
    /* renamed from: w */
    public void mo58290w(Throwable th2) {
        if (f53773f.compareAndSet(this, 0, 1)) {
            this.f53774e.invoke(th2);
        }
    }
}
