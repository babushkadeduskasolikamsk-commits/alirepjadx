package com.aliexpress.aer.delivery.address.data.request;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.delivery.address.data.model.Address;
import com.aliexpress.aer.delivery.address.data.request.GetAddressByIdRequest;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: com.aliexpress.aer.delivery.address.data.request.b */
/* loaded from: classes4.dex */
public final class C5368b implements InterfaceC0180a {

    /* renamed from: a */
    public final GetAddressByIdRequest.Body f18492a;

    /* renamed from: b */
    public InterfaceC14221a f18493b;

    /* renamed from: c */
    public final String f18494c;

    /* renamed from: d */
    public final String f18495d;

    /* renamed from: e */
    public final int f18496e;

    /* renamed from: f */
    public final Class f18497f;

    /* renamed from: g */
    public final Method f18498g;

    /* renamed from: h */
    public final Map f18499h;

    /* renamed from: i */
    public final String f18500i;

    public C5368b(GetAddressByIdRequest.Body body, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f18492a = body;
        this.f18493b = interfaceC14221a;
        this.f18494c = "maps/v1/address/app/address-by-id";
        this.f18495d = "bl/maps/v1/address/app/address-by-id";
        this.f18497f = Address.class;
        this.f18498g = Method.POST;
        this.f18499h = MapsKt.emptyMap();
        this.f18500i = "maps/v1/address/app/address-by-id";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public GetAddressByIdRequest.Body getBody() {
        return this.f18492a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f18496e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f18493b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f18499h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f18500i;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f18498g;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f18497f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f18495d;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f18493b = interfaceC14221a;
    }

    public /* synthetic */ C5368b(GetAddressByIdRequest.Body body, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(body, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
