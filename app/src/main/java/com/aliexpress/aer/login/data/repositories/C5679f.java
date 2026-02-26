package com.aliexpress.aer.login.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.data.repositories.f */
/* loaded from: classes4.dex */
public final class C5679f implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19403a;

    public C5679f(InterfaceC14000f interfaceC14000f) {
        this.f19403a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5679f m22918a(InterfaceC14000f interfaceC14000f) {
        return new C5679f(interfaceC14000f);
    }

    /* renamed from: c */
    public static EntryByPhoneBindSuggestedAccountRepositoryImpl m22919c(InterfaceC23407a interfaceC23407a) {
        return new EntryByPhoneBindSuggestedAccountRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public EntryByPhoneBindSuggestedAccountRepositoryImpl get() {
        return m22919c((InterfaceC23407a) this.f19403a.get());
    }
}
