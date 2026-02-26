package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.KotlinNothingValueException;

/* renamed from: kotlinx.coroutines.v2 */
/* loaded from: classes6.dex */
public final class C18513v2 extends AbstractC18524y1 {

    /* renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53783g = AtomicIntegerFieldUpdater.newUpdater(C18513v2.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* renamed from: e */
    public final Thread f53784e = Thread.currentThread();

    /* renamed from: f */
    public InterfaceC18193b1 f53785f;

    /* renamed from: A */
    public final Void m59402A(int i11) {
        throw new IllegalStateException(("Illegal state " + i11).toString());
    }

    /* renamed from: B */
    public final void m59403B(InterfaceC18512v1 interfaceC18512v1) {
        int i11;
        this.f53785f = JobKt__JobKt.m58210m(interfaceC18512v1, false, this, 1, null);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f53783g;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 != 0) {
                if (i11 == 2 || i11 == 3) {
                    return;
                }
                m59402A(i11);
                throw new KotlinNothingValueException();
            }
        } while (!f53783g.compareAndSet(this, i11, 0));
    }

    @Override // kotlinx.coroutines.AbstractC18524y1
    /* renamed from: v */
    public boolean mo58289v() {
        return true;
    }

    @Override // kotlinx.coroutines.AbstractC18524y1
    /* renamed from: w */
    public void mo58290w(Throwable th2) {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f53783g;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 != 0) {
                if (i11 == 1 || i11 == 2 || i11 == 3) {
                    return;
                }
                m59402A(i11);
                throw new KotlinNothingValueException();
            }
        } while (!f53783g.compareAndSet(this, i11, 2));
        this.f53784e.interrupt();
        f53783g.set(this, 3);
    }

    /* renamed from: y */
    public final void m59404y() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f53783g;
        while (true) {
            int i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 != 0) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m59402A(i11);
                        throw new KotlinNothingValueException();
                    }
                }
            } else if (f53783g.compareAndSet(this, i11, 1)) {
                InterfaceC18193b1 interfaceC18193b1 = this.f53785f;
                if (interfaceC18193b1 != null) {
                    interfaceC18193b1.mo8036a();
                    return;
                }
                return;
            }
        }
    }
}
