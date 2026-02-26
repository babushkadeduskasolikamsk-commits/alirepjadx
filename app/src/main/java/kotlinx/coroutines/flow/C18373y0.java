package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.InterfaceC18327i;

/* renamed from: kotlinx.coroutines.flow.y0 */
/* loaded from: classes3.dex */
public final class C18373y0 implements InterfaceC18308h1, InterfaceC18285a, InterfaceC18327i {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC18308h1 f53575a;

    /* renamed from: b */
    public final InterfaceC18512v1 f53576b;

    public C18373y0(InterfaceC18308h1 interfaceC18308h1, InterfaceC18512v1 interfaceC18512v1) {
        this.f53575a = interfaceC18308h1;
        this.f53576b = interfaceC18512v1;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18287a1, kotlinx.coroutines.flow.InterfaceC18294d
    /* renamed from: a */
    public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
        return this.f53575a.mo7947a(interfaceC18297e, continuation);
    }

    @Override // kotlinx.coroutines.flow.internal.InterfaceC18327i
    /* renamed from: d */
    public InterfaceC18294d mo58745d(CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        return AbstractC18311i1.m58845d(this, coroutineContext, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18308h1
    public Object getValue() {
        return this.f53575a.getValue();
    }
}
