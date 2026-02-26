package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18464r0;
import kotlinx.coroutines.InterfaceC18193b1;
import kotlinx.coroutines.InterfaceC18443m;
import kotlinx.coroutines.InterfaceC18507u0;

/* renamed from: kotlinx.coroutines.internal.u */
/* loaded from: classes6.dex */
public final class C18425u extends AbstractC18385i0 implements InterfaceC18507u0 {

    /* renamed from: b */
    public final /* synthetic */ InterfaceC18507u0 f53647b;

    /* renamed from: c */
    public final AbstractC18385i0 f53648c;

    /* renamed from: d */
    public final String f53649d;

    /* JADX WARN: Multi-variable type inference failed */
    public C18425u(AbstractC18385i0 abstractC18385i0, String str) {
        InterfaceC18507u0 interfaceC18507u0 = abstractC18385i0 instanceof InterfaceC18507u0 ? (InterfaceC18507u0) abstractC18385i0 : null;
        this.f53647b = interfaceC18507u0 == null ? AbstractC18464r0.m59213a() : interfaceC18507u0;
        this.f53648c = abstractC18385i0;
        this.f53649d = str;
    }

    @Override // kotlinx.coroutines.InterfaceC18507u0
    /* renamed from: e */
    public void mo57681e(long j11, InterfaceC18443m interfaceC18443m) {
        this.f53647b.mo57681e(j11, interfaceC18443m);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: i0 */
    public void mo10332i0(CoroutineContext coroutineContext, Runnable runnable) {
        this.f53648c.mo10332i0(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.InterfaceC18507u0
    /* renamed from: n */
    public InterfaceC18193b1 mo57682n(long j11, Runnable runnable, CoroutineContext coroutineContext) {
        return this.f53647b.mo57682n(j11, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: q0 */
    public void mo58952q0(CoroutineContext coroutineContext, Runnable runnable) {
        this.f53648c.mo58952q0(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: r0 */
    public boolean mo10333r0(CoroutineContext coroutineContext) {
        return this.f53648c.mo10333r0(coroutineContext);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    public String toString() {
        return this.f53649d;
    }
}
