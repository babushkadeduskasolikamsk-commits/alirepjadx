package com.aliexpress.aer.login.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.g0 */
/* loaded from: classes4.dex */
public final class C5682g0 implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19419a;

    public C5682g0(InterfaceC14000f interfaceC14000f) {
        this.f19419a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5682g0 m22924a(InterfaceC14000f interfaceC14000f) {
        return new C5682g0(interfaceC14000f);
    }

    /* renamed from: c */
    public static PreCheckRepositoryImpl m22925c(InterfaceC23407a interfaceC23407a) {
        return new PreCheckRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PreCheckRepositoryImpl get() {
        return m22925c((InterfaceC23407a) this.f19419a.get());
    }
}
