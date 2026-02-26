package ae;

import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: ae.o */
/* loaded from: classes4.dex */
public final class C0198o implements InterfaceC13997c {

    /* renamed from: a */
    public final C0185b f457a;

    /* renamed from: b */
    public final InterfaceC14000f f458b;

    public C0198o(C0185b c0185b, InterfaceC14000f interfaceC14000f) {
        this.f457a = c0185b;
        this.f458b = interfaceC14000f;
    }

    /* renamed from: a */
    public static C0198o m640a(C0185b c0185b, InterfaceC14000f interfaceC14000f) {
        return new C0198o(c0185b, interfaceC14000f);
    }

    /* renamed from: c */
    public static InterfaceC5769n m641c(C0185b c0185b, InterfaceC23407a interfaceC23407a) {
        return (InterfaceC5769n) AbstractC13999e.m49569e(c0185b.m619m(interfaceC23407a));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC5769n get() {
        return m641c(this.f457a, (InterfaceC23407a) this.f458b.get());
    }
}
