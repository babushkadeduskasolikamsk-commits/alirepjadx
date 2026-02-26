package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class FlowKt__BuildersKt {

    /* renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$a */
    /* loaded from: classes6.dex */
    public static final class C18239a implements InterfaceC18294d {

        /* renamed from: a */
        public final /* synthetic */ Object f53406a;

        public C18239a(Object obj) {
            this.f53406a = obj;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18294d
        /* renamed from: a */
        public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
            Object objEmit = interfaceC18297e.emit(this.f53406a, continuation);
            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
        }
    }

    /* renamed from: a */
    public static final InterfaceC18294d m58633a(Iterable iterable) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3(iterable);
    }

    /* renamed from: b */
    public static final InterfaceC18294d m58634b(Function2 function2) {
        return new CallbackFlowBuilder(function2, null, 0, null, 14, null);
    }

    /* renamed from: c */
    public static final InterfaceC18294d m58635c(Function2 function2) {
        return new C18291c(function2, null, 0, null, 14, null);
    }

    /* renamed from: d */
    public static final InterfaceC18294d m58636d(Function2 function2) {
        return new C18375z0(function2);
    }

    /* renamed from: e */
    public static final InterfaceC18294d m58637e(Object obj) {
        return new C18239a(obj);
    }

    /* renamed from: f */
    public static final InterfaceC18294d m58638f(Object... objArr) {
        return new FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1(objArr);
    }
}
