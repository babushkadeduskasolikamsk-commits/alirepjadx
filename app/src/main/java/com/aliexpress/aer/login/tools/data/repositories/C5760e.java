package com.aliexpress.aer.login.tools.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.e */
/* loaded from: classes4.dex */
public final class C5760e implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19788a;

    public C5760e(InterfaceC14000f interfaceC14000f) {
        this.f19788a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5760e m23243a(InterfaceC14000f interfaceC14000f) {
        return new C5760e(interfaceC14000f);
    }

    /* renamed from: c */
    public static LoginConfigRepositoryImpl m23244c(InterfaceC23407a interfaceC23407a) {
        return new LoginConfigRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LoginConfigRepositoryImpl get() {
        return m23244c((InterfaceC23407a) this.f19788a.get());
    }
}
