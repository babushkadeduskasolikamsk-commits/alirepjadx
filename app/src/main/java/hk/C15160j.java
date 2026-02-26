package hk;

import com.aliexpress.aer.login.data.repositories.InterfaceC5680f0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5685i;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: hk.j */
/* loaded from: classes4.dex */
public final class C15160j implements InterfaceC13997c {

    /* renamed from: a */
    public final C15154d f44849a;

    /* renamed from: b */
    public final InterfaceC14000f f44850b;

    /* renamed from: c */
    public final InterfaceC14000f f44851c;

    /* renamed from: d */
    public final InterfaceC14000f f44852d;

    public C15160j(C15154d c15154d, InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3) {
        this.f44849a = c15154d;
        this.f44850b = interfaceC14000f;
        this.f44851c = interfaceC14000f2;
        this.f44852d = interfaceC14000f3;
    }

    /* renamed from: a */
    public static C15160j m52957a(C15154d c15154d, InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3) {
        return new C15160j(c15154d, interfaceC14000f, interfaceC14000f2, interfaceC14000f3);
    }

    /* renamed from: c */
    public static PhoneInitUseCase m52958c(C15154d c15154d, InterfaceC5680f0 interfaceC5680f0, InterfaceC5685i interfaceC5685i, ProcessUseCase processUseCase) {
        return (PhoneInitUseCase) AbstractC13999e.m49569e(c15154d.m52939f(interfaceC5680f0, interfaceC5685i, processUseCase));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhoneInitUseCase get() {
        return m52958c(this.f44849a, (InterfaceC5680f0) this.f44850b.get(), (InterfaceC5685i) this.f44851c.get(), (ProcessUseCase) this.f44852d.get());
    }
}
