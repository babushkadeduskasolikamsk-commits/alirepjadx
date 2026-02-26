package p552rd;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import p040bl.InterfaceC3422k;

/* renamed from: rd.j */
/* loaded from: classes4.dex */
public final class C20754j implements InterfaceC13997c {

    /* renamed from: a */
    public final C20746b f61331a;

    public C20754j(C20746b c20746b) {
        this.f61331a = c20746b;
    }

    /* renamed from: a */
    public static C20754j m66467a(C20746b c20746b) {
        return new C20754j(c20746b);
    }

    /* renamed from: c */
    public static InterfaceC3422k m66468c(C20746b c20746b) {
        return (InterfaceC3422k) AbstractC13999e.m49569e(c20746b.m66441h());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC3422k get() {
        return m66468c(this.f61331a);
    }
}
