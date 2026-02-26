package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* renamed from: kotlinx.coroutines.t0 */
/* loaded from: classes3.dex */
public class C18503t0 extends AbstractC18186a implements InterfaceC18468s0 {
    public C18503t0(CoroutineContext coroutineContext, boolean z11) {
        super(coroutineContext, true, z11);
    }

    /* renamed from: e1 */
    public static /* synthetic */ Object m59386e1(C18503t0 c18503t0, Continuation continuation) throws Throwable {
        Object objM58238Q = c18503t0.m58238Q(continuation);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objM58238Q;
    }

    @Override // kotlinx.coroutines.InterfaceC18468s0
    /* renamed from: g */
    public Object mo59217g() {
        return m58264g0();
    }

    @Override // kotlinx.coroutines.InterfaceC18468s0
    /* renamed from: k */
    public Object mo59218k(Continuation continuation) {
        return m59386e1(this, continuation);
    }
}
