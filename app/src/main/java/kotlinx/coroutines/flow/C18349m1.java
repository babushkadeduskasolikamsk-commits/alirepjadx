package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* renamed from: kotlinx.coroutines.flow.m1 */
/* loaded from: classes6.dex */
public final class C18349m1 implements InterfaceC18297e {

    /* renamed from: a */
    public final Throwable f53568a;

    public C18349m1(Throwable th2) {
        this.f53568a = th2;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18297e
    public Object emit(Object obj, Continuation continuation) throws Throwable {
        throw this.f53568a;
    }
}
