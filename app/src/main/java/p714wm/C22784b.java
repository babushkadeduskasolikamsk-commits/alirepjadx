package p714wm;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.reviews.delivery.data.pojo.CreateDeliveryReviewResponse;
import com.aliexpress.aer.reviews.delivery.data.request.CreateDeliveryReviewRequestBody;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: wm.b */
/* loaded from: classes4.dex */
public final class C22784b implements InterfaceC0180a {

    /* renamed from: a */
    public final CreateDeliveryReviewRequestBody f67641a;

    /* renamed from: b */
    public InterfaceC14221a f67642b;

    /* renamed from: c */
    public final String f67643c;

    /* renamed from: d */
    public final int f67644d;

    /* renamed from: e */
    public final Class f67645e;

    /* renamed from: f */
    public final Method f67646f;

    /* renamed from: g */
    public final Map f67647g;

    /* renamed from: h */
    public final String f67648h;

    public C22784b(CreateDeliveryReviewRequestBody body, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f67641a = body;
        this.f67642b = interfaceC14221a;
        this.f67643c = "review/v1/mobile/create-order-delivery-review";
        this.f67645e = CreateDeliveryReviewResponse.class;
        this.f67646f = Method.POST;
        this.f67647g = MapsKt.emptyMap();
        this.f67648h = "v1/mobile/create-order-delivery-review";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreateDeliveryReviewRequestBody getBody() {
        return this.f67641a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f67644d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f67642b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f67647g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f67648h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f67646f;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f67645e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f67643c;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f67642b = interfaceC14221a;
    }

    public /* synthetic */ C22784b(CreateDeliveryReviewRequestBody createDeliveryReviewRequestBody, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(createDeliveryReviewRequestBody, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
