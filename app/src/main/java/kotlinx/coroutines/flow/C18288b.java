package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC18219p;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.C18335q;
import kotlinx.coroutines.flow.internal.ChannelFlow;

/* renamed from: kotlinx.coroutines.flow.b */
/* loaded from: classes6.dex */
public final class C18288b extends ChannelFlow {

    /* renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53501f = AtomicIntegerFieldUpdater.newUpdater(C18288b.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* renamed from: d */
    public final ReceiveChannel f53502d;

    /* renamed from: e */
    public final boolean f53503e;

    public /* synthetic */ C18288b(ReceiveChannel receiveChannel, boolean z11, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(receiveChannel, z11, (i12 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i12 & 8) != 0 ? -3 : i11, (i12 & 16) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, kotlinx.coroutines.flow.InterfaceC18294d
    /* renamed from: a */
    public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
        if (this.f53519b != -3) {
            Object objMo7947a = super.mo7947a(interfaceC18297e, continuation);
            return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
        }
        m58762p();
        Object objM58642d = FlowKt__ChannelsKt.m58642d(interfaceC18297e, this.f53502d, this.f53503e, continuation);
        return objM58642d == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58642d : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: g */
    public String mo58759g() {
        return "channel=" + this.f53502d;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: i */
    public Object mo58631i(InterfaceC18219p interfaceC18219p, Continuation continuation) {
        Object objM58642d = FlowKt__ChannelsKt.m58642d(new C18335q(interfaceC18219p), this.f53502d, this.f53503e, continuation);
        return objM58642d == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58642d : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: j */
    public ChannelFlow mo58632j(CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        return new C18288b(this.f53502d, this.f53503e, coroutineContext, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: k */
    public InterfaceC18294d mo58760k() {
        return new C18288b(this.f53502d, this.f53503e, null, 0, null, 28, null);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: n */
    public ReceiveChannel mo58761n(InterfaceC18448n0 interfaceC18448n0) {
        m58762p();
        return this.f53519b == -3 ? this.f53502d : super.mo58761n(interfaceC18448n0);
    }

    /* renamed from: p */
    public final void m58762p() {
        if (this.f53503e && f53501f.getAndSet(this, 1) == 1) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
    }

    public C18288b(ReceiveChannel receiveChannel, boolean z11, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        super(coroutineContext, i11, bufferOverflow);
        this.f53502d = receiveChannel;
        this.f53503e = z11;
    }
}
