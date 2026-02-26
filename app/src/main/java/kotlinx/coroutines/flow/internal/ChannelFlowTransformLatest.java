package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;

/* loaded from: classes6.dex */
public final class ChannelFlowTransformLatest extends ChannelFlowOperator {

    /* renamed from: e */
    public final Function3 f53528e;

    public /* synthetic */ ChannelFlowTransformLatest(Function3 function3, InterfaceC18294d interfaceC18294d, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(function3, interfaceC18294d, (i12 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i12 & 8) != 0 ? -2 : i11, (i12 & 16) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: j */
    public ChannelFlow mo58632j(CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        return new ChannelFlowTransformLatest(this.f53528e, this.f53527d, coroutineContext, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlowOperator
    /* renamed from: r */
    public Object mo58853r(InterfaceC18297e interfaceC18297e, Continuation continuation) {
        Object objM59185f = AbstractC18452o0.m59185f(new ChannelFlowTransformLatest$flowCollect$3(this, interfaceC18297e, null), continuation);
        return objM59185f == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59185f : Unit.INSTANCE;
    }

    public ChannelFlowTransformLatest(Function3 function3, InterfaceC18294d interfaceC18294d, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        super(interfaceC18294d, coroutineContext, i11, bufferOverflow);
        this.f53528e = function3;
    }
}
