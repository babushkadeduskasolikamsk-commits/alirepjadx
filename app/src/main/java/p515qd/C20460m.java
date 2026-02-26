package p515qd;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22256a;

/* renamed from: qd.m */
/* loaded from: classes4.dex */
public final class C20460m implements InterfaceC13997c {

    /* renamed from: a */
    public final C20449b f60174a;

    /* renamed from: b */
    public final InterfaceC14000f f60175b;

    public C20460m(C20449b c20449b, InterfaceC14000f interfaceC14000f) {
        this.f60174a = c20449b;
        this.f60175b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C20460m m65439a(C20449b c20449b, InterfaceC14000f interfaceC14000f) {
        return new C20460m(c20449b, interfaceC14000f);
    }

    /* renamed from: c */
    public static InterfaceC22256a m65440c(C20449b c20449b, InterfaceC23407a interfaceC23407a) {
        return (InterfaceC22256a) AbstractC13999e.m49569e(c20449b.m65418k(interfaceC23407a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC22256a get() {
        return m65440c(this.f60174a, (InterfaceC23407a) this.f60175b.get());
    }
}
