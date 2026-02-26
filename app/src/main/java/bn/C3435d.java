package bn;

import ad.InterfaceC0180a;
import android.net.Uri;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.reviews.product.data.pojo.ConfigResult;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;

/* renamed from: bn.d */
/* loaded from: classes4.dex */
public final class C3435d implements InterfaceC0180a {

    /* renamed from: i */
    public static final a f12008i = new a(null);

    /* renamed from: a */
    public InterfaceC14221a f12009a;

    /* renamed from: b */
    public final String f12010b;

    /* renamed from: c */
    public final int f12011c;

    /* renamed from: d */
    public final Class f12012d;

    /* renamed from: e */
    public final Method f12013e;

    /* renamed from: f */
    public final Unit f12014f;

    /* renamed from: g */
    public final Map f12015g;

    /* renamed from: h */
    public final String f12016h;

    /* renamed from: bn.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String m15306a(long j11) {
            String string = Uri.parse("review/v1/mobile/get-create-additional-review-config").buildUpon().appendQueryParameter("order_line_id", String.valueOf(j11)).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public a() {
        }
    }

    public C3435d(long j11, InterfaceC14221a interfaceC14221a) {
        this.f12009a = interfaceC14221a;
        this.f12010b = f12008i.m15306a(j11);
        this.f12012d = ConfigResult.class;
        this.f12013e = Method.GET;
        this.f12015g = MapsKt.emptyMap();
        this.f12016h = "v1/mobile/get-create-additional-review-config";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Unit getBody() {
        return this.f12014f;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f12011c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f12009a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f12015g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f12016h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f12013e;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f12012d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f12010b;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f12009a = interfaceC14221a;
    }

    public /* synthetic */ C3435d(long j11, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
