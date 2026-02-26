package cn;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.reviews.product.data.plain.request.DetailizationBody;
import com.aliexpress.aer.reviews.product.data.pojo.DetailizationResult;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: cn.e */
/* loaded from: classes4.dex */
public final class C3723e implements InterfaceC0180a {

    /* renamed from: a */
    public final DetailizationBody f12677a;

    /* renamed from: b */
    public InterfaceC14221a f12678b;

    /* renamed from: c */
    public final String f12679c;

    /* renamed from: d */
    public final int f12680d;

    /* renamed from: e */
    public final Class f12681e;

    /* renamed from: f */
    public final Method f12682f;

    /* renamed from: g */
    public final Map f12683g;

    /* renamed from: h */
    public final String f12684h;

    public C3723e(DetailizationBody body, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f12677a = body;
        this.f12678b = interfaceC14221a;
        this.f12679c = "review/v1/mobile/create-review-detailization";
        this.f12681e = DetailizationResult.class;
        this.f12682f = Method.POST;
        this.f12683g = MapsKt.emptyMap();
        this.f12684h = "v1/mobile/create-review-detailization";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DetailizationBody getBody() {
        return this.f12677a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f12680d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f12678b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f12683g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f12684h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f12682f;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f12681e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f12679c;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f12678b = interfaceC14221a;
    }

    public /* synthetic */ C3723e(DetailizationBody detailizationBody, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(detailizationBody, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
