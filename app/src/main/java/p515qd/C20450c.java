package p515qd;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22257b;

/* renamed from: qd.c */
/* loaded from: classes4.dex */
public final class C20450c implements InterfaceC13997c {

    /* renamed from: a */
    public final C20449b f60167a;

    /* renamed from: b */
    public final InterfaceC14000f f60168b;

    public C20450c(C20449b c20449b, InterfaceC14000f interfaceC14000f) {
        this.f60167a = c20449b;
        this.f60168b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C20450c m65419a(C20449b c20449b, InterfaceC14000f interfaceC14000f) {
        return new C20450c(c20449b, interfaceC14000f);
    }

    /* renamed from: c */
    public static InterfaceC22257b m65420c(C20449b c20449b, InterfaceC23407a interfaceC23407a) {
        return (InterfaceC22257b) AbstractC13999e.m49569e(c20449b.m65408a(interfaceC23407a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC22257b get() {
        return m65420c(this.f60167a, (InterfaceC23407a) this.f60168b.get());
    }
}
