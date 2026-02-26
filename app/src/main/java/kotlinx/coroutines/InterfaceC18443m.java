package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: kotlinx.coroutines.m */
/* loaded from: classes3.dex */
public interface InterfaceC18443m extends Continuation {

    /* renamed from: kotlinx.coroutines.m$a */
    /* loaded from: classes6.dex */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ boolean m59136a(InterfaceC18443m interfaceC18443m, Throwable th2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i11 & 1) != 0) {
                th2 = null;
            }
            return interfaceC18443m.mo59133q(th2);
        }
    }

    /* renamed from: A */
    Object mo59126A(Object obj, Object obj2, Function3 function3);

    /* renamed from: D */
    void mo59127D(Object obj);

    /* renamed from: h */
    boolean mo59128h();

    boolean isActive();

    /* renamed from: l */
    void mo59129l(Function1 function1);

    /* renamed from: n */
    Object mo59130n(Throwable th2);

    /* renamed from: o */
    void mo59131o(AbstractC18385i0 abstractC18385i0, Throwable th2);

    /* renamed from: p */
    void mo59132p(Object obj, Function1 function1);

    /* renamed from: q */
    boolean mo59133q(Throwable th2);

    /* renamed from: w */
    void mo59134w(Object obj, Function3 function3);

    /* renamed from: x */
    void mo59135x(AbstractC18385i0 abstractC18385i0, Object obj);
}
