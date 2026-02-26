package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18377g0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC18219p;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;

/* loaded from: classes6.dex */
public abstract class ChannelFlowOperator extends ChannelFlow {

    /* renamed from: d */
    public final InterfaceC18294d f53527d;

    public ChannelFlowOperator(InterfaceC18294d interfaceC18294d, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        super(coroutineContext, i11, bufferOverflow);
        this.f53527d = interfaceC18294d;
    }

    /* renamed from: o */
    public static /* synthetic */ Object m58850o(ChannelFlowOperator channelFlowOperator, InterfaceC18297e interfaceC18297e, Continuation continuation) {
        if (channelFlowOperator.f53519b == -3) {
            CoroutineContext context = continuation.get$context();
            CoroutineContext coroutineContextM58913j = AbstractC18377g0.m58913j(context, channelFlowOperator.f53518a);
            if (Intrinsics.areEqual(coroutineContextM58913j, context)) {
                Object objMo58853r = channelFlowOperator.mo58853r(interfaceC18297e, continuation);
                return objMo58853r == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo58853r : Unit.INSTANCE;
            }
            ContinuationInterceptor.Companion companion = ContinuationInterceptor.INSTANCE;
            if (Intrinsics.areEqual(coroutineContextM58913j.get(companion), context.get(companion))) {
                Object objM58852q = channelFlowOperator.m58852q(interfaceC18297e, coroutineContextM58913j, continuation);
                return objM58852q == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58852q : Unit.INSTANCE;
            }
        }
        Object objMo7947a = super.mo7947a(interfaceC18297e, continuation);
        return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
    }

    /* renamed from: p */
    public static /* synthetic */ Object m58851p(ChannelFlowOperator channelFlowOperator, InterfaceC18219p interfaceC18219p, Continuation continuation) {
        Object objMo58853r = channelFlowOperator.mo58853r(new C18335q(interfaceC18219p), continuation);
        return objMo58853r == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo58853r : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, kotlinx.coroutines.flow.InterfaceC18294d
    /* renamed from: a */
    public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
        return m58850o(this, interfaceC18297e, continuation);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    /* renamed from: i */
    public Object mo58631i(InterfaceC18219p interfaceC18219p, Continuation continuation) {
        return m58851p(this, interfaceC18219p, continuation);
    }

    /* renamed from: q */
    public final Object m58852q(InterfaceC18297e interfaceC18297e, CoroutineContext coroutineContext, Continuation continuation) {
        return AbstractC18322d.m58871d(coroutineContext, AbstractC18322d.m58872e(interfaceC18297e, continuation.get$context()), null, new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), continuation, 4, null);
    }

    /* renamed from: r */
    public abstract Object mo58853r(InterfaceC18297e interfaceC18297e, Continuation continuation);

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public String toString() {
        return this.f53527d + " -> " + super.toString();
    }
}
