package ae;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import p815zg.InterfaceC23407a;

/* renamed from: ae.e */
/* loaded from: classes4.dex */
public final class C0188e implements InterfaceC13997c {

    /* renamed from: a */
    public final C0185b f454a;

    public C0188e(C0185b c0185b) {
        this.f454a = c0185b;
    }

    /* renamed from: a */
    public static C0188e m624a(C0185b c0185b) {
        return new C0188e(c0185b);
    }

    /* renamed from: c */
    public static InterfaceC23407a m625c(C0185b c0185b) {
        return (InterfaceC23407a) AbstractC13999e.m49569e(c0185b.m609c());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC23407a get() {
        return m625c(this.f454a);
    }
}
