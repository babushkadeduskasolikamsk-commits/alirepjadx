package com.aliexpress.aer.delivery.address.data.request;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.delivery.address.data.model.CreatePartialAddressLightResponse;
import com.aliexpress.aer.delivery.address.data.request.CreatePartialAddressLightRequest;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: com.aliexpress.aer.delivery.address.data.request.a */
/* loaded from: classes4.dex */
public final class C5367a implements InterfaceC0180a {

    /* renamed from: i */
    public static final a f18483i = new a(null);

    /* renamed from: a */
    public final CreatePartialAddressLightRequest.Body f18484a;

    /* renamed from: b */
    public final String f18485b;

    /* renamed from: c */
    public final int f18486c;

    /* renamed from: d */
    public final Class f18487d;

    /* renamed from: e */
    public final Method f18488e;

    /* renamed from: f */
    public final Map f18489f;

    /* renamed from: g */
    public final String f18490g;

    /* renamed from: h */
    public InterfaceC14221a f18491h;

    /* renamed from: com.aliexpress.aer.delivery.address.data.request.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C5367a(CreatePartialAddressLightRequest.Body body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f18484a = body;
        this.f18485b = "bl/maps/v1/address/create-address-light";
        this.f18487d = CreatePartialAddressLightResponse.class;
        this.f18488e = Method.POST;
        this.f18489f = MapsKt.emptyMap();
        this.f18490g = "CreatePartialAddressLight";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreatePartialAddressLightRequest.Body getBody() {
        return this.f18484a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f18486c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f18491h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f18489f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f18490g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f18488e;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f18487d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f18485b;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f18491h = interfaceC14221a;
    }
}
