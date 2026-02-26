package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;

/* loaded from: classes6.dex */
public abstract class CombineKt {
    /* renamed from: a */
    public static final Object m58855a(InterfaceC18297e interfaceC18297e, InterfaceC18294d[] interfaceC18294dArr, Function0 function0, Function3 function3, Continuation continuation) {
        Object objM58857a = FlowCoroutineKt.m58857a(new CombineKt$combineInternal$2(interfaceC18294dArr, function0, function3, interfaceC18297e, null), continuation);
        return objM58857a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58857a : Unit.INSTANCE;
    }
}
