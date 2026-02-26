package com.aliexpress.aer.login.tools.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.h */
/* loaded from: classes4.dex */
public final class C5763h implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19800a;

    public C5763h(InterfaceC14000f interfaceC14000f) {
        this.f19800a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5763h m23249a(InterfaceC14000f interfaceC14000f) {
        return new C5763h(interfaceC14000f);
    }

    /* renamed from: c */
    public static ProcessRepositoryImpl m23250c(InterfaceC23407a interfaceC23407a) {
        return new ProcessRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProcessRepositoryImpl get() {
        return m23250c((InterfaceC23407a) this.f19800a.get());
    }
}
