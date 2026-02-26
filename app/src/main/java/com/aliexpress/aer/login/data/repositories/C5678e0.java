package com.aliexpress.aer.login.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.e0 */
/* loaded from: classes4.dex */
public final class C5678e0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19402a;

    public C5678e0(InterfaceC14000f interfaceC14000f) {
        this.f19402a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5678e0 m22915a(InterfaceC14000f interfaceC14000f) {
        return new C5678e0(interfaceC14000f);
    }

    /* renamed from: c */
    public static PhoneBindRepositoryImpl m22916c(InterfaceC23407a interfaceC23407a) {
        return new PhoneBindRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhoneBindRepositoryImpl get() {
        return m22916c((InterfaceC23407a) this.f19402a.get());
    }
}
