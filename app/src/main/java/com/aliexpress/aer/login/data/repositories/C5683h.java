package com.aliexpress.aer.login.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.h */
/* loaded from: classes4.dex */
public final class C5683h implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19420a;

    public C5683h(InterfaceC14000f interfaceC14000f) {
        this.f19420a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5683h m22927a(InterfaceC14000f interfaceC14000f) {
        return new C5683h(interfaceC14000f);
    }

    /* renamed from: c */
    public static EntryByPhoneGetSuggestedAccountRepositoryImpl m22928c(InterfaceC23407a interfaceC23407a) {
        return new EntryByPhoneGetSuggestedAccountRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntryByPhoneGetSuggestedAccountRepositoryImpl get() {
        return m22928c((InterfaceC23407a) this.f19420a.get());
    }
}
