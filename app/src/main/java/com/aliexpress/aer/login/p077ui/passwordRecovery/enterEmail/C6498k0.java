package com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail;

import com.aliexpress.aer.login.data.repositories.InterfaceC5669a;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.k0 */
/* loaded from: classes4.dex */
public final class C6498k0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f21158a;

    /* renamed from: b */
    public final InterfaceC14000f f21159b;

    /* renamed from: c */
    public final InterfaceC14000f f21160c;

    public C6498k0(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3) {
        this.f21158a = interfaceC14000f;
        this.f21159b = interfaceC14000f2;
        this.f21160c = interfaceC14000f3;
    }

    /* renamed from: a */
    public static C6498k0 m25372a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3) {
        return new C6498k0(interfaceC14000f, interfaceC14000f2, interfaceC14000f3);
    }

    /* renamed from: c */
    public static PasswordRecoveryFreshViewModel m25373c(InterfaceC5669a interfaceC5669a, InterfaceC5759d interfaceC5759d, InterfaceC5703r interfaceC5703r) {
        return new PasswordRecoveryFreshViewModel(interfaceC5669a, interfaceC5759d, interfaceC5703r);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PasswordRecoveryFreshViewModel get() {
        return m25373c((InterfaceC5669a) this.f21158a.get(), (InterfaceC5759d) this.f21159b.get(), (InterfaceC5703r) this.f21160c.get());
    }
}
