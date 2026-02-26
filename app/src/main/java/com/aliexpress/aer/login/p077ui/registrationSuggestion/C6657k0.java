package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import com.aliexpress.aer.login.data.repositories.InterfaceC5694m0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.domain.RegisterPhoneUseCase;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionFreshViewModel;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.k0 */
/* loaded from: classes4.dex */
public final class C6657k0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f21397a;

    /* renamed from: b */
    public final InterfaceC14000f f21398b;

    /* renamed from: c */
    public final InterfaceC14000f f21399c;

    /* renamed from: d */
    public final InterfaceC14000f f21400d;

    /* renamed from: e */
    public final InterfaceC14000f f21401e;

    /* renamed from: f */
    public final InterfaceC14000f f21402f;

    public C6657k0(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        this.f21397a = interfaceC14000f;
        this.f21398b = interfaceC14000f2;
        this.f21399c = interfaceC14000f3;
        this.f21400d = interfaceC14000f4;
        this.f21401e = interfaceC14000f5;
        this.f21402f = interfaceC14000f6;
    }

    /* renamed from: a */
    public static C6657k0 m25745a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6) {
        return new C6657k0(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5, interfaceC14000f6);
    }

    /* renamed from: c */
    public static RegistrationSuggestionViewModel m25746c(InterfaceC5694m0 interfaceC5694m0, InterfaceC5703r interfaceC5703r, ProcessUseCase processUseCase, RegisterPhoneUseCase registerPhoneUseCase, C5786a c5786a, RegistrationSuggestionFreshViewModel.InterfaceC6631a interfaceC6631a) {
        return new RegistrationSuggestionViewModel(interfaceC5694m0, interfaceC5703r, processUseCase, registerPhoneUseCase, c5786a, interfaceC6631a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RegistrationSuggestionViewModel get() {
        return m25746c((InterfaceC5694m0) this.f21397a.get(), (InterfaceC5703r) this.f21398b.get(), (ProcessUseCase) this.f21399c.get(), (RegisterPhoneUseCase) this.f21400d.get(), (C5786a) this.f21401e.get(), (RegistrationSuggestionFreshViewModel.InterfaceC6631a) this.f21402f.get());
    }
}
