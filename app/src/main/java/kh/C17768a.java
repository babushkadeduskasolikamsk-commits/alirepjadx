package kh;

import android.content.SharedPreferences;
import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import com.aliexpress.service.app.AbstractC8160a;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;

/* renamed from: kh.a */
/* loaded from: classes.dex */
public final class C17768a extends AerInterceptor {

    /* renamed from: c */
    public static final a f52758c = new a(null);

    /* renamed from: a */
    public final InterfaceC17769b f52759a;

    /* renamed from: b */
    public final SharedPreferences f52760b;

    /* renamed from: kh.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C17768a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: h */
    private final C19770y m57888h(C19770y c19770y) {
        return m57891c(m57890b(m57889a(c19770y.m63663i()), c19770y)).m63668b();
    }

    /* renamed from: a */
    public final C19770y.a m57889a(C19770y.a aVar) {
        return m57894f() ? aVar.m63667a("Aer-Qa-Test", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES) : aVar;
    }

    /* renamed from: b */
    public final C19770y.a m57890b(C19770y.a aVar, C19770y c19770y) {
        if (!m57895g(c19770y)) {
            return aVar;
        }
        aVar.m63667a("x-aer-skip-fullscreens", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        return aVar.m63667a("x-aer-mesh", "bx-media-kit-api:bx-67044");
    }

    /* renamed from: c */
    public final C19770y.a m57891c(C19770y.a aVar) {
        C19770y.a aVarM63667a;
        String strM57893e = m57893e();
        return (strM57893e == null || (aVarM63667a = aVar.m63667a("x-aer-test-id", strM57893e)) == null) ? aVar : aVarM63667a;
    }

    /* renamed from: d */
    public final boolean m57892d() {
        return this.f52760b.getBoolean("skip_adv_pref_key", false);
    }

    /* renamed from: e */
    public final String m57893e() {
        return this.f52760b.getString("test_id_pref_key", null);
    }

    /* renamed from: f */
    public final boolean m57894f() {
        return this.f52760b.getBoolean("qa_test_pref_key", false);
    }

    /* renamed from: g */
    public final boolean m57895g(C19770y c19770y) {
        return m57892d() && this.f52759a.mo57896a(c19770y.m63666l().toString());
    }

    @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.mo57730a(m57888h(chain.mo57731b()));
    }

    public /* synthetic */ C17768a(InterfaceC17769b interfaceC17769b, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? InterfaceC17769b.f52761a : interfaceC17769b);
    }

    public C17768a(InterfaceC17769b urlFilter) {
        Intrinsics.checkNotNullParameter(urlFilter, "urlFilter");
        this.f52759a = urlFilter;
        SharedPreferences sharedPreferences = AbstractC8160a.m30717b().getSharedPreferences("qa_header_prefs", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.f52760b = sharedPreferences;
    }
}
