package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.C18403h;

/* renamed from: kotlinx.coroutines.q */
/* loaded from: classes3.dex */
public abstract class AbstractC18459q {
    /* renamed from: a */
    public static final void m59198a(InterfaceC18443m interfaceC18443m, InterfaceC18193b1 interfaceC18193b1) {
        m59200c(interfaceC18443m, new C18198c1(interfaceC18193b1));
    }

    /* renamed from: b */
    public static final C18451o m59199b(Continuation continuation) {
        if (!(continuation instanceof C18403h)) {
            return new C18451o(continuation, 1);
        }
        C18451o c18451oM59021j = ((C18403h) continuation).m59021j();
        if (c18451oM59021j != null) {
            if (!c18451oM59021j.m59164R()) {
                c18451oM59021j = null;
            }
            if (c18451oM59021j != null) {
                return c18451oM59021j;
            }
        }
        return new C18451o(continuation, 2);
    }

    /* renamed from: c */
    public static final void m59200c(InterfaceC18443m interfaceC18443m, InterfaceC18439l interfaceC18439l) {
        if (!(interfaceC18443m instanceof C18451o)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((C18451o) interfaceC18443m).m59159L(interfaceC18439l);
    }
}
