package p714wm;

import ad.InterfaceC0180a;
import android.net.Uri;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.reviews.delivery.data.pojo.GetDeliveryReviewConfigResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: wm.d */
/* loaded from: classes4.dex */
public final class C22786d implements InterfaceC0180a {

    /* renamed from: i */
    public static final a f67651i = new a(null);

    /* renamed from: a */
    public InterfaceC14221a f67652a;

    /* renamed from: b */
    public final String f67653b;

    /* renamed from: c */
    public final int f67654c;

    /* renamed from: d */
    public final Class f67655d;

    /* renamed from: e */
    public final Method f67656e;

    /* renamed from: f */
    public final Unit f67657f;

    /* renamed from: g */
    public final Map f67658g;

    /* renamed from: h */
    public final String f67659h;

    /* renamed from: wm.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String m72443a(long j11) {
            String string = Uri.parse("review/v1/mobile/get-order-delivery-review-config").buildUpon().appendQueryParameter("order_id", String.valueOf(j11)).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public a() {
        }
    }

    public C22786d(long j11, InterfaceC14221a interfaceC14221a) {
        this.f67652a = interfaceC14221a;
        this.f67653b = f67651i.m72443a(j11);
        this.f67655d = GetDeliveryReviewConfigResponse.class;
        this.f67656e = Method.GET;
        this.f67658g = MapsKt.emptyMap();
        this.f67659h = "v1/mobile/get-order-delivery-review-config";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Unit getBody() {
        return this.f67657f;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f67654c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f67652a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f67658g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f67659h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f67656e;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f67655d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f67653b;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f67652a = interfaceC14221a;
    }

    public /* synthetic */ C22786d(long j11, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
