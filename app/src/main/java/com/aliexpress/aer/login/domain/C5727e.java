package com.aliexpress.aer.login.domain;

import com.aliexpress.aer.login.data.repositories.InterfaceC5670a0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5676d0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5694m0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5710y;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5762g;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5767l;
import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.aliexpress.aer.login.domain.e */
/* loaded from: classes4.dex */
public final class C5727e implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19714a;

    /* renamed from: b */
    public final InterfaceC14000f f19715b;

    /* renamed from: c */
    public final InterfaceC14000f f19716c;

    /* renamed from: d */
    public final InterfaceC14000f f19717d;

    /* renamed from: e */
    public final InterfaceC14000f f19718e;

    /* renamed from: f */
    public final InterfaceC14000f f19719f;

    /* renamed from: g */
    public final InterfaceC14000f f19720g;

    public C5727e(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6, InterfaceC14000f interfaceC14000f7) {
        this.f19714a = interfaceC14000f;
        this.f19715b = interfaceC14000f2;
        this.f19716c = interfaceC14000f3;
        this.f19717d = interfaceC14000f4;
        this.f19718e = interfaceC14000f5;
        this.f19719f = interfaceC14000f6;
        this.f19720g = interfaceC14000f7;
    }

    /* renamed from: a */
    public static C5727e m23155a(InterfaceC14000f interfaceC14000f, InterfaceC14000f interfaceC14000f2, InterfaceC14000f interfaceC14000f3, InterfaceC14000f interfaceC14000f4, InterfaceC14000f interfaceC14000f5, InterfaceC14000f interfaceC14000f6, InterfaceC14000f interfaceC14000f7) {
        return new C5727e(interfaceC14000f, interfaceC14000f2, interfaceC14000f3, interfaceC14000f4, interfaceC14000f5, interfaceC14000f6, interfaceC14000f7);
    }

    /* renamed from: c */
    public static LoginBySnsUseCase m23156c(InterfaceC5710y interfaceC5710y, InterfaceC5762g interfaceC5762g, InterfaceC5670a0 interfaceC5670a0, InterfaceC5767l interfaceC5767l, InterfaceC5676d0 interfaceC5676d0, InterfaceC5694m0 interfaceC5694m0, ProcessUseCase processUseCase) {
        return new LoginBySnsUseCase(interfaceC5710y, interfaceC5762g, interfaceC5670a0, interfaceC5767l, interfaceC5676d0, interfaceC5694m0, processUseCase);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginBySnsUseCase get() {
        return m23156c((InterfaceC5710y) this.f19714a.get(), (InterfaceC5762g) this.f19715b.get(), (InterfaceC5670a0) this.f19716c.get(), (InterfaceC5767l) this.f19717d.get(), (InterfaceC5676d0) this.f19718e.get(), (InterfaceC5694m0) this.f19719f.get(), (ProcessUseCase) this.f19720g.get());
    }
}
