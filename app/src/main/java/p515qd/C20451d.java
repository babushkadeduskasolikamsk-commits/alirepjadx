package p515qd;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import p815zg.InterfaceC23407a;

/* renamed from: qd.d */
/* loaded from: classes4.dex */
public final class C20451d implements InterfaceC13997c {

    /* renamed from: a */
    public final C20449b f60169a;

    public C20451d(C20449b c20449b) {
        this.f60169a = c20449b;
    }

    /* renamed from: a */
    public static C20451d m65422a(C20449b c20449b) {
        return new C20451d(c20449b);
    }

    /* renamed from: c */
    public static InterfaceC23407a m65423c(C20449b c20449b) {
        return (InterfaceC23407a) AbstractC13999e.m49569e(c20449b.m65409b());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC23407a get() {
        return m65423c(this.f60169a);
    }
}
