package com.aliexpress.aer.delivery.address.data.request;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.delivery.address.data.model.GetByGpsResponse;
import com.aliexpress.aer.delivery.address.data.request.GetByGpsRequest;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: com.aliexpress.aer.delivery.address.data.request.d */
/* loaded from: classes4.dex */
public final class C5370d implements InterfaceC0180a {

    /* renamed from: i */
    public static final a f18510i = new a(null);

    /* renamed from: a */
    public final GetByGpsRequest.Body f18511a;

    /* renamed from: b */
    public final String f18512b;

    /* renamed from: c */
    public final int f18513c;

    /* renamed from: d */
    public final Class f18514d;

    /* renamed from: e */
    public final Method f18515e;

    /* renamed from: f */
    public final Map f18516f;

    /* renamed from: g */
    public final String f18517g;

    /* renamed from: h */
    public InterfaceC14221a f18518h;

    /* renamed from: com.aliexpress.aer.delivery.address.data.request.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C5370d(GetByGpsRequest.Body body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f18511a = body;
        this.f18512b = "bl/maps/v1/address/app/geo-by-gps";
        this.f18514d = GetByGpsResponse.class;
        this.f18515e = Method.POST;
        this.f18516f = MapsKt.emptyMap();
        this.f18517g = "GetByGps";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public GetByGpsRequest.Body getBody() {
        return this.f18511a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f18513c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f18518h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f18516f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f18517g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f18515e;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f18514d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f18512b;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f18518h = interfaceC14221a;
    }
}
