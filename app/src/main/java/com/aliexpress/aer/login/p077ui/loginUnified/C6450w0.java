package com.aliexpress.aer.login.p077ui.loginUnified;

import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.loginUnified.w0 */
/* loaded from: classes4.dex */
public final class C6450w0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f21062a;

    /* renamed from: b */
    public final InterfaceC14000f f21063b;

    /* renamed from: c */
    public final InterfaceC14000f f21064c;

    /* renamed from: d */
    public final InterfaceC14000f f21065d;

    /* renamed from: e */
    public final InterfaceC14000f f21066e;

    /* renamed from: f */
    public final InterfaceC14000f f21067f;

    public C6450w0(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        this.f21062a = interfaceC14000f;
        this.f21063b = interfaceC14000f2;
        this.f21064c = interfaceC14000f3;
        this.f21065d = interfaceC14000f4;
        this.f21066e = interfaceC14000f5;
        this.f21067f = interfaceC14000f6;
    }

    /* renamed from: a */
    public static C6450w0 m25203a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        return new C6450w0(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5, interfaceC14000f6);
    }

    /* renamed from: c */
    public static LoginUnifiedViewModel m25204c(InterfaceC5757b interfaceC5757b, InterfaceC5759d interfaceC5759d, PhoneInitUseCase phoneInitUseCase, InterfaceC5688j0 interfaceC5688j0, InterfaceC5703r interfaceC5703r, LoginUnifiedViewModel.InterfaceC6366a interfaceC6366a) {
        return new LoginUnifiedViewModel(interfaceC5757b, interfaceC5759d, phoneInitUseCase, interfaceC5688j0, interfaceC5703r, interfaceC6366a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginUnifiedViewModel get() {
        return m25204c((InterfaceC5757b) this.f21062a.get(), (InterfaceC5759d) this.f21063b.get(), (PhoneInitUseCase) this.f21064c.get(), (InterfaceC5688j0) this.f21065d.get(), (InterfaceC5703r) this.f21066e.get(), (LoginUnifiedViewModel.InterfaceC6366a) this.f21067f.get());
    }
}
