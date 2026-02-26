package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import com.aliexpress.aer.login.domain.BindPhoneUseCase;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.l0 */
/* loaded from: classes4.dex */
public final class C6218l0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f20705a;

    /* renamed from: b */
    public final InterfaceC14000f f20706b;

    /* renamed from: c */
    public final InterfaceC14000f f20707c;

    /* renamed from: d */
    public final InterfaceC14000f f20708d;

    /* renamed from: e */
    public final InterfaceC14000f f20709e;

    public C6218l0(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5) {
        this.f20705a = interfaceC14000f;
        this.f20706b = interfaceC14000f2;
        this.f20707c = interfaceC14000f3;
        this.f20708d = interfaceC14000f4;
        this.f20709e = interfaceC14000f5;
    }

    /* renamed from: a */
    public static C6218l0 m24641a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5) {
        return new C6218l0(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5);
    }

    /* renamed from: c */
    public static BindPhoneWithEmailFreshViewModel m24642c(ProcessUseCase processUseCase, LoginByEmailUseCase loginByEmailUseCase, BindPhoneUseCase bindPhoneUseCase, C5786a c5786a, InterfaceC6181c interfaceC6181c) {
        return new BindPhoneWithEmailFreshViewModel(processUseCase, loginByEmailUseCase, bindPhoneUseCase, c5786a, interfaceC6181c);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BindPhoneWithEmailFreshViewModel get() {
        return m24642c((ProcessUseCase) this.f20705a.get(), (LoginByEmailUseCase) this.f20706b.get(), (BindPhoneUseCase) this.f20707c.get(), (C5786a) this.f20708d.get(), (InterfaceC6181c) this.f20709e.get());
    }
}
