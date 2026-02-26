package com.aliexpress.aer.login.domain;

import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.login.data.repositories.InterfaceC5670a0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5676d0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5698o0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5710y;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.domain.n */
/* loaded from: classes4.dex */
public final class C5736n implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19735a;

    /* renamed from: b */
    public final InterfaceC14000f f19736b;

    /* renamed from: c */
    public final InterfaceC14000f f19737c;

    /* renamed from: d */
    public final InterfaceC14000f f19738d;

    /* renamed from: e */
    public final InterfaceC14000f f19739e;

    /* renamed from: f */
    public final InterfaceC14000f f19740f;

    /* renamed from: g */
    public final InterfaceC14000f f19741g;

    /* renamed from: h */
    public final InterfaceC14000f f19742h;

    /* renamed from: i */
    public final InterfaceC14000f f19743i;

    public C5736n(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6, InterfaceC14000f interfaceC14000f7, InterfaceC14000f interfaceC14000f8, InterfaceC14000f interfaceC14000f9) {
        this.f19735a = interfaceC14000f;
        this.f19736b = interfaceC14000f2;
        this.f19737c = interfaceC14000f3;
        this.f19738d = interfaceC14000f4;
        this.f19739e = interfaceC14000f5;
        this.f19740f = interfaceC14000f6;
        this.f19741g = interfaceC14000f7;
        this.f19742h = interfaceC14000f8;
        this.f19743i = interfaceC14000f9;
    }

    /* renamed from: a */
    public static C5736n m23161a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6, InterfaceC14000f interfaceC14000f7, InterfaceC14000f interfaceC14000f8, InterfaceC14000f interfaceC14000f9) {
        return new C5736n(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5, interfaceC14000f6, interfaceC14000f7, interfaceC14000f8, interfaceC14000f9);
    }

    /* renamed from: c */
    public static ProcessUseCase m23162c(C5786a c5786a, InterfaceC5698o0 interfaceC5698o0, InterfaceC5762g interfaceC5762g, InterfaceC5670a0 interfaceC5670a0, InterfaceC5710y interfaceC5710y, InterfaceC5767l interfaceC5767l, InterfaceC5676d0 interfaceC5676d0, SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, ExecuteOnAuthSuccess executeOnAuthSuccess) {
        return new ProcessUseCase(c5786a, interfaceC5698o0, interfaceC5762g, interfaceC5670a0, interfaceC5710y, interfaceC5767l, interfaceC5676d0, setupAuthorizedUserAdultInfoUseCase, executeOnAuthSuccess);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProcessUseCase get() {
        return m23162c((C5786a) this.f19735a.get(), (InterfaceC5698o0) this.f19736b.get(), (InterfaceC5762g) this.f19737c.get(), (InterfaceC5670a0) this.f19738d.get(), (InterfaceC5710y) this.f19739e.get(), (InterfaceC5767l) this.f19740f.get(), (InterfaceC5676d0) this.f19741g.get(), (SetupAuthorizedUserAdultInfoUseCase) this.f19742h.get(), (ExecuteOnAuthSuccess) this.f19743i.get());
    }
}
