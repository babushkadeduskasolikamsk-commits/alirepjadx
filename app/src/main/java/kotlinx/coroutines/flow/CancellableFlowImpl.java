package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* loaded from: classes6.dex */
public final class CancellableFlowImpl implements InterfaceC18285a {

    /* renamed from: a */
    public final InterfaceC18294d f53396a;

    public CancellableFlowImpl(InterfaceC18294d interfaceC18294d) {
        this.f53396a = interfaceC18294d;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18294d
    /* renamed from: a */
    public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
        Object objMo7947a = this.f53396a.mo7947a(new CancellableFlowImpl$collect$2(interfaceC18297e), continuation);
        return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
    }
}
