package kotlinx.coroutines;

import kotlin.Result;

/* renamed from: kotlinx.coroutines.y */
/* loaded from: classes3.dex */
public abstract class AbstractC18522y {
    /* renamed from: a */
    public static final InterfaceC18514w m59428a(InterfaceC18512v1 interfaceC18512v1) {
        return new C18518x(interfaceC18512v1);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC18514w m59429b(InterfaceC18512v1 interfaceC18512v1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC18512v1 = null;
        }
        return m59428a(interfaceC18512v1);
    }

    /* renamed from: c */
    public static final boolean m59430c(InterfaceC18514w interfaceC18514w, Object obj) {
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(obj);
        return thM74320exceptionOrNullimpl == null ? interfaceC18514w.mo59406I(obj) : interfaceC18514w.mo59405G(thM74320exceptionOrNullimpl);
    }
}
