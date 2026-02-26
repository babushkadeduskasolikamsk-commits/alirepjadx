package p515qd;

import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: qd.l */
/* loaded from: classes4.dex */
public final class C20459l implements InterfaceC13997c {

    /* renamed from: a */
    public final C20449b f60172a;

    /* renamed from: b */
    public final InterfaceC14000f f60173b;

    public C20459l(C20449b c20449b, InterfaceC14000f interfaceC14000f) {
        this.f60172a = c20449b;
        this.f60173b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C20459l m65436a(C20449b c20449b, InterfaceC14000f interfaceC14000f) {
        return new C20459l(c20449b, interfaceC14000f);
    }

    /* renamed from: c */
    public static InterfaceC5769n m65437c(C20449b c20449b, InterfaceC23407a interfaceC23407a) {
        return (InterfaceC5769n) AbstractC13999e.m49569e(c20449b.m65417j(interfaceC23407a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC5769n get() {
        return m65437c(this.f60172a, (InterfaceC23407a) this.f60173b.get());
    }
}
