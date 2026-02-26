package kotlinx.coroutines.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlinx.coroutines.AbstractC18186a;
import kotlinx.coroutines.AbstractC18197c0;

/* renamed from: kotlinx.coroutines.internal.y */
/* loaded from: classes3.dex */
public class C18429y extends AbstractC18186a implements CoroutineStackFrame {

    /* renamed from: d */
    public final Continuation f53651d;

    public C18429y(CoroutineContext coroutineContext, Continuation continuation) {
        super(coroutineContext, true, true);
        this.f53651d = continuation;
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: P */
    public void mo58236P(Object obj) {
        AbstractC18405i.m59029b(IntrinsicsKt.intercepted(this.f53651d), AbstractC18197c0.m58325a(obj, this.f53651d));
    }

    @Override // kotlinx.coroutines.AbstractC18186a
    /* renamed from: a1 */
    public void mo58312a1(Object obj) {
        Continuation continuation = this.f53651d;
        continuation.resumeWith(AbstractC18197c0.m58325a(obj, continuation));
    }

    /* renamed from: e1 */
    public void mo59108e1() {
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f53651d;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: v0 */
    public final boolean mo58282v0() {
        return true;
    }
}
