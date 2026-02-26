package com.aliexpress.aer.login.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.p */
/* loaded from: classes4.dex */
public final class C5699p implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19488a;

    public C5699p(InterfaceC14000f interfaceC14000f) {
        this.f19488a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5699p m22989a(InterfaceC14000f interfaceC14000f) {
        return new C5699p(interfaceC14000f);
    }

    /* renamed from: c */
    public static EntryByPhoneVerifyRepositoryImpl m22990c(InterfaceC23407a interfaceC23407a) {
        return new EntryByPhoneVerifyRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntryByPhoneVerifyRepositoryImpl get() {
        return m22990c((InterfaceC23407a) this.f19488a.get());
    }
}
