package com.aliexpress.aer.login.tools.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.m */
/* loaded from: classes4.dex */
public final class C5768m implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19810a;

    public C5768m(InterfaceC14000f interfaceC14000f) {
        this.f19810a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5768m m23258a(InterfaceC14000f interfaceC14000f) {
        return new C5768m(interfaceC14000f);
    }

    /* renamed from: c */
    public static VerificationByPhoneInitRepositoryImpl m23259c(InterfaceC23407a interfaceC23407a) {
        return new VerificationByPhoneInitRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public VerificationByPhoneInitRepositoryImpl get() {
        return m23259c((InterfaceC23407a) this.f19810a.get());
    }
}
