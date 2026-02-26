package com.aliexpress.aer.delivery.address.domain;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.domain.c */
/* loaded from: classes4.dex */
public final class C5383c implements InterfaceC5390j {

    /* renamed from: a */
    public final C5388h f18565a;

    public C5383c(C5388h jvCountryManager) {
        Intrinsics.checkNotNullParameter(jvCountryManager, "jvCountryManager");
        this.f18565a = jvCountryManager;
    }

    @Override // com.aliexpress.aer.delivery.address.domain.InterfaceC5390j
    /* renamed from: a */
    public boolean mo21801a(String country) {
        Intrinsics.checkNotNullParameter(country, "country");
        return this.f18565a.m21806a(country) == null;
    }

    @Override // com.aliexpress.aer.delivery.address.domain.InterfaceC5390j
    /* renamed from: b */
    public boolean mo21802b(String country) {
        Intrinsics.checkNotNullParameter(country, "country");
        return !this.f18565a.m21808c(country);
    }
}
