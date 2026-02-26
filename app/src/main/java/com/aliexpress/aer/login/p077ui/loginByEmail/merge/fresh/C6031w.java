package com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh;

import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.login.data.repositories.InterfaceC5684h0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.LoginBySnsUseCase;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5997d;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.w */
/* loaded from: classes4.dex */
public final class C6031w implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f20373a;

    /* renamed from: b */
    public final InterfaceC14000f f20374b;

    /* renamed from: c */
    public final InterfaceC14000f f20375c;

    /* renamed from: d */
    public final InterfaceC14000f f20376d;

    /* renamed from: e */
    public final InterfaceC14000f f20377e;

    /* renamed from: f */
    public final InterfaceC14000f f20378f;

    /* renamed from: g */
    public final InterfaceC14000f f20379g;

    /* renamed from: h */
    public final InterfaceC14000f f20380h;

    /* renamed from: i */
    public final InterfaceC14000f f20381i;

    /* renamed from: j */
    public final InterfaceC14000f f20382j;

    /* renamed from: k */
    public final InterfaceC14000f f20383k;

    /* renamed from: l */
    public final InterfaceC14000f f20384l;

    public C6031w(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6, InterfaceC14000f interfaceC14000f7, InterfaceC14000f interfaceC14000f8, InterfaceC14000f interfaceC14000f9, InterfaceC14000f interfaceC14000f10, InterfaceC14000f interfaceC14000f11, InterfaceC14000f interfaceC14000f12) {
        this.f20373a = interfaceC14000f;
        this.f20374b = interfaceC14000f2;
        this.f20375c = interfaceC14000f3;
        this.f20376d = interfaceC14000f4;
        this.f20377e = interfaceC14000f5;
        this.f20378f = interfaceC14000f6;
        this.f20379g = interfaceC14000f7;
        this.f20380h = interfaceC14000f8;
        this.f20381i = interfaceC14000f9;
        this.f20382j = interfaceC14000f10;
        this.f20383k = interfaceC14000f11;
        this.f20384l = interfaceC14000f12;
    }

    /* renamed from: a */
    public static C6031w m24166a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6, InterfaceC14000f interfaceC14000f7, InterfaceC14000f interfaceC14000f8, InterfaceC14000f interfaceC14000f9, InterfaceC14000f interfaceC14000f10, InterfaceC14000f interfaceC14000f11, InterfaceC14000f interfaceC14000f12) {
        return new C6031w(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5, interfaceC14000f6, interfaceC14000f7, interfaceC14000f8, interfaceC14000f9, interfaceC14000f10, interfaceC14000f11, interfaceC14000f12);
    }

    /* renamed from: c */
    public static MergeSocialFreshViewModel m24167c(InterfaceC5703r interfaceC5703r, InterfaceC5684h0 interfaceC5684h0, InterfaceC5688j0 interfaceC5688j0, LoginBySnsUseCase loginBySnsUseCase, LoginByEmailUseCase loginByEmailUseCase, C5786a c5786a, PhoneInitUseCase phoneInitUseCase, ProcessUseCase processUseCase, InterfaceC5698o0 interfaceC5698o0, SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, ExecuteOnAuthSuccess executeOnAuthSuccess, InterfaceC5997d interfaceC5997d) {
        return new MergeSocialFreshViewModel(interfaceC5703r, interfaceC5684h0, interfaceC5688j0, loginBySnsUseCase, loginByEmailUseCase, c5786a, phoneInitUseCase, processUseCase, interfaceC5698o0, setupAuthorizedUserAdultInfoUseCase, executeOnAuthSuccess, interfaceC5997d);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public MergeSocialFreshViewModel get() {
        return m24167c((InterfaceC5703r) this.f20373a.get(), (InterfaceC5684h0) this.f20374b.get(), (InterfaceC5688j0) this.f20375c.get(), (LoginBySnsUseCase) this.f20376d.get(), (LoginByEmailUseCase) this.f20377e.get(), (C5786a) this.f20378f.get(), (PhoneInitUseCase) this.f20379g.get(), (ProcessUseCase) this.f20380h.get(), (InterfaceC5698o0) this.f20381i.get(), (SetupAuthorizedUserAdultInfoUseCase) this.f20382j.get(), (ExecuteOnAuthSuccess) this.f20383k.get(), (InterfaceC5997d) this.f20384l.get());
    }
}
