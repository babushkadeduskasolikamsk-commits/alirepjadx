package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC18219p;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.sync.SemaphoreKt;

/* loaded from: classes6.dex */
public final class ChannelFlowMerge extends ChannelFlow {

    /* renamed from: d */
    public final InterfaceC18294d f53521d;

    /* renamed from: e */
    public final int f53522e;

    public /* synthetic */ ChannelFlowMerge(InterfaceC18294d interfaceC18294d, int i11, CoroutineContext coroutineContext, int i12, BufferOverflow bufferOverflow, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC18294d, i11, (i13 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i13 & 8) != 0 ? -2 : i12, (i13 & 16) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: g */
    public String mo58759g() {
        return "concurrency=" + this.f53522e;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: i */
    public Object mo58631i(InterfaceC18219p interfaceC18219p, Continuation continuation) {
        Object objMo7947a = this.f53521d.mo7947a(new ChannelFlowMerge$collectTo$2((InterfaceC18512v1) continuation.get$context().get(InterfaceC18512v1.f53781m0), SemaphoreKt.m59348b(this.f53522e, 0, 2, null), interfaceC18219p, new C18335q(interfaceC18219p)), continuation);
        return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: j */
    public ChannelFlow mo58632j(CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        return new ChannelFlowMerge(this.f53521d, this.f53522e, coroutineContext, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: n */
    public ReceiveChannel mo58761n(InterfaceC18448n0 interfaceC18448n0) {
        return ProduceKt.m58526b(interfaceC18448n0, this.f53518a, this.f53519b, m58847l());
    }

    public ChannelFlowMerge(InterfaceC18294d interfaceC18294d, int i11, CoroutineContext coroutineContext, int i12, BufferOverflow bufferOverflow) {
        super(coroutineContext, i12, bufferOverflow);
        this.f53521d = interfaceC18294d;
        this.f53522e = i11;
    }
}
