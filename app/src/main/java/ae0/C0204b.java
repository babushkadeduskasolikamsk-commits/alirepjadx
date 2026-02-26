package ae0;

import fe0.C14475b;
import fe0.InterfaceC14474a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ae0.b */
/* loaded from: classes3.dex */
public final class C0204b {

    /* renamed from: a */
    public final Function1 f480a;

    /* renamed from: b */
    public C0203a f481b;

    public C0204b(Function1 templateChanges) {
        Intrinsics.checkNotNullParameter(templateChanges, "templateChanges");
        this.f480a = templateChanges;
    }

    /* renamed from: a */
    public final C0203a m669a() {
        return this.f481b;
    }

    /* renamed from: b */
    public final void m670b(InterfaceC14474a rootWidget) {
        Intrinsics.checkNotNullParameter(rootWidget, "rootWidget");
        C0203a c0203aM669a = m669a();
        m672d(new C0203a(rootWidget, 0, 0, c0203aM669a != null ? c0203aM669a.m667e() + 1 : 0));
    }

    /* renamed from: c */
    public final void m671c(InterfaceC14474a interfaceC14474a, C14475b mesh, int i11) {
        Intrinsics.checkNotNullParameter(mesh, "mesh");
        if (interfaceC14474a == null) {
            m672d(null);
        } else {
            m672d(new C0203a(interfaceC14474a, mesh.m50958a(), mesh.m50959b(), i11));
        }
    }

    /* renamed from: d */
    public final void m672d(C0203a c0203a) {
        this.f481b = c0203a;
        this.f480a.invoke(m669a());
    }

    /* renamed from: e */
    public final void m673e(InterfaceC14474a rootWidget) {
        Intrinsics.checkNotNullParameter(rootWidget, "rootWidget");
        C0203a c0203aM669a = m669a();
        if (c0203aM669a == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        m672d(C0203a.m663b(c0203aM669a, rootWidget, 0, 0, 0, 14, null));
    }
}
