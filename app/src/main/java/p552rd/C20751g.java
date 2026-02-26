package p552rd;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import p160dl.InterfaceC14061a;

/* renamed from: rd.g */
/* loaded from: classes4.dex */
public final class C20751g implements InterfaceC13997c {

    /* renamed from: a */
    public final C20746b f61328a;

    public C20751g(C20746b c20746b) {
        this.f61328a = c20746b;
    }

    /* renamed from: a */
    public static C20751g m66458a(C20746b c20746b) {
        return new C20751g(c20746b);
    }

    /* renamed from: c */
    public static InterfaceC14061a m66459c(C20746b c20746b) {
        return (InterfaceC14061a) AbstractC13999e.m49569e(c20746b.m66438e());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC14061a get() {
        return m66459c(this.f61328a);
    }
}
