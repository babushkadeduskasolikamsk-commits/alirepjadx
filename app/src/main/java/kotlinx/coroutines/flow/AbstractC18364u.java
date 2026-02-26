package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.coroutines.flow.u */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC18364u {

    /* renamed from: a */
    public static final Function1 f53570a = new Function1() { // from class: kotlinx.coroutines.flow.s
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AbstractC18364u.m58896d(obj);
        }
    };

    /* renamed from: b */
    public static final Function2 f53571b = new Function2() { // from class: kotlinx.coroutines.flow.t
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(AbstractC18364u.m58895c(obj, obj2));
        }
    };

    /* renamed from: c */
    public static final boolean m58895c(Object obj, Object obj2) {
        return Intrinsics.areEqual(obj, obj2);
    }

    /* renamed from: d */
    public static final Object m58896d(Object obj) {
        return obj;
    }

    /* renamed from: e */
    public static final InterfaceC18294d m58897e(InterfaceC18294d interfaceC18294d) {
        return interfaceC18294d instanceof InterfaceC18308h1 ? interfaceC18294d : m58898f(interfaceC18294d, f53570a, f53571b);
    }

    /* renamed from: f */
    public static final InterfaceC18294d m58898f(InterfaceC18294d interfaceC18294d, Function1 function1, Function2 function2) {
        if (interfaceC18294d instanceof DistinctFlowImpl) {
            DistinctFlowImpl distinctFlowImpl = (DistinctFlowImpl) interfaceC18294d;
            if (distinctFlowImpl.f53399b == function1 && distinctFlowImpl.f53400c == function2) {
                return interfaceC18294d;
            }
        }
        return new DistinctFlowImpl(interfaceC18294d, function1, function2);
    }
}
