package com.aliexpress.aer.delivery.address.data.request;

import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.delivery.address.data.model.UpdateAddressResponse;
import com.aliexpress.aer.delivery.address.data.request.UpdateAddressRequest;
import p648ui.AbstractC22248a;

/* renamed from: com.aliexpress.aer.delivery.address.data.request.f */
/* loaded from: classes4.dex */
public final class C5372f extends AbstractC22248a {

    /* renamed from: f */
    public final UpdateAddressRequest.Body f18528f;

    /* renamed from: g */
    public final Method f18529g;

    /* renamed from: h */
    public final Class f18530h;

    public C5372f(UpdateAddressRequest.Body body) {
        super("bl/maps/v1/", "address/app/update-address");
        this.f18528f = body;
        this.f18529g = Method.POST;
        this.f18530h = UpdateAddressResponse.class;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UpdateAddressRequest.Body getBody() {
        return this.f18528f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f18529g;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f18530h;
    }
}
