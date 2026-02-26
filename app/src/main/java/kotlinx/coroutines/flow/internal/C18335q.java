package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.channels.InterfaceC18221r;
import kotlinx.coroutines.flow.InterfaceC18297e;

/* renamed from: kotlinx.coroutines.flow.internal.q */
/* loaded from: classes6.dex */
public final class C18335q implements InterfaceC18297e {

    /* renamed from: a */
    public final InterfaceC18221r f53564a;

    public C18335q(InterfaceC18221r interfaceC18221r) {
        this.f53564a = interfaceC18221r;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18297e
    public Object emit(Object obj, Continuation continuation) {
        Object objMo11151B = this.f53564a.mo11151B(obj, continuation);
        return objMo11151B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo11151B : Unit.INSTANCE;
    }
}
