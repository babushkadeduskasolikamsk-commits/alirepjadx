package com.aliexpress.aer.login.p077ui.social.again;

import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.social.again.o0 */
/* loaded from: classes4.dex */
public final class C6743o0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f21552a;

    /* renamed from: b */
    public final InterfaceC14000f f21553b;

    /* renamed from: c */
    public final InterfaceC14000f f21554c;

    public C6743o0(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3) {
        this.f21552a = interfaceC14000f;
        this.f21553b = interfaceC14000f2;
        this.f21554c = interfaceC14000f3;
    }

    /* renamed from: a */
    public static C6743o0 m25959a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3) {
        return new C6743o0(interfaceC14000f, interfaceC14000f2, interfaceC14000f3);
    }

    /* renamed from: c */
    public static LoginBySocialAgainViewModel m25960c(InterfaceC5688j0 interfaceC5688j0, InterfaceC5703r interfaceC5703r, InterfaceC6714a interfaceC6714a) {
        return new LoginBySocialAgainViewModel(interfaceC5688j0, interfaceC5703r, interfaceC6714a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginBySocialAgainViewModel get() {
        return m25960c((InterfaceC5688j0) this.f21552a.get(), (InterfaceC5703r) this.f21553b.get(), (InterfaceC6714a) this.f21554c.get());
    }
}
