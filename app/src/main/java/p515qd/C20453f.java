package p515qd;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import p040bl.InterfaceC3412a;

/* renamed from: qd.f */
/* loaded from: classes4.dex */
public final class C20453f implements InterfaceC13997c {

    /* renamed from: a */
    public final C20449b f60171a;

    public C20453f(C20449b c20449b) {
        this.f60171a = c20449b;
    }

    /* renamed from: a */
    public static C20453f m65428a(C20449b c20449b) {
        return new C20453f(c20449b);
    }

    /* renamed from: c */
    public static InterfaceC3412a m65429c(C20449b c20449b) {
        return (InterfaceC3412a) AbstractC13999e.m49569e(c20449b.m65411d());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC3412a get() {
        return m65429c(this.f60171a);
    }
}
