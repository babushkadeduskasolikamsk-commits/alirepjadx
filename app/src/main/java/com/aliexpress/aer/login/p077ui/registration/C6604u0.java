package com.aliexpress.aer.login.p077ui.registration;

import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.registration.u0 */
/* loaded from: classes4.dex */
public final class C6604u0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f21305a;

    /* renamed from: b */
    public final InterfaceC14000f f21306b;

    /* renamed from: c */
    public final InterfaceC14000f f21307c;

    /* renamed from: d */
    public final InterfaceC14000f f21308d;

    /* renamed from: e */
    public final InterfaceC14000f f21309e;

    /* renamed from: f */
    public final InterfaceC14000f f21310f;

    public C6604u0(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        this.f21305a = interfaceC14000f;
        this.f21306b = interfaceC14000f2;
        this.f21307c = interfaceC14000f3;
        this.f21308d = interfaceC14000f4;
        this.f21309e = interfaceC14000f5;
        this.f21310f = interfaceC14000f6;
    }

    /* renamed from: a */
    public static C6604u0 m25623a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        return new C6604u0(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5, interfaceC14000f6);
    }

    /* renamed from: c */
    public static RegistrationByPhoneFreshViewModel m25624c(InterfaceC5757b interfaceC5757b, InterfaceC5759d interfaceC5759d, InterfaceC5688j0 interfaceC5688j0, InterfaceC5703r interfaceC5703r, PhoneInitUseCase phoneInitUseCase, RegistrationByPhoneViewModel.InterfaceC6547a interfaceC6547a) {
        return new RegistrationByPhoneFreshViewModel(interfaceC5757b, interfaceC5759d, interfaceC5688j0, interfaceC5703r, phoneInitUseCase, interfaceC6547a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RegistrationByPhoneFreshViewModel get() {
        return m25624c((InterfaceC5757b) this.f21305a.get(), (InterfaceC5759d) this.f21306b.get(), (InterfaceC5688j0) this.f21307c.get(), (InterfaceC5703r) this.f21308d.get(), (PhoneInitUseCase) this.f21309e.get(), (RegistrationByPhoneViewModel.InterfaceC6547a) this.f21310f.get());
    }
}
