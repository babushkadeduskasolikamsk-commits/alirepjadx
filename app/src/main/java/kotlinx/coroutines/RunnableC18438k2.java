package kotlinx.coroutines;

import kotlin.Unit;

/* renamed from: kotlinx.coroutines.k2 */
/* loaded from: classes6.dex */
public final class RunnableC18438k2 implements Runnable {

    /* renamed from: a */
    public final AbstractC18385i0 f53660a;

    /* renamed from: b */
    public final InterfaceC18443m f53661b;

    public RunnableC18438k2(AbstractC18385i0 abstractC18385i0, InterfaceC18443m interfaceC18443m) {
        this.f53660a = abstractC18385i0;
        this.f53661b = interfaceC18443m;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f53661b.mo59135x(this.f53660a, Unit.INSTANCE);
    }
}
