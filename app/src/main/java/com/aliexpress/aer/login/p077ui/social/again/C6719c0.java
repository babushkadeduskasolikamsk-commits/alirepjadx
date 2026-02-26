package com.aliexpress.aer.login.p077ui.social.again;

import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.social.again.c0 */
/* loaded from: classes4.dex */
public final class C6719c0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f21531a;

    /* renamed from: b */
    public final InterfaceC14000f f21532b;

    /* renamed from: c */
    public final InterfaceC14000f f21533c;

    public C6719c0(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3) {
        this.f21531a = interfaceC14000f;
        this.f21532b = interfaceC14000f2;
        this.f21533c = interfaceC14000f3;
    }

    /* renamed from: a */
    public static C6719c0 m25955a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3) {
        return new C6719c0(interfaceC14000f, interfaceC14000f2, interfaceC14000f3);
    }

    /* renamed from: c */
    public static LoginBySocialAgainFreshViewModel m25956c(InterfaceC5688j0 interfaceC5688j0, InterfaceC5703r interfaceC5703r, InterfaceC6714a interfaceC6714a) {
        return new LoginBySocialAgainFreshViewModel(interfaceC5688j0, interfaceC5703r, interfaceC6714a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginBySocialAgainFreshViewModel get() {
        return m25956c((InterfaceC5688j0) this.f21531a.get(), (InterfaceC5703r) this.f21532b.get(), (InterfaceC6714a) this.f21533c.get());
    }
}
