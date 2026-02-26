package com.aliexpress.aer.login.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.i0 */
/* loaded from: classes4.dex */
public final class C5686i0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19435a;

    public C5686i0(InterfaceC14000f interfaceC14000f) {
        this.f19435a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5686i0 m22938a(InterfaceC14000f interfaceC14000f) {
        return new C5686i0(interfaceC14000f);
    }

    /* renamed from: c */
    public static SnsBindRepositoryImpl m22939c(InterfaceC23407a interfaceC23407a) {
        return new SnsBindRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SnsBindRepositoryImpl get() {
        return m22939c((InterfaceC23407a) this.f19435a.get());
    }
}
