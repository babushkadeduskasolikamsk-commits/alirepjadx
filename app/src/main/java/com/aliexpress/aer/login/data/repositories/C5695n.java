package com.aliexpress.aer.login.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.n */
/* loaded from: classes4.dex */
public final class C5695n implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19469a;

    public C5695n(InterfaceC14000f interfaceC14000f) {
        this.f19469a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5695n m22969a(InterfaceC14000f interfaceC14000f) {
        return new C5695n(interfaceC14000f);
    }

    /* renamed from: c */
    public static EntryByPhoneRegisterRepositoryImpl m22970c(InterfaceC23407a interfaceC23407a) {
        return new EntryByPhoneRegisterRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntryByPhoneRegisterRepositoryImpl get() {
        return m22970c((InterfaceC23407a) this.f19469a.get());
    }
}
