package p552rd;

import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: rd.k */
/* loaded from: classes4.dex */
public final class C20755k implements InterfaceC13997c {

    /* renamed from: a */
    public final C20746b f61332a;

    /* renamed from: b */
    public final InterfaceC14000f f61333b;

    public C20755k(C20746b c20746b, InterfaceC14000f interfaceC14000f) {
        this.f61332a = c20746b;
        this.f61333b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C20755k m66470a(C20746b c20746b, InterfaceC14000f interfaceC14000f) {
        return new C20755k(c20746b, interfaceC14000f);
    }

    /* renamed from: c */
    public static InterfaceC5757b m66471c(C20746b c20746b, InterfaceC23407a interfaceC23407a) {
        return (InterfaceC5757b) AbstractC13999e.m49569e(c20746b.m66442i(interfaceC23407a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC5757b get() {
        return m66471c(this.f61332a, (InterfaceC23407a) this.f61333b.get());
    }
}
