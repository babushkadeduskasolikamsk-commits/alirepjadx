package summer;

import ji0.C17522a;
import ji0.C17524c;
import ki0.C17776a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import summer.events.C21626b;
import summer.events.InterfaceC21627c;
import summer.state.StateProxy;
import summer.state.StateProxyFactory;

/* renamed from: summer.a */
/* loaded from: classes6.dex */
public interface InterfaceC21604a extends LifecycleViewModel, StateProxyFactory, InterfaceC21627c, C17776a.a, C17524c.a, C17522a.a {

    /* renamed from: summer.a$a */
    public static final class a {
        /* renamed from: a */
        public static Object m69312a(InterfaceC21604a interfaceC21604a, C21626b receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return C17522a.a.C23762a.m57252a(interfaceC21604a, receiver);
        }

        /* renamed from: b */
        public static Object m69313b(InterfaceC21604a interfaceC21604a, C21626b receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return C17524c.a.C23763a.m57259a(interfaceC21604a, receiver);
        }

        /* renamed from: c */
        public static StateProxy.C21635a m69314c(InterfaceC21604a interfaceC21604a, Function1 function1, Object obj) {
            return C17776a.a.C23765a.m57934a(interfaceC21604a, function1, obj);
        }
    }
}
