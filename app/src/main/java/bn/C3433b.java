package bn;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.reviews.product.data.additional.request.RequestBody;
import com.aliexpress.aer.reviews.product.data.pojo.PublishReviewResult;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: bn.b */
/* loaded from: classes4.dex */
public final class C3433b implements InterfaceC0180a {

    /* renamed from: a */
    public final RequestBody f11998a;

    /* renamed from: b */
    public InterfaceC14221a f11999b;

    /* renamed from: c */
    public final String f12000c;

    /* renamed from: d */
    public final int f12001d;

    /* renamed from: e */
    public final Class f12002e;

    /* renamed from: f */
    public final Method f12003f;

    /* renamed from: g */
    public final Map f12004g;

    /* renamed from: h */
    public final String f12005h;

    public C3433b(RequestBody body, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f11998a = body;
        this.f11999b = interfaceC14221a;
        this.f12000c = "review/v1/mobile/create-additional-review";
        this.f12002e = PublishReviewResult.class;
        this.f12003f = Method.POST;
        this.f12004g = MapsKt.emptyMap();
        this.f12005h = "v1/mobile/create-additional-review";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody getBody() {
        return this.f11998a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f12001d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f11999b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f12004g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f12005h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f12003f;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f12002e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f12000c;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f11999b = interfaceC14221a;
    }

    public /* synthetic */ C3433b(RequestBody requestBody, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(requestBody, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
