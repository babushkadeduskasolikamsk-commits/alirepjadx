package ae;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22261f;

/* renamed from: ae.q */
/* loaded from: classes4.dex */
public final class C0200q implements InterfaceC13997c {

    /* renamed from: a */
    public final C0185b f461a;

    /* renamed from: b */
    public final InterfaceC14000f f462b;

    public C0200q(C0185b c0185b, InterfaceC14000f interfaceC14000f) {
        this.f461a = c0185b;
        this.f462b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C0200q m646a(C0185b c0185b, InterfaceC14000f interfaceC14000f) {
        return new C0200q(c0185b, interfaceC14000f);
    }

    /* renamed from: c */
    public static InterfaceC22261f m647c(C0185b c0185b, InterfaceC23407a interfaceC23407a) {
        return (InterfaceC22261f) AbstractC13999e.m49569e(c0185b.m621o(interfaceC23407a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC22261f get() {
        return m647c(this.f461a, (InterfaceC23407a) this.f462b.get());
    }
}
