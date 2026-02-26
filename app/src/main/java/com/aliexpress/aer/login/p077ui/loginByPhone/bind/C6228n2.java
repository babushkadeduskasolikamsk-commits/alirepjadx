package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.domain.BindPhoneUseCase;
import com.aliexpress.aer.login.domain.C5723a;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.n2 */
/* loaded from: classes4.dex */
public final class C6228n2 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f20719a;

    /* renamed from: b */
    public final InterfaceC14000f f20720b;

    /* renamed from: c */
    public final InterfaceC14000f f20721c;

    /* renamed from: d */
    public final InterfaceC14000f f20722d;

    public C6228n2(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4) {
        this.f20719a = interfaceC14000f;
        this.f20720b = interfaceC14000f2;
        this.f20721c = interfaceC14000f3;
        this.f20722d = interfaceC14000f4;
    }

    /* renamed from: a */
    public static C6228n2 m24644a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4) {
        return new C6228n2(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4);
    }

    /* renamed from: c */
    public static BindPhoneWithSnsViewModel m24645c(InterfaceC5688j0 interfaceC5688j0, C5723a c5723a, BindPhoneUseCase bindPhoneUseCase, InterfaceC6175a1 interfaceC6175a1) {
        return new BindPhoneWithSnsViewModel(interfaceC5688j0, c5723a, bindPhoneUseCase, interfaceC6175a1);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BindPhoneWithSnsViewModel get() {
        return m24645c((InterfaceC5688j0) this.f20719a.get(), (C5723a) this.f20720b.get(), (BindPhoneUseCase) this.f20721c.get(), (InterfaceC6175a1) this.f20722d.get());
    }
}
