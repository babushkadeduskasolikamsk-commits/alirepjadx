package p552rd;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22258c;

/* renamed from: rd.l */
/* loaded from: classes4.dex */
public final class C20756l implements InterfaceC13997c {

    /* renamed from: a */
    public final C20746b f61334a;

    /* renamed from: b */
    public final InterfaceC14000f f61335b;

    public C20756l(C20746b c20746b, InterfaceC14000f interfaceC14000f) {
        this.f61334a = c20746b;
        this.f61335b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C20756l m66473a(C20746b c20746b, InterfaceC14000f interfaceC14000f) {
        return new C20756l(c20746b, interfaceC14000f);
    }

    /* renamed from: c */
    public static InterfaceC22258c m66474c(C20746b c20746b, InterfaceC23407a interfaceC23407a) {
        return (InterfaceC22258c) AbstractC13999e.m49569e(c20746b.m66443j(interfaceC23407a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC22258c get() {
        return m66474c(this.f61334a, (InterfaceC23407a) this.f61335b.get());
    }
}
