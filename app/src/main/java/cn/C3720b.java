package cn;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.reviews.product.data.plain.request.CreateReviewRequestBody;
import com.aliexpress.aer.reviews.product.data.pojo.PublishReviewResult;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: cn.b */
/* loaded from: classes4.dex */
public final class C3720b implements InterfaceC0180a {

    /* renamed from: a */
    public final CreateReviewRequestBody f12665a;

    /* renamed from: b */
    public InterfaceC14221a f12666b;

    /* renamed from: c */
    public final String f12667c;

    /* renamed from: d */
    public final int f12668d;

    /* renamed from: e */
    public final Class f12669e;

    /* renamed from: f */
    public final Method f12670f;

    /* renamed from: g */
    public final Map f12671g;

    /* renamed from: h */
    public final String f12672h;

    public C3720b(CreateReviewRequestBody body, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f12665a = body;
        this.f12666b = interfaceC14221a;
        this.f12667c = "review/v1/mobile/create-review";
        this.f12669e = PublishReviewResult.class;
        this.f12670f = Method.POST;
        this.f12671g = MapsKt.emptyMap();
        this.f12672h = "v1/mobile/create-review";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreateReviewRequestBody getBody() {
        return this.f12665a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f12668d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f12666b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f12671g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f12672h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f12670f;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f12669e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f12667c;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f12666b = interfaceC14221a;
    }

    public /* synthetic */ C3720b(CreateReviewRequestBody createReviewRequestBody, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(createReviewRequestBody, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
