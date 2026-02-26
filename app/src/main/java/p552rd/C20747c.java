package p552rd;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22257b;

/* renamed from: rd.c */
/* loaded from: classes4.dex */
public final class C20747c implements InterfaceC13997c {

    /* renamed from: a */
    public final C20746b f61323a;

    /* renamed from: b */
    public final InterfaceC14000f f61324b;

    public C20747c(C20746b c20746b, InterfaceC14000f interfaceC14000f) {
        this.f61323a = c20746b;
        this.f61324b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C20747c m66446a(C20746b c20746b, InterfaceC14000f interfaceC14000f) {
        return new C20747c(c20746b, interfaceC14000f);
    }

    /* renamed from: c */
    public static InterfaceC22257b m66447c(C20746b c20746b, InterfaceC23407a interfaceC23407a) {
        return (InterfaceC22257b) AbstractC13999e.m49569e(c20746b.m66434a(interfaceC23407a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC22257b get() {
        return m66447c(this.f61323a, (InterfaceC23407a) this.f61324b.get());
    }
}
