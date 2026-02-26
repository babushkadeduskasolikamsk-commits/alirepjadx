package p247gk;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.login.data.models.UserAuthInfoResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p185ed.InterfaceC14221a;

/* renamed from: gk.n0 */
/* loaded from: classes4.dex */
public final class C14905n0 implements InterfaceC0180a {

    /* renamed from: i */
    public static final a f44051i = new a(null);

    /* renamed from: a */
    public final Unit f44052a;

    /* renamed from: b */
    public InterfaceC14221a f44053b;

    /* renamed from: c */
    public final int f44054c;

    /* renamed from: d */
    public final Class f44055d;

    /* renamed from: e */
    public final Map f44056e;

    /* renamed from: f */
    public final String f44057f;

    /* renamed from: g */
    public final Method f44058g;

    /* renamed from: h */
    public final String f44059h;

    /* renamed from: gk.n0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C14905n0(Unit unit, InterfaceC14221a interfaceC14221a) {
        this.f44052a = unit;
        this.f44053b = interfaceC14221a;
        this.f44055d = UserAuthInfoResponse.class;
        this.f44056e = MapsKt.emptyMap();
        this.f44057f = "GetAccountInfo";
        this.f44058g = Method.GET;
        this.f44059h = "v2/bx/account/v2/app/account-info/get";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Unit getBody() {
        return this.f44052a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f44054c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f44053b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f44056e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f44057f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f44058g;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f44055d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f44059h;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f44053b = interfaceC14221a;
    }

    public /* synthetic */ C14905n0(Unit unit, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : unit, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
