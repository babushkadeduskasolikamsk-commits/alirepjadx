package com.aliexpress.aer.login.p077ui.registration;

import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.registration.n1 */
/* loaded from: classes4.dex */
public final class C6590n1 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f21288a;

    /* renamed from: b */
    public final InterfaceC14000f f21289b;

    /* renamed from: c */
    public final InterfaceC14000f f21290c;

    /* renamed from: d */
    public final InterfaceC14000f f21291d;

    /* renamed from: e */
    public final InterfaceC14000f f21292e;

    /* renamed from: f */
    public final InterfaceC14000f f21293f;

    public C6590n1(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        this.f21288a = interfaceC14000f;
        this.f21289b = interfaceC14000f2;
        this.f21290c = interfaceC14000f3;
        this.f21291d = interfaceC14000f4;
        this.f21292e = interfaceC14000f5;
        this.f21293f = interfaceC14000f6;
    }

    /* renamed from: a */
    public static C6590n1 m25620a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        return new C6590n1(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5, interfaceC14000f6);
    }

    /* renamed from: c */
    public static RegistrationByPhoneViewModel m25621c(InterfaceC5757b interfaceC5757b, InterfaceC5759d interfaceC5759d, InterfaceC5688j0 interfaceC5688j0, InterfaceC5703r interfaceC5703r, PhoneInitUseCase phoneInitUseCase, RegistrationByPhoneViewModel.InterfaceC6547a interfaceC6547a) {
        return new RegistrationByPhoneViewModel(interfaceC5757b, interfaceC5759d, interfaceC5688j0, interfaceC5703r, phoneInitUseCase, interfaceC6547a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RegistrationByPhoneViewModel get() {
        return m25621c((InterfaceC5757b) this.f21288a.get(), (InterfaceC5759d) this.f21289b.get(), (InterfaceC5688j0) this.f21290c.get(), (InterfaceC5703r) this.f21291d.get(), (PhoneInitUseCase) this.f21292e.get(), (RegistrationByPhoneViewModel.InterfaceC6547a) this.f21293f.get());
    }
}
