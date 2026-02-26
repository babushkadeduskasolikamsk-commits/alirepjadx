package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.text.Typography;

/* renamed from: kotlinx.coroutines.a */
/* loaded from: classes3.dex */
public abstract class AbstractC18186a extends JobSupport implements InterfaceC18512v1, Continuation, InterfaceC18448n0 {

    /* renamed from: c */
    public final CoroutineContext f53303c;

    public AbstractC18186a(CoroutineContext coroutineContext, boolean z11, boolean z12) {
        super(z12);
        if (z11) {
            m58280t0((InterfaceC18512v1) coroutineContext.get(InterfaceC18512v1.f53781m0));
        }
        this.f53303c = coroutineContext.plus(this);
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: B0 */
    public String mo58221B0() {
        String strM58910g = AbstractC18377g0.m58910g(this.f53303c);
        if (strM58910g == null) {
            return super.mo58221B0();
        }
        return Typography.quote + strM58910g + "\":" + super.mo58221B0();
    }

    @Override // kotlinx.coroutines.InterfaceC18448n0
    /* renamed from: D0 */
    public CoroutineContext mo10269D0() {
        return this.f53303c;
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: J0 */
    public final void mo58228J0(Object obj) {
        if (!(obj instanceof C18192b0)) {
            mo58314c1(obj);
        } else {
            C18192b0 c18192b0 = (C18192b0) obj;
            mo58313b1(c18192b0.f53312a, c18192b0.m58322a());
        }
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: Y */
    public String mo58253Y() {
        return AbstractC18456p0.m59194a(this) + " was cancelled";
    }

    /* renamed from: a1 */
    public void mo58312a1(Object obj) {
        mo58236P(obj);
    }

    /* renamed from: b1 */
    public void mo58313b1(Throwable th2, boolean z11) {
    }

    /* renamed from: c1 */
    public void mo58314c1(Object obj) {
    }

    /* renamed from: d1 */
    public final void m58315d1(CoroutineStart coroutineStart, Object obj, Function2 function2) {
        coroutineStart.invoke(function2, obj, this);
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.f53303c;
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.InterfaceC18512v1
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Object objM58220A0 = m58220A0(AbstractC18197c0.m58326b(obj));
        if (objM58220A0 == AbstractC18528z1.f53797b) {
            return;
        }
        mo58312a1(objM58220A0);
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: s0 */
    public final void mo58279s0(Throwable th2) {
        AbstractC18436k0.m59122a(this.f53303c, th2);
    }
}
