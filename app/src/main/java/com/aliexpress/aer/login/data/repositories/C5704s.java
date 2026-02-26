package com.aliexpress.aer.login.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.s */
/* loaded from: classes4.dex */
public final class C5704s implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19499a;

    public C5704s(InterfaceC14000f interfaceC14000f) {
        this.f19499a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5704s m22997a(InterfaceC14000f interfaceC14000f) {
        return new C5704s(interfaceC14000f);
    }

    /* renamed from: c */
    public static LayoutRepositoryImpl m22998c(InterfaceC23407a interfaceC23407a) {
        return new LayoutRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LayoutRepositoryImpl get() {
        return m22998c((InterfaceC23407a) this.f19499a.get());
    }
}
