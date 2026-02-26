package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractC18436k0;
import kotlinx.coroutines.channels.InterfaceC18221r;

/* renamed from: kotlinx.coroutines.channels.o */
/* loaded from: classes6.dex */
public final class C18218o extends AbstractC18211h implements InterfaceC18219p {
    public C18218o(CoroutineContext coroutineContext, InterfaceC18210g interfaceC18210g) {
        super(coroutineContext, interfaceC18210g, true, true);
    }

    @Override // kotlinx.coroutines.AbstractC18186a
    /* renamed from: b1 */
    public void mo58313b1(Throwable th2, boolean z11) {
        if (m58543f1().mo11154z(th2) || z11) {
            return;
        }
        AbstractC18436k0.m59122a(get$context(), th2);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC18219p
    /* renamed from: e */
    public /* bridge */ /* synthetic */ InterfaceC18221r mo58601e() {
        return m58542e1();
    }

    @Override // kotlinx.coroutines.AbstractC18186a
    /* renamed from: g1, reason: merged with bridge method [inline-methods] */
    public void mo58314c1(Unit unit) {
        InterfaceC18221r.a.m58603a(m58543f1(), null, 1, null);
    }

    @Override // kotlinx.coroutines.AbstractC18186a, kotlinx.coroutines.JobSupport, kotlinx.coroutines.InterfaceC18512v1
    public boolean isActive() {
        return super.isActive();
    }
}
