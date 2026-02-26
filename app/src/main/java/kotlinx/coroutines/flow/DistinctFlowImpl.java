package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.AbstractC18330l;

/* loaded from: classes6.dex */
public final class DistinctFlowImpl implements InterfaceC18294d {

    /* renamed from: a */
    public final InterfaceC18294d f53398a;

    /* renamed from: b */
    public final Function1 f53399b;

    /* renamed from: c */
    public final Function2 f53400c;

    public DistinctFlowImpl(InterfaceC18294d interfaceC18294d, Function1 function1, Function2 function2) {
        this.f53398a = interfaceC18294d;
        this.f53399b = function1;
        this.f53400c = function2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlinx.coroutines.internal.c0] */
    @Override // kotlinx.coroutines.flow.InterfaceC18294d
    /* renamed from: a */
    public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = AbstractC18330l.f53560a;
        Object objMo7947a = this.f53398a.mo7947a(new DistinctFlowImpl$collect$2(this, objectRef, interfaceC18297e), continuation);
        return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
    }
}
