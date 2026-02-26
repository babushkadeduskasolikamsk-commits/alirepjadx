package be;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22261f;

/* renamed from: be.p */
/* loaded from: classes4.dex */
public final class C3371p implements InterfaceC13997c {

    /* renamed from: a */
    public final C3357b f11887a;

    /* renamed from: b */
    public final InterfaceC14000f f11888b;

    public C3371p(C3357b c3357b, InterfaceC14000f interfaceC14000f) {
        this.f11887a = c3357b;
        this.f11888b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C3371p m15168a(C3357b c3357b, InterfaceC14000f interfaceC14000f) {
        return new C3371p(c3357b, interfaceC14000f);
    }

    /* renamed from: c */
    public static InterfaceC22261f m15169c(C3357b c3357b, InterfaceC23407a interfaceC23407a) {
        return (InterfaceC22261f) AbstractC13999e.m49569e(c3357b.m15145n(interfaceC23407a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC22261f get() {
        return m15169c(this.f11887a, (InterfaceC23407a) this.f11888b.get());
    }
}
