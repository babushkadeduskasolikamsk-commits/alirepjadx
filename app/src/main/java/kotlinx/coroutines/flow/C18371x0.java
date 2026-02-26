package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.InterfaceC18327i;

/* renamed from: kotlinx.coroutines.flow.x0 */
/* loaded from: classes3.dex */
public final class C18371x0 implements InterfaceC18287a1, InterfaceC18285a, InterfaceC18327i {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC18287a1 f53573a;

    /* renamed from: b */
    public final InterfaceC18512v1 f53574b;

    public C18371x0(InterfaceC18287a1 interfaceC18287a1, InterfaceC18512v1 interfaceC18512v1) {
        this.f53573a = interfaceC18287a1;
        this.f53574b = interfaceC18512v1;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18287a1, kotlinx.coroutines.flow.InterfaceC18294d
    /* renamed from: a */
    public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
        return this.f53573a.mo7947a(interfaceC18297e, continuation);
    }

    @Override // kotlinx.coroutines.flow.internal.InterfaceC18327i
    /* renamed from: d */
    public InterfaceC18294d mo58745d(CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        return AbstractC18290b1.m58767e(this, coroutineContext, i11, bufferOverflow);
    }
}
