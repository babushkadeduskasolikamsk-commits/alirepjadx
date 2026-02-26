package sl;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.module.reviews.gallery.data.pojo.MediaPaginationResult;
import com.aliexpress.aer.module.reviews.gallery.data.request.RequestBody;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: sl.b */
/* loaded from: classes4.dex */
public final class C21576b implements InterfaceC0180a {

    /* renamed from: a */
    public final RequestBody f63902a;

    /* renamed from: b */
    public InterfaceC14221a f63903b;

    /* renamed from: c */
    public final String f63904c;

    /* renamed from: d */
    public final int f63905d;

    /* renamed from: e */
    public final Class f63906e;

    /* renamed from: f */
    public final Method f63907f;

    /* renamed from: g */
    public final Map f63908g;

    /* renamed from: h */
    public final String f63909h;

    public C21576b(RequestBody body, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f63902a = body;
        this.f63903b = interfaceC14221a;
        this.f63904c = "review/v1x3/mobile/product/gallery";
        this.f63906e = MediaPaginationResult.class;
        this.f63907f = Method.POST;
        this.f63908g = MapsKt.emptyMap();
        this.f63909h = "v1x3/mobile/product/gallery";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody getBody() {
        return this.f63902a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f63905d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f63903b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f63908g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f63909h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f63907f;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f63906e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f63904c;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f63903b = interfaceC14221a;
    }

    public /* synthetic */ C21576b(RequestBody requestBody, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(requestBody, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
