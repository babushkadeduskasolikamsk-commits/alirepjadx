package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* renamed from: kotlinx.coroutines.o2 */
/* loaded from: classes3.dex */
public interface InterfaceC18454o2 extends CoroutineContext.Element {

    /* renamed from: kotlinx.coroutines.o2$a */
    public static final class a {
        /* renamed from: a */
        public static Object m59192a(InterfaceC18454o2 interfaceC18454o2, Object obj, Function2 function2) {
            return CoroutineContext.Element.DefaultImpls.fold(interfaceC18454o2, obj, function2);
        }

        /* renamed from: b */
        public static CoroutineContext m59193b(InterfaceC18454o2 interfaceC18454o2, CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.plus(interfaceC18454o2, coroutineContext);
        }
    }

    /* renamed from: E */
    void mo59052E(CoroutineContext coroutineContext, Object obj);

    /* renamed from: c0 */
    Object mo59053c0(CoroutineContext coroutineContext);
}
