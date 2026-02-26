package be;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import p815zg.InterfaceC23407a;

/* renamed from: be.e */
/* loaded from: classes4.dex */
public final class C3360e implements InterfaceC13997c {

    /* renamed from: a */
    public final C3357b f11882a;

    public C3360e(C3357b c3357b) {
        this.f11882a = c3357b;
    }

    /* renamed from: a */
    public static C3360e m15149a(C3357b c3357b) {
        return new C3360e(c3357b);
    }

    /* renamed from: c */
    public static InterfaceC23407a m15150c(C3357b c3357b) {
        return (InterfaceC23407a) AbstractC13999e.m49569e(c3357b.m15134c());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC23407a get() {
        return m15150c(this.f11882a);
    }
}
