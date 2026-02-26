package com.aliexpress.aer.login.domain;

import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.login.data.repositories.InterfaceC5681g;
import com.aliexpress.aer.login.data.repositories.InterfaceC5689k;
import com.aliexpress.aer.login.data.repositories.InterfaceC5697o;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.domain.i */
/* loaded from: classes4.dex */
public final class C5731i implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19724a;

    /* renamed from: b */
    public final InterfaceC14000f f19725b;

    /* renamed from: c */
    public final InterfaceC14000f f19726c;

    /* renamed from: d */
    public final InterfaceC14000f f19727d;

    /* renamed from: e */
    public final InterfaceC14000f f19728e;

    /* renamed from: f */
    public final InterfaceC14000f f19729f;

    /* renamed from: g */
    public final InterfaceC14000f f19730g;

    /* renamed from: h */
    public final InterfaceC14000f f19731h;

    public C5731i(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6, InterfaceC14000f interfaceC14000f7, InterfaceC14000f interfaceC14000f8) {
        this.f19724a = interfaceC14000f;
        this.f19725b = interfaceC14000f2;
        this.f19726c = interfaceC14000f3;
        this.f19727d = interfaceC14000f4;
        this.f19728e = interfaceC14000f5;
        this.f19729f = interfaceC14000f6;
        this.f19730g = interfaceC14000f7;
        this.f19731h = interfaceC14000f8;
    }

    /* renamed from: a */
    public static C5731i m23158a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6, InterfaceC14000f interfaceC14000f7, InterfaceC14000f interfaceC14000f8) {
        return new C5731i(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5, interfaceC14000f6, interfaceC14000f7, interfaceC14000f8);
    }

    /* renamed from: c */
    public static PhoneVerifyLoginUseCase m23159c(InterfaceC5697o interfaceC5697o, InterfaceC5689k interfaceC5689k, InterfaceC5681g interfaceC5681g, InterfaceC5698o0 interfaceC5698o0, C5786a c5786a, ProcessUseCase processUseCase, SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, ExecuteOnAuthSuccess executeOnAuthSuccess) {
        return new PhoneVerifyLoginUseCase(interfaceC5697o, interfaceC5689k, interfaceC5681g, interfaceC5698o0, c5786a, processUseCase, setupAuthorizedUserAdultInfoUseCase, executeOnAuthSuccess);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhoneVerifyLoginUseCase get() {
        return m23159c((InterfaceC5697o) this.f19724a.get(), (InterfaceC5689k) this.f19725b.get(), (InterfaceC5681g) this.f19726c.get(), (InterfaceC5698o0) this.f19727d.get(), (C5786a) this.f19728e.get(), (ProcessUseCase) this.f19729f.get(), (SetupAuthorizedUserAdultInfoUseCase) this.f19730g.get(), (ExecuteOnAuthSuccess) this.f19731h.get());
    }
}
