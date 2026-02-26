package ji0;

import kotlin.jvm.internal.Intrinsics;
import summer.InterfaceC21634i;
import summer.events.C21625a;
import summer.events.InterfaceC21629e;

/* renamed from: ji0.b */
/* loaded from: classes6.dex */
public final class C17523b implements InterfaceC21629e {

    /* renamed from: a */
    public C21625a f50640a;

    @Override // summer.events.InterfaceC21629e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo57246a(C21625a performance, Void r22, InterfaceC21634i viewStateProvider) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        Intrinsics.checkNotNullParameter(viewStateProvider, "viewStateProvider");
        Object objInvoke = viewStateProvider.mo69293A().invoke();
        if (objInvoke != null) {
            performance.m69344a(objInvoke);
        }
        this.f50640a = performance;
    }

    @Override // summer.events.InterfaceC21629e
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void mo57247b(Void r12, InterfaceC21634i interfaceC21634i) {
        InterfaceC21629e.a.m69356a(this, r12, interfaceC21634i);
    }

    @Override // summer.events.InterfaceC21629e
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo57248c(Void r12, InterfaceC21634i viewStateProvider) {
        C21625a c21625a;
        Intrinsics.checkNotNullParameter(viewStateProvider, "viewStateProvider");
        Object objInvoke = viewStateProvider.mo69293A().invoke();
        if (objInvoke == null || (c21625a = this.f50640a) == null) {
            return;
        }
        c21625a.m69344a(objInvoke);
    }
}
