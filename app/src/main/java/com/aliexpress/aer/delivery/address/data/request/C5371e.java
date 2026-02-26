package com.aliexpress.aer.delivery.address.data.request;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.delivery.address.data.model.GetByPostalCodeResponse;
import com.aliexpress.aer.delivery.address.data.request.GetByPostalCodeRequest;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: com.aliexpress.aer.delivery.address.data.request.e */
/* loaded from: classes4.dex */
public final class C5371e implements InterfaceC0180a {

    /* renamed from: i */
    public static final a f18519i = new a(null);

    /* renamed from: a */
    public final GetByPostalCodeRequest.Body f18520a;

    /* renamed from: b */
    public final String f18521b;

    /* renamed from: c */
    public final int f18522c;

    /* renamed from: d */
    public final Class f18523d;

    /* renamed from: e */
    public final Method f18524e;

    /* renamed from: f */
    public final Map f18525f;

    /* renamed from: g */
    public final String f18526g;

    /* renamed from: h */
    public InterfaceC14221a f18527h;

    /* renamed from: com.aliexpress.aer.delivery.address.data.request.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C5371e(GetByPostalCodeRequest.Body body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f18520a = body;
        this.f18521b = "bl/maps/v1/address/app/geo-by-postal-code";
        this.f18523d = GetByPostalCodeResponse.class;
        this.f18524e = Method.POST;
        this.f18525f = MapsKt.emptyMap();
        this.f18526g = "GetByPostalCode";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public GetByPostalCodeRequest.Body getBody() {
        return this.f18520a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f18522c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f18527h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f18525f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f18526g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f18524e;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f18523d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f18521b;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f18527h = interfaceC14221a;
    }
}
