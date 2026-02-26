package be;

import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: be.o */
/* loaded from: classes4.dex */
public final class C3370o implements InterfaceC13997c {

    /* renamed from: a */
    public final C3357b f11885a;

    /* renamed from: b */
    public final InterfaceC14000f f11886b;

    public C3370o(C3357b c3357b, InterfaceC14000f interfaceC14000f) {
        this.f11885a = c3357b;
        this.f11886b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C3370o m15165a(C3357b c3357b, InterfaceC14000f interfaceC14000f) {
        return new C3370o(c3357b, interfaceC14000f);
    }

    /* renamed from: c */
    public static InterfaceC5769n m15166c(C3357b c3357b, InterfaceC23407a interfaceC23407a) {
        return (InterfaceC5769n) AbstractC13999e.m49569e(c3357b.m15144m(interfaceC23407a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC5769n get() {
        return m15166c(this.f11885a, (InterfaceC23407a) this.f11886b.get());
    }
}
