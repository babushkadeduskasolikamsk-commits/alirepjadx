package kotlinx.coroutines.sync;

import kotlin.coroutines.Continuation;

/* renamed from: kotlinx.coroutines.sync.a */
/* loaded from: classes3.dex */
public interface InterfaceC18492a {

    /* renamed from: kotlinx.coroutines.sync.a$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ Object m59358a(InterfaceC18492a interfaceC18492a, Object obj, Continuation continuation, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lock");
            }
            if ((i11 & 1) != 0) {
                obj = null;
            }
            return interfaceC18492a.mo12825g(obj, continuation);
        }

        /* renamed from: b */
        public static /* synthetic */ boolean m59359b(InterfaceC18492a interfaceC18492a, Object obj, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryLock");
            }
            if ((i11 & 1) != 0) {
                obj = null;
            }
            return interfaceC18492a.mo12823c(obj);
        }

        /* renamed from: c */
        public static /* synthetic */ void m59360c(InterfaceC18492a interfaceC18492a, Object obj, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
            }
            if ((i11 & 1) != 0) {
                obj = null;
            }
            interfaceC18492a.mo12826h(obj);
        }
    }

    /* renamed from: c */
    boolean mo12823c(Object obj);

    /* renamed from: e */
    boolean mo12824e();

    /* renamed from: g */
    Object mo12825g(Object obj, Continuation continuation);

    /* renamed from: h */
    void mo12826h(Object obj);
}
