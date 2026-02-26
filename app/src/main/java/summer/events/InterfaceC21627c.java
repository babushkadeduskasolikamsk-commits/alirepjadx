package summer.events;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import summer.InterfaceC21611e;
import summer.events.EventPerformerFactory;

/* renamed from: summer.events.c */
/* loaded from: classes6.dex */
public interface InterfaceC21627c extends InterfaceC21611e, EventPerformerFactory {

    /* renamed from: summer.events.c$a */
    public static final class a {
        /* renamed from: a */
        public static C21630f m69347a(InterfaceC21627c interfaceC21627c, Function1 getViewEvent) {
            Intrinsics.checkNotNullParameter(getViewEvent, "getViewEvent");
            return new C21630f(getViewEvent);
        }

        /* renamed from: b */
        public static C21626b m69348b(InterfaceC21627c interfaceC21627c, C21630f receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return EventPerformerFactory.DefaultImpls.m69335a(interfaceC21627c, receiver);
        }

        /* renamed from: c */
        public static C21626b m69349c(InterfaceC21627c interfaceC21627c, C21630f receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return EventPerformerFactory.DefaultImpls.m69336b(interfaceC21627c, receiver);
        }

        /* renamed from: d */
        public static C21626b m69350d(InterfaceC21627c interfaceC21627c, C21630f receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return EventPerformerFactory.DefaultImpls.m69337c(interfaceC21627c, receiver);
        }

        /* renamed from: e */
        public static C21626b m69351e(InterfaceC21627c interfaceC21627c, C21630f receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return EventPerformerFactory.DefaultImpls.m69338d(interfaceC21627c, receiver);
        }

        /* renamed from: f */
        public static C21626b m69352f(InterfaceC21627c interfaceC21627c, C21630f receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return EventPerformerFactory.DefaultImpls.m69339e(interfaceC21627c, receiver);
        }

        /* renamed from: g */
        public static Object m69353g(InterfaceC21627c interfaceC21627c, C21626b receiver, InterfaceC21629e strategy) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            return m69355i(interfaceC21627c, receiver, strategy, null, null, 4, null);
        }

        /* renamed from: h */
        public static Object m69354h(InterfaceC21627c interfaceC21627c, C21626b receiver, InterfaceC21629e strategy, Object obj, InterfaceC21628d interfaceC21628d) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            EventProxy eventProxy = new EventProxy(receiver.m69346b(), obj, interfaceC21627c.mo69296G(), interfaceC21628d, strategy);
            interfaceC21627c.mo69308l(eventProxy);
            return receiver.m69345a().invoke(eventProxy);
        }

        /* renamed from: i */
        public static /* synthetic */ Object m69355i(InterfaceC21627c interfaceC21627c, C21626b c21626b, InterfaceC21629e interfaceC21629e, Object obj, InterfaceC21628d interfaceC21628d, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: using");
            }
            if ((i11 & 4) != 0) {
                interfaceC21628d = null;
            }
            return interfaceC21627c.mo69309r(c21626b, interfaceC21629e, obj, interfaceC21628d);
        }
    }

    /* renamed from: C */
    Object mo69294C(C21626b c21626b, InterfaceC21629e interfaceC21629e);

    /* renamed from: l */
    void mo69308l(EventProxy eventProxy);

    /* renamed from: r */
    Object mo69309r(C21626b c21626b, InterfaceC21629e interfaceC21629e, Object obj, InterfaceC21628d interfaceC21628d);
}
