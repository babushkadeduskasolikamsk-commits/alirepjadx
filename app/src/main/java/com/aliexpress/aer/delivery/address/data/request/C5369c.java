package com.aliexpress.aer.delivery.address.data.request;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.delivery.address.data.model.GeocodingResult;
import com.aliexpress.aer.delivery.address.data.request.GetAddressByLocationRequest;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: com.aliexpress.aer.delivery.address.data.request.c */
/* loaded from: classes4.dex */
public final class C5369c implements InterfaceC0180a {

    /* renamed from: a */
    public final GetAddressByLocationRequest.Body f18501a;

    /* renamed from: b */
    public InterfaceC14221a f18502b;

    /* renamed from: c */
    public final String f18503c;

    /* renamed from: d */
    public final String f18504d;

    /* renamed from: e */
    public final int f18505e;

    /* renamed from: f */
    public final Class f18506f;

    /* renamed from: g */
    public final Method f18507g;

    /* renamed from: h */
    public final Map f18508h;

    /* renamed from: i */
    public final String f18509i;

    public C5369c(GetAddressByLocationRequest.Body body, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f18501a = body;
        this.f18502b = interfaceC14221a;
        this.f18503c = "maps/v1/address/app/address-by-point";
        this.f18504d = "bl/maps/v1/address/app/address-by-point";
        this.f18506f = GeocodingResult.class;
        this.f18507g = Method.POST;
        this.f18508h = MapsKt.emptyMap();
        this.f18509i = "maps/v1/address/app/address-by-point";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public GetAddressByLocationRequest.Body getBody() {
        return this.f18501a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f18505e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f18502b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f18508h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f18509i;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f18507g;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f18506f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f18504d;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f18502b = interfaceC14221a;
    }

    public /* synthetic */ C5369c(GetAddressByLocationRequest.Body body, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(body, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
