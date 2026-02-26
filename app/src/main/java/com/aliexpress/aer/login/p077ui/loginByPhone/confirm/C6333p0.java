package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import com.aliexpress.aer.login.data.repositories.InterfaceC5684h0;
import com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase;
import com.aliexpress.aer.login.domain.RegisterPhoneUseCase;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import ru.mail.libverify.controls.VerificationController;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.p0 */
/* loaded from: classes4.dex */
public final class C6333p0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f20875a;

    /* renamed from: b */
    public final InterfaceC14000f f20876b;

    /* renamed from: c */
    public final InterfaceC14000f f20877c;

    /* renamed from: d */
    public final InterfaceC14000f f20878d;

    /* renamed from: e */
    public final InterfaceC14000f f20879e;

    /* renamed from: f */
    public final InterfaceC14000f f20880f;

    /* renamed from: g */
    public final InterfaceC14000f f20881g;

    public C6333p0(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6, InterfaceC14000f interfaceC14000f7) {
        this.f20875a = interfaceC14000f;
        this.f20876b = interfaceC14000f2;
        this.f20877c = interfaceC14000f3;
        this.f20878d = interfaceC14000f4;
        this.f20879e = interfaceC14000f5;
        this.f20880f = interfaceC14000f6;
        this.f20881g = interfaceC14000f7;
    }

    /* renamed from: a */
    public static C6333p0 m24915a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6, InterfaceC14000f interfaceC14000f7) {
        return new C6333p0(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5, interfaceC14000f6, interfaceC14000f7);
    }

    /* renamed from: c */
    public static LoginByPhoneConfirmFreshViewModel m24916c(PhoneVerifyLoginUseCase phoneVerifyLoginUseCase, InterfaceC5769n interfaceC5769n, InterfaceC5684h0 interfaceC5684h0, RegisterPhoneUseCase registerPhoneUseCase, InterfaceC6292b interfaceC6292b, C5786a c5786a, VerificationController verificationController) {
        return new LoginByPhoneConfirmFreshViewModel(phoneVerifyLoginUseCase, interfaceC5769n, interfaceC5684h0, registerPhoneUseCase, interfaceC6292b, c5786a, verificationController);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginByPhoneConfirmFreshViewModel get() {
        return m24916c((PhoneVerifyLoginUseCase) this.f20875a.get(), (InterfaceC5769n) this.f20876b.get(), (InterfaceC5684h0) this.f20877c.get(), (RegisterPhoneUseCase) this.f20878d.get(), (InterfaceC6292b) this.f20879e.get(), (C5786a) this.f20880f.get(), (VerificationController) this.f20881g.get());
    }
}
