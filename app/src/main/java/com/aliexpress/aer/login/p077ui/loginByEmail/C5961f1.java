package com.aliexpress.aer.login.p077ui.loginByEmail;

import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFreshViewModel;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.f1 */
/* loaded from: classes4.dex */
public final class C5961f1 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f20193a;

    /* renamed from: b */
    public final InterfaceC14000f f20194b;

    /* renamed from: c */
    public final InterfaceC14000f f20195c;

    /* renamed from: d */
    public final InterfaceC14000f f20196d;

    /* renamed from: e */
    public final InterfaceC14000f f20197e;

    public C5961f1(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5) {
        this.f20193a = interfaceC14000f;
        this.f20194b = interfaceC14000f2;
        this.f20195c = interfaceC14000f3;
        this.f20196d = interfaceC14000f4;
        this.f20197e = interfaceC14000f5;
    }

    /* renamed from: a */
    public static C5961f1 m23923a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5) {
        return new C5961f1(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5);
    }

    /* renamed from: c */
    public static LoginEnterPasswordFreshViewModel m23924c(ProcessUseCase processUseCase, InterfaceC5703r interfaceC5703r, LoginByEmailUseCase loginByEmailUseCase, C5786a c5786a, LoginEnterPasswordFreshViewModel.InterfaceC5877a interfaceC5877a) {
        return new LoginEnterPasswordFreshViewModel(processUseCase, interfaceC5703r, loginByEmailUseCase, c5786a, interfaceC5877a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginEnterPasswordFreshViewModel get() {
        return m23924c((ProcessUseCase) this.f20193a.get(), (InterfaceC5703r) this.f20194b.get(), (LoginByEmailUseCase) this.f20195c.get(), (C5786a) this.f20196d.get(), (LoginEnterPasswordFreshViewModel.InterfaceC5877a) this.f20197e.get());
    }
}
