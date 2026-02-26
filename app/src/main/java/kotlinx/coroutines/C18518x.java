package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* renamed from: kotlinx.coroutines.x */
/* loaded from: classes3.dex */
public final class C18518x extends JobSupport implements InterfaceC18514w {
    public C18518x(InterfaceC18512v1 interfaceC18512v1) {
        super(true);
        m58280t0(interfaceC18512v1);
    }

    @Override // kotlinx.coroutines.InterfaceC18514w
    /* renamed from: G */
    public boolean mo59405G(Throwable th2) {
        return m58286z0(new C18192b0(th2, false, 2, null));
    }

    @Override // kotlinx.coroutines.InterfaceC18514w
    /* renamed from: I */
    public boolean mo59406I(Object obj) {
        return m58286z0(obj);
    }

    @Override // kotlinx.coroutines.InterfaceC18468s0
    /* renamed from: g */
    public Object mo59217g() {
        return m58264g0();
    }

    @Override // kotlinx.coroutines.InterfaceC18468s0
    /* renamed from: k */
    public Object mo59218k(Continuation continuation) throws Throwable {
        Object objM58238Q = m58238Q(continuation);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objM58238Q;
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: k0 */
    public boolean mo58271k0() {
        return true;
    }
}
