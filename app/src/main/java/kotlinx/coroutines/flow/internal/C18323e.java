package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;

/* renamed from: kotlinx.coroutines.flow.internal.e */
/* loaded from: classes6.dex */
public final class C18323e extends ChannelFlowOperator {
    public /* synthetic */ C18323e(InterfaceC18294d interfaceC18294d, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC18294d, (i12 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i12 & 4) != 0 ? -3 : i11, (i12 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: j */
    public ChannelFlow mo58632j(CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        return new C18323e(this.f53527d, coroutineContext, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: k */
    public InterfaceC18294d mo58760k() {
        return this.f53527d;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlowOperator
    /* renamed from: r */
    public Object mo58853r(InterfaceC18297e interfaceC18297e, Continuation continuation) {
        Object objMo7947a = this.f53527d.mo7947a(interfaceC18297e, continuation);
        return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
    }

    public C18323e(InterfaceC18294d interfaceC18294d, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        super(interfaceC18294d, coroutineContext, i11, bufferOverflow);
    }
}
