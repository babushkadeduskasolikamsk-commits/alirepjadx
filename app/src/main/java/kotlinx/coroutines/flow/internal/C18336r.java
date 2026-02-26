package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;

/* renamed from: kotlinx.coroutines.flow.internal.r */
/* loaded from: classes6.dex */
public final class C18336r implements Continuation, CoroutineStackFrame {

    /* renamed from: a */
    public final Continuation f53565a;

    /* renamed from: b */
    public final CoroutineContext f53566b;

    public C18336r(Continuation continuation, CoroutineContext coroutineContext) {
        this.f53565a = continuation;
        this.f53566b = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f53565a;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.f53566b;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        this.f53565a.resumeWith(obj);
    }
}
