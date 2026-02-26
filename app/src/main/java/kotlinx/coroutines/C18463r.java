package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;

/* renamed from: kotlinx.coroutines.r */
/* loaded from: classes3.dex */
public final class C18463r extends C18192b0 {

    /* renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53681c = AtomicIntegerFieldUpdater.newUpdater(C18463r.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C18463r(Continuation continuation, Throwable th2, boolean z11) {
        if (th2 == null) {
            th2 = new CancellationException("Continuation " + continuation + " was cancelled normally");
        }
        super(th2, z11);
    }

    /* renamed from: e */
    public final boolean m59212e() {
        return f53681c.compareAndSet(this, 0, 1);
    }
}
