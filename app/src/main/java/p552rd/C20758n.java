package p552rd;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22256a;

/* renamed from: rd.n */
/* loaded from: classes4.dex */
public final class C20758n implements InterfaceC13997c {

    /* renamed from: a */
    public final C20746b f61338a;

    /* renamed from: b */
    public final InterfaceC14000f f61339b;

    public C20758n(C20746b c20746b, InterfaceC14000f interfaceC14000f) {
        this.f61338a = c20746b;
        this.f61339b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C20758n m66479a(C20746b c20746b, InterfaceC14000f interfaceC14000f) {
        return new C20758n(c20746b, interfaceC14000f);
    }

    /* renamed from: c */
    public static InterfaceC22256a m66480c(C20746b c20746b, InterfaceC23407a interfaceC23407a) {
        return (InterfaceC22256a) AbstractC13999e.m49569e(c20746b.m66445l(interfaceC23407a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC22256a get() {
        return m66480c(this.f61338a, (InterfaceC23407a) this.f61339b.get());
    }
}
