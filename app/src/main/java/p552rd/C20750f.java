package p552rd;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import p040bl.InterfaceC3412a;

/* renamed from: rd.f */
/* loaded from: classes4.dex */
public final class C20750f implements InterfaceC13997c {

    /* renamed from: a */
    public final C20746b f61327a;

    public C20750f(C20746b c20746b) {
        this.f61327a = c20746b;
    }

    /* renamed from: a */
    public static C20750f m66455a(C20746b c20746b) {
        return new C20750f(c20746b);
    }

    /* renamed from: c */
    public static InterfaceC3412a m66456c(C20746b c20746b) {
        return (InterfaceC3412a) AbstractC13999e.m49569e(c20746b.m66437d());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC3412a get() {
        return m66456c(this.f61327a);
    }
}
