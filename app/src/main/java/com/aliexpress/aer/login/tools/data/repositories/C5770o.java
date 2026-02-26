package com.aliexpress.aer.login.tools.data.repositories;

import dagger.internal.InterfaceC13997c;
import dagger.internal.InterfaceC14000f;
import p815zg.InterfaceC23407a;

/* renamed from: com.aliexpress.aer.login.tools.data.repositories.o */
/* loaded from: classes4.dex */
public final class C5770o implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC14000f f19820a;

    public C5770o(InterfaceC14000f interfaceC14000f) {
        this.f19820a = interfaceC14000f;
    }

    /* renamed from: a */
    public static C5770o m23263a(InterfaceC14000f interfaceC14000f) {
        return new C5770o(interfaceC14000f);
    }

    /* renamed from: c */
    public static VerificationResendCodeRepositoryImpl m23264c(InterfaceC23407a interfaceC23407a) {
        return new VerificationResendCodeRepositoryImpl(interfaceC23407a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public VerificationResendCodeRepositoryImpl get() {
        return m23264c((InterfaceC23407a) this.f19820a.get());
    }
}
