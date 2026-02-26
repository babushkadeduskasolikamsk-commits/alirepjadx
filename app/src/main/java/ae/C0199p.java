package ae;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22261f;

/* renamed from: ae.p */
/* loaded from: classes4.dex */
public final class C0199p implements InterfaceC13997c {

    /* renamed from: a */
    public final C0185b f459a;

    /* renamed from: b */
    public final InterfaceC14000f f460b;

    public C0199p(C0185b c0185b, InterfaceC14000f interfaceC14000f) {
        this.f459a = c0185b;
        this.f460b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C0199p m643a(C0185b c0185b, InterfaceC14000f interfaceC14000f) {
        return new C0199p(c0185b, interfaceC14000f);
    }

    /* renamed from: c */
    public static InterfaceC22261f m644c(C0185b c0185b, InterfaceC23407a interfaceC23407a) {
        return (InterfaceC22261f) AbstractC13999e.m49569e(c0185b.m620n(interfaceC23407a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC22261f get() {
        return m644c(this.f459a, (InterfaceC23407a) this.f460b.get());
    }
}
