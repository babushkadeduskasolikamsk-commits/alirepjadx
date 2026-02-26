package com.aliexpress.aer.login.p077ui.loginByEmail.again;

import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.k0 */
/* loaded from: classes4.dex */
public final class C5918k0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f20144a;

    /* renamed from: b */
    public final InterfaceC14000f f20145b;

    /* renamed from: c */
    public final InterfaceC14000f f20146c;

    /* renamed from: d */
    public final InterfaceC14000f f20147d;

    /* renamed from: e */
    public final InterfaceC14000f f20148e;

    public C5918k0(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5) {
        this.f20144a = interfaceC14000f;
        this.f20145b = interfaceC14000f2;
        this.f20146c = interfaceC14000f3;
        this.f20147d = interfaceC14000f4;
        this.f20148e = interfaceC14000f5;
    }

    /* renamed from: a */
    public static C5918k0 m23879a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5) {
        return new C5918k0(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5);
    }

    /* renamed from: c */
    public static LoginByEmailAgainFreshViewModel m23880c(ProcessUseCase processUseCase, LoginByEmailUseCase loginByEmailUseCase, C5786a c5786a, InterfaceC5703r interfaceC5703r, InterfaceC5897a interfaceC5897a) {
        return new LoginByEmailAgainFreshViewModel(processUseCase, loginByEmailUseCase, c5786a, interfaceC5703r, interfaceC5897a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginByEmailAgainFreshViewModel get() {
        return m23880c((ProcessUseCase) this.f20144a.get(), (LoginByEmailUseCase) this.f20145b.get(), (C5786a) this.f20146c.get(), (InterfaceC5703r) this.f20147d.get(), (InterfaceC5897a) this.f20148e.get());
    }
}
