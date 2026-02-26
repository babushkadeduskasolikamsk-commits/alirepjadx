package com.aliexpress.aer.login.domain;

import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.login.data.repositories.InterfaceC5693m;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.domain.p */
/* loaded from: classes4.dex */
public final class C5738p implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19744a;

    /* renamed from: b */
    public final InterfaceC14000f f19745b;

    /* renamed from: c */
    public final InterfaceC14000f f19746c;

    /* renamed from: d */
    public final InterfaceC14000f f19747d;

    /* renamed from: e */
    public final InterfaceC14000f f19748e;

    /* renamed from: f */
    public final InterfaceC14000f f19749f;

    public C5738p(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        this.f19744a = interfaceC14000f;
        this.f19745b = interfaceC14000f2;
        this.f19746c = interfaceC14000f3;
        this.f19747d = interfaceC14000f4;
        this.f19748e = interfaceC14000f5;
        this.f19749f = interfaceC14000f6;
    }

    /* renamed from: a */
    public static C5738p m23164a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        return new C5738p(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5, interfaceC14000f6);
    }

    /* renamed from: c */
    public static RegisterPhoneUseCase m23165c(InterfaceC5693m interfaceC5693m, InterfaceC5698o0 interfaceC5698o0, C5786a c5786a, ExecuteOnAuthSuccess executeOnAuthSuccess, ProcessUseCase processUseCase, SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase) {
        return new RegisterPhoneUseCase(interfaceC5693m, interfaceC5698o0, c5786a, executeOnAuthSuccess, processUseCase, setupAuthorizedUserAdultInfoUseCase);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RegisterPhoneUseCase get() {
        return m23165c((InterfaceC5693m) this.f19744a.get(), (InterfaceC5698o0) this.f19745b.get(), (C5786a) this.f19746c.get(), (ExecuteOnAuthSuccess) this.f19747d.get(), (ProcessUseCase) this.f19748e.get(), (SetupAuthorizedUserAdultInfoUseCase) this.f19749f.get());
    }
}
