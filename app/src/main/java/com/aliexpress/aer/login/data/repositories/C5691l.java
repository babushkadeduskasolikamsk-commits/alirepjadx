package com.aliexpress.aer.login.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.l */
/* loaded from: classes4.dex */
public final class C5691l implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19452a;

    public C5691l(InterfaceC14000f interfaceC14000f) {
        this.f19452a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5691l m22954a(InterfaceC14000f interfaceC14000f) {
        return new C5691l(interfaceC14000f);
    }

    /* renamed from: c */
    public static EntryByPhoneLoginRepositoryImpl m22955c(InterfaceC23407a interfaceC23407a) {
        return new EntryByPhoneLoginRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntryByPhoneLoginRepositoryImpl get() {
        return m22955c((InterfaceC23407a) this.f19452a.get());
    }
}
