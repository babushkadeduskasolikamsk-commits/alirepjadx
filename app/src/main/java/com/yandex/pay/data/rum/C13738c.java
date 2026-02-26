package com.yandex.pay.data.rum;

import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;
import q70.InterfaceC20393a;

/* renamed from: com.yandex.pay.data.rum.c */
/* loaded from: classes4.dex */
public final class C13738c implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f40986a;

    public C13738c(InterfaceC15348a interfaceC15348a) {
        this.f40986a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C13738c m48860a(InterfaceC15348a interfaceC15348a) {
        return new C13738c(interfaceC15348a);
    }

    /* renamed from: c */
    public static RumReporterImpl m48861c(InterfaceC20393a interfaceC20393a) {
        return new RumReporterImpl(interfaceC20393a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RumReporterImpl get() {
        return m48861c((InterfaceC20393a) this.f40986a.get());
    }
}
