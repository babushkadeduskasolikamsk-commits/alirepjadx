package com.aliexpress.aer.login.p077ui.loginByPhone.again;

import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.again.z */
/* loaded from: classes4.dex */
public final class C6142z implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f20526a;

    /* renamed from: b */
    public final InterfaceC14000f f20527b;

    /* renamed from: c */
    public final InterfaceC14000f f20528c;

    /* renamed from: d */
    public final InterfaceC14000f f20529d;

    public C6142z(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4) {
        this.f20526a = interfaceC14000f;
        this.f20527b = interfaceC14000f2;
        this.f20528c = interfaceC14000f3;
        this.f20529d = interfaceC14000f4;
    }

    /* renamed from: a */
    public static C6142z m24346a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4) {
        return new C6142z(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4);
    }

    /* renamed from: c */
    public static LoginByPhoneAgainFreshViewModel m24347c(PhoneInitUseCase phoneInitUseCase, InterfaceC6108a interfaceC6108a, InterfaceC5757b interfaceC5757b, InterfaceC5703r interfaceC5703r) {
        return new LoginByPhoneAgainFreshViewModel(phoneInitUseCase, interfaceC6108a, interfaceC5757b, interfaceC5703r);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginByPhoneAgainFreshViewModel get() {
        return m24347c((PhoneInitUseCase) this.f20526a.get(), (InterfaceC6108a) this.f20527b.get(), (InterfaceC5757b) this.f20528c.get(), (InterfaceC5703r) this.f20529d.get());
    }
}
