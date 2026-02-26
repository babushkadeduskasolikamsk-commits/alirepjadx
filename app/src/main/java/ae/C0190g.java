package ae;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import p040bl.InterfaceC3413b;

/* renamed from: ae.g */
/* loaded from: classes4.dex */
public final class C0190g implements InterfaceC13997c {

    /* renamed from: a */
    public final C0185b f456a;

    public C0190g(C0185b c0185b) {
        this.f456a = c0185b;
    }

    /* renamed from: a */
    public static C0190g m630a(C0185b c0185b) {
        return new C0190g(c0185b);
    }

    /* renamed from: c */
    public static InterfaceC3413b m631c(C0185b c0185b) {
        return (InterfaceC3413b) AbstractC13999e.m49569e(c0185b.m611e());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC3413b get() {
        return m631c(this.f456a);
    }
}
