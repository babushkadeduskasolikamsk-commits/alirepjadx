package com.aliexpress.aer.login.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.b */
/* loaded from: classes4.dex */
public final class C5671b implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19364a;

    public C5671b(InterfaceC14000f interfaceC14000f) {
        this.f19364a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5671b m22882a(InterfaceC14000f interfaceC14000f) {
        return new C5671b(interfaceC14000f);
    }

    /* renamed from: c */
    public static ActionVerificationEmailInitRepositoryImpl m22883c(InterfaceC23407a interfaceC23407a) {
        return new ActionVerificationEmailInitRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ActionVerificationEmailInitRepositoryImpl get() {
        return m22883c((InterfaceC23407a) this.f19364a.get());
    }
}
