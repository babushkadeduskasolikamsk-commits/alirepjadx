package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.flow.internal.C18329k;

/* loaded from: classes6.dex */
public abstract /* synthetic */ class FlowKt__CollectKt {
    /* renamed from: a */
    public static final Object m58645a(InterfaceC18294d interfaceC18294d, Continuation continuation) {
        Object objMo7947a = interfaceC18294d.mo7947a(C18329k.f53559a, continuation);
        return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
    }

    /* renamed from: b */
    public static final Object m58646b(InterfaceC18294d interfaceC18294d, Function2 function2, Continuation continuation) {
        Object objM58826m = AbstractC18300f.m58826m(AbstractC18356q.m58888b(AbstractC18300f.m58793Q(interfaceC18294d, function2), 0, null, 2, null), continuation);
        return objM58826m == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58826m : Unit.INSTANCE;
    }

    /* renamed from: c */
    public static final Object m58647c(InterfaceC18297e interfaceC18297e, InterfaceC18294d interfaceC18294d, Continuation continuation) {
        AbstractC18300f.m58838y(interfaceC18297e);
        Object objMo7947a = interfaceC18294d.mo7947a(interfaceC18297e, continuation);
        return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
    }

    /* renamed from: d */
    public static final InterfaceC18512v1 m58648d(InterfaceC18294d interfaceC18294d, InterfaceC18448n0 interfaceC18448n0) {
        return AbstractC18431j.m59116d(interfaceC18448n0, null, null, new FlowKt__CollectKt$launchIn$1(interfaceC18294d, null), 3, null);
    }
}
