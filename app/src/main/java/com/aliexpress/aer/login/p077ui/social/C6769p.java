package com.aliexpress.aer.login.p077ui.social;

import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.login.data.repositories.InterfaceC5680f0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess;
import com.aliexpress.aer.login.domain.LoginBySnsUseCase;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.social.p */
/* loaded from: classes4.dex */
public final class C6769p implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f21572a;

    /* renamed from: b */
    public final InterfaceC14000f f21573b;

    /* renamed from: c */
    public final InterfaceC14000f f21574c;

    /* renamed from: d */
    public final InterfaceC14000f f21575d;

    /* renamed from: e */
    public final InterfaceC14000f f21576e;

    /* renamed from: f */
    public final InterfaceC14000f f21577f;

    public C6769p(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        this.f21572a = interfaceC14000f;
        this.f21573b = interfaceC14000f2;
        this.f21574c = interfaceC14000f3;
        this.f21575d = interfaceC14000f4;
        this.f21576e = interfaceC14000f5;
        this.f21577f = interfaceC14000f6;
    }

    /* renamed from: a */
    public static C6769p m25969a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        return new C6769p(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5, interfaceC14000f6);
    }

    /* renamed from: c */
    public static LoginBySocialViewModel m25970c(InterfaceC5680f0 interfaceC5680f0, LoginBySnsUseCase loginBySnsUseCase, InterfaceC5698o0 interfaceC5698o0, C5786a c5786a, SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, ExecuteOnAuthSuccess executeOnAuthSuccess) {
        return new LoginBySocialViewModel(interfaceC5680f0, loginBySnsUseCase, interfaceC5698o0, c5786a, setupAuthorizedUserAdultInfoUseCase, executeOnAuthSuccess);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginBySocialViewModel get() {
        return m25970c((InterfaceC5680f0) this.f21572a.get(), (LoginBySnsUseCase) this.f21573b.get(), (InterfaceC5698o0) this.f21574c.get(), (C5786a) this.f21575d.get(), (SetupAuthorizedUserAdultInfoUseCase) this.f21576e.get(), (ExecuteOnAuthSuccess) this.f21577f.get());
    }
}
