package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;

/* renamed from: io.appmetrica.analytics.impl.Vi */
/* loaded from: classes6.dex */
public final class C16015Vi implements InterfaceC15720Ja {

    /* renamed from: a */
    public final /* synthetic */ ECommerceEvent f46985a;

    public C16015Vi(ECommerceEvent eCommerceEvent) {
        this.f46985a = eCommerceEvent;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15720Ja
    /* renamed from: a */
    public final void mo53923a(InterfaceC15744Ka interfaceC15744Ka) {
        interfaceC15744Ka.reportECommerce(this.f46985a);
    }
}
