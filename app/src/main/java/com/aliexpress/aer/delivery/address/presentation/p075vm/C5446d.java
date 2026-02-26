package com.aliexpress.aer.delivery.address.presentation.p075vm;

import com.aliexpress.aer.delivery.address.domain.C5388h;
import com.aliexpress.aer.delivery.address.domain.model.Address;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.aliexpress.aer.delivery.address.presentation.model.ConvertersKt;
import com.aliexpress.aer.delivery.address.presentation.p075vm.InterfaceC5445c;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p710wi.C22759a;
import p710wi.C22761c;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.d */
/* loaded from: classes4.dex */
public final class C5446d {

    /* renamed from: a */
    public final InterfaceC18369w0 f18706a;

    /* renamed from: b */
    public final InterfaceC18308h1 f18707b;

    public C5446d() {
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(null);
        this.f18706a = interfaceC18369w0M58842a;
        this.f18707b = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
    }

    /* renamed from: a */
    public final void m22034a() {
        this.f18706a.setValue(new C5455m(InterfaceC5445c.a.f18704a));
    }

    /* renamed from: b */
    public final InterfaceC18308h1 m22035b() {
        return this.f18707b;
    }

    /* renamed from: c */
    public final void m22036c(Long l11, Address address) {
        Intrinsics.checkNotNullParameter(address, "address");
        this.f18706a.setValue(new C5455m(new InterfaceC5445c.b(new C22759a(ConvertersKt.createSuggestScreenParams(l11, address)).m72414a())));
    }

    /* renamed from: d */
    public final void m22037d(Long l11, Address address) {
        Intrinsics.checkNotNullParameter(address, "address");
        C5388h c5388h = new C5388h();
        this.f18706a.setValue(new C5455m(new InterfaceC5445c.b(new C22761c(ConvertersKt.createInternationalAddressScreenParams(c5388h, l11, address), AddressConverterKt.toInternationalAddressScreenQueryParams(address, c5388h)).m72414a())));
    }

    /* renamed from: e */
    public final void m22038e() {
        this.f18706a.setValue(new C5455m(new InterfaceC5445c.b("https://business.aliexpress.ru/legal-docs/article/aer_ru_confidentiality_agreement")));
    }

    /* renamed from: f */
    public final void m22039f() {
        this.f18706a.setValue(new C5455m(new InterfaceC5445c.b("https://business.aliexpress.ru/legal-docs/article/aer_ru_membership_agreement")));
    }
}
