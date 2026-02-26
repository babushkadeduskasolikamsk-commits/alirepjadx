package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import com.aliexpress.aer.login.data.repositories.InterfaceC5694m0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.domain.RegisterPhoneUseCase;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionFreshViewModel;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.a0 */
/* loaded from: classes4.dex */
public final class C6637a0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f21377a;

    /* renamed from: b */
    public final InterfaceC14000f f21378b;

    /* renamed from: c */
    public final InterfaceC14000f f21379c;

    /* renamed from: d */
    public final InterfaceC14000f f21380d;

    /* renamed from: e */
    public final InterfaceC14000f f21381e;

    /* renamed from: f */
    public final InterfaceC14000f f21382f;

    public C6637a0(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        this.f21377a = interfaceC14000f;
        this.f21378b = interfaceC14000f2;
        this.f21379c = interfaceC14000f3;
        this.f21380d = interfaceC14000f4;
        this.f21381e = interfaceC14000f5;
        this.f21382f = interfaceC14000f6;
    }

    /* renamed from: a */
    public static C6637a0 m25739a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        return new C6637a0(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5, interfaceC14000f6);
    }

    /* renamed from: c */
    public static RegistrationSuggestionFreshViewModel m25740c(InterfaceC5694m0 interfaceC5694m0, InterfaceC5703r interfaceC5703r, ProcessUseCase processUseCase, RegisterPhoneUseCase registerPhoneUseCase, C5786a c5786a, RegistrationSuggestionFreshViewModel.InterfaceC6631a interfaceC6631a) {
        return new RegistrationSuggestionFreshViewModel(interfaceC5694m0, interfaceC5703r, processUseCase, registerPhoneUseCase, c5786a, interfaceC6631a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RegistrationSuggestionFreshViewModel get() {
        return m25740c((InterfaceC5694m0) this.f21377a.get(), (InterfaceC5703r) this.f21378b.get(), (ProcessUseCase) this.f21379c.get(), (RegisterPhoneUseCase) this.f21380d.get(), (C5786a) this.f21381e.get(), (RegistrationSuggestionFreshViewModel.InterfaceC6631a) this.f21382f.get());
    }
}
