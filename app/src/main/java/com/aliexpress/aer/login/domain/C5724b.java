package com.aliexpress.aer.login.domain;

import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.login.data.repositories.InterfaceC5670a0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5676d0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5706u;
import com.aliexpress.aer.login.data.repositories.InterfaceC5710y;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.domain.b */
/* loaded from: classes4.dex */
public final class C5724b implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19702a;

    /* renamed from: b */
    public final InterfaceC14000f f19703b;

    /* renamed from: c */
    public final InterfaceC14000f f19704c;

    /* renamed from: d */
    public final InterfaceC14000f f19705d;

    /* renamed from: e */
    public final InterfaceC14000f f19706e;

    /* renamed from: f */
    public final InterfaceC14000f f19707f;

    /* renamed from: g */
    public final InterfaceC14000f f19708g;

    /* renamed from: h */
    public final InterfaceC14000f f19709h;

    /* renamed from: i */
    public final InterfaceC14000f f19710i;

    /* renamed from: j */
    public final InterfaceC14000f f19711j;

    /* renamed from: k */
    public final InterfaceC14000f f19712k;

    public C5724b(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6, InterfaceC14000f interfaceC14000f7, InterfaceC14000f interfaceC14000f8, InterfaceC14000f interfaceC14000f9, InterfaceC14000f interfaceC14000f10, InterfaceC14000f interfaceC14000f11) {
        this.f19702a = interfaceC14000f;
        this.f19703b = interfaceC14000f2;
        this.f19704c = interfaceC14000f3;
        this.f19705d = interfaceC14000f4;
        this.f19706e = interfaceC14000f5;
        this.f19707f = interfaceC14000f6;
        this.f19708g = interfaceC14000f7;
        this.f19709h = interfaceC14000f8;
        this.f19710i = interfaceC14000f9;
        this.f19711j = interfaceC14000f10;
        this.f19712k = interfaceC14000f11;
    }

    /* renamed from: a */
    public static C5724b m23152a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6, InterfaceC14000f interfaceC14000f7, InterfaceC14000f interfaceC14000f8, InterfaceC14000f interfaceC14000f9, InterfaceC14000f interfaceC14000f10, InterfaceC14000f interfaceC14000f11) {
        return new C5724b(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5, interfaceC14000f6, interfaceC14000f7, interfaceC14000f8, interfaceC14000f9, interfaceC14000f10, interfaceC14000f11);
    }

    /* renamed from: c */
    public static LoginByEmailUseCase m23153c(InterfaceC5706u interfaceC5706u, InterfaceC5698o0 interfaceC5698o0, InterfaceC5762g interfaceC5762g, InterfaceC5670a0 interfaceC5670a0, InterfaceC5767l interfaceC5767l, InterfaceC5676d0 interfaceC5676d0, InterfaceC5710y interfaceC5710y, C5786a c5786a, ProcessUseCase processUseCase, SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, ExecuteOnAuthSuccess executeOnAuthSuccess) {
        return new LoginByEmailUseCase(interfaceC5706u, interfaceC5698o0, interfaceC5762g, interfaceC5670a0, interfaceC5767l, interfaceC5676d0, interfaceC5710y, c5786a, processUseCase, setupAuthorizedUserAdultInfoUseCase, executeOnAuthSuccess);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginByEmailUseCase get() {
        return m23153c((InterfaceC5706u) this.f19702a.get(), (InterfaceC5698o0) this.f19703b.get(), (InterfaceC5762g) this.f19704c.get(), (InterfaceC5670a0) this.f19705d.get(), (InterfaceC5767l) this.f19706e.get(), (InterfaceC5676d0) this.f19707f.get(), (InterfaceC5710y) this.f19708g.get(), (C5786a) this.f19709h.get(), (ProcessUseCase) this.f19710i.get(), (SetupAuthorizedUserAdultInfoUseCase) this.f19711j.get(), (ExecuteOnAuthSuccess) this.f19712k.get());
    }
}
