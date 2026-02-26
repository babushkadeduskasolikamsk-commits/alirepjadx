package com.aliexpress.aer.login.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.d */
/* loaded from: classes4.dex */
public final class C5675d implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19388a;

    public C5675d(InterfaceC14000f interfaceC14000f) {
        this.f19388a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5675d m22905a(InterfaceC14000f interfaceC14000f) {
        return new C5675d(interfaceC14000f);
    }

    /* renamed from: c */
    public static BindPhoneRepositoryImpl m22906c(InterfaceC23407a interfaceC23407a) {
        return new BindPhoneRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BindPhoneRepositoryImpl get() {
        return m22906c((InterfaceC23407a) this.f19388a.get());
    }
}
