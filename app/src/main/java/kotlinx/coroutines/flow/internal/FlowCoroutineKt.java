package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import la0.AbstractC18905b;

/* loaded from: classes6.dex */
public abstract class FlowCoroutineKt {

    /* renamed from: kotlinx.coroutines.flow.internal.FlowCoroutineKt$a */
    public static final class C18318a implements InterfaceC18294d {

        /* renamed from: a */
        public final /* synthetic */ Function3 f53545a;

        public C18318a(Function3 function3) {
            this.f53545a = function3;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18294d
        /* renamed from: a */
        public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
            Object objM58857a = FlowCoroutineKt.m58857a(new FlowCoroutineKt$scopedFlow$1$1(this.f53545a, interfaceC18297e, null), continuation);
            return objM58857a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58857a : Unit.INSTANCE;
        }
    }

    /* renamed from: a */
    public static final Object m58857a(Function2 function2, Continuation continuation) {
        C18325g c18325g = new C18325g(continuation.get$context(), continuation);
        Object objM60775d = AbstractC18905b.m60775d(c18325g, c18325g, function2);
        if (objM60775d == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM60775d;
    }

    /* renamed from: b */
    public static final InterfaceC18294d m58858b(Function3 function3) {
        return new C18318a(function3);
    }
}
