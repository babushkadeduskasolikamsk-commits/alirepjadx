package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* renamed from: kotlinx.coroutines.flow.z0 */
/* loaded from: classes3.dex */
public final class C18375z0 extends AbstractFlow {

    /* renamed from: a */
    public final Function2 f53577a;

    public C18375z0(Function2 function2) {
        this.f53577a = function2;
    }

    @Override // kotlinx.coroutines.flow.AbstractFlow
    /* renamed from: g */
    public Object mo58630g(InterfaceC18297e interfaceC18297e, Continuation continuation) {
        Object objInvoke = this.f53577a.invoke(interfaceC18297e, continuation);
        return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }
}
