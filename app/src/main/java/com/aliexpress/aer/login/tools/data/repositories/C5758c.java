package com.aliexpress.aer.login.tools.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.c */
/* loaded from: classes4.dex */
public final class C5758c implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19783a;

    public C5758c(InterfaceC14000f interfaceC14000f) {
        this.f19783a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5758c m23239a(InterfaceC14000f interfaceC14000f) {
        return new C5758c(interfaceC14000f);
    }

    /* renamed from: c */
    public static GetPhoneMasksRepositoryImpl m23240c(InterfaceC23407a interfaceC23407a) {
        return new GetPhoneMasksRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public GetPhoneMasksRepositoryImpl get() {
        return m23240c((InterfaceC23407a) this.f19783a.get());
    }
}
