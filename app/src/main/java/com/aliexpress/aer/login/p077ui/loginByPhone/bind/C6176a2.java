package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.domain.C5723a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.a2 */
/* loaded from: classes4.dex */
public final class C6176a2 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f20665a;

    /* renamed from: b */
    public final InterfaceC14000f f20666b;

    /* renamed from: c */
    public final InterfaceC14000f f20667c;

    public C6176a2(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3) {
        this.f20665a = interfaceC14000f;
        this.f20666b = interfaceC14000f2;
        this.f20667c = interfaceC14000f3;
    }

    /* renamed from: a */
    public static C6176a2 m24619a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3) {
        return new C6176a2(interfaceC14000f, interfaceC14000f2, interfaceC14000f3);
    }

    /* renamed from: c */
    public static BindPhoneWithSnsFreshViewModel m24620c(InterfaceC5688j0 interfaceC5688j0, C5723a c5723a, InterfaceC6175a1 interfaceC6175a1) {
        return new BindPhoneWithSnsFreshViewModel(interfaceC5688j0, c5723a, interfaceC6175a1);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BindPhoneWithSnsFreshViewModel get() {
        return m24620c((InterfaceC5688j0) this.f20665a.get(), (C5723a) this.f20666b.get(), (InterfaceC6175a1) this.f20667c.get());
    }
}
