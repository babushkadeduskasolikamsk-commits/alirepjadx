package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;

/* renamed from: kotlinx.coroutines.v1 */
/* loaded from: classes3.dex */
public interface InterfaceC18512v1 extends CoroutineContext.Element {

    /* renamed from: m0 */
    public static final b f53781m0 = b.f53782a;

    /* renamed from: kotlinx.coroutines.v1$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m59396a(InterfaceC18512v1 interfaceC18512v1, CancellationException cancellationException, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i11 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC18512v1.mo58259b(cancellationException);
        }

        /* renamed from: b */
        public static Object m59397b(InterfaceC18512v1 interfaceC18512v1, Object obj, Function2 function2) {
            return CoroutineContext.Element.DefaultImpls.fold(interfaceC18512v1, obj, function2);
        }

        /* renamed from: c */
        public static CoroutineContext.Element m59398c(InterfaceC18512v1 interfaceC18512v1, CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.get(interfaceC18512v1, key);
        }

        /* renamed from: d */
        public static CoroutineContext m59399d(InterfaceC18512v1 interfaceC18512v1, CoroutineContext.Key key) {
            return CoroutineContext.Element.DefaultImpls.minusKey(interfaceC18512v1, key);
        }

        /* renamed from: e */
        public static CoroutineContext m59400e(InterfaceC18512v1 interfaceC18512v1, CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.plus(interfaceC18512v1, coroutineContext);
        }
    }

    /* renamed from: kotlinx.coroutines.v1$b */
    public static final class b implements CoroutineContext.Key {

        /* renamed from: a */
        public static final /* synthetic */ b f53782a = new b();
    }

    /* renamed from: S */
    Object mo58242S(Continuation continuation);

    /* renamed from: a */
    Sequence mo58257a();

    /* renamed from: b */
    void mo58259b(CancellationException cancellationException);

    /* renamed from: d0 */
    InterfaceC18502t mo58261d0(InterfaceC18510v interfaceC18510v);

    /* renamed from: h */
    boolean mo58265h();

    /* renamed from: i */
    InterfaceC18193b1 mo58267i(boolean z11, boolean z12, Function1 function1);

    boolean isActive();

    boolean isCancelled();

    /* renamed from: j */
    CancellationException mo58269j();

    /* renamed from: s */
    InterfaceC18193b1 mo58278s(Function1 function1);

    boolean start();
}
