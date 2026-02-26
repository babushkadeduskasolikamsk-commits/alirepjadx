package com.aliexpress.aer.core.analytics.network.p070ut.debug;

import ad.InterfaceC0180a;
import android.content.SharedPreferences;
import androidx.preference.AbstractC2442b;
import cd.C3658c;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.p065ut.abtest.internal.debug.DebugDO;
import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.aernetwork.core.C4606g;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.aernetwork.core.Protocol;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.service.app.AbstractC8160a;
import com.google.gson.AbstractC12373i;
import com.p129ut.mini.UTAnalytics;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import p185ed.InterfaceC14221a;
import p187eh.C14251a;
import th.C21861a;

/* renamed from: com.aliexpress.aer.core.analytics.network.ut.debug.e */
/* loaded from: classes.dex */
public final class C4819e {

    /* renamed from: a */
    public static final C4819e f17265a = new C4819e();

    /* renamed from: b */
    public static final Lazy f17266b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.network.ut.debug.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4819e.m20102p();
        }
    });

    /* renamed from: c */
    public static final InterfaceC18369w0 f17267c;

    /* renamed from: d */
    public static final InterfaceC18308h1 f17268d;

    /* renamed from: e */
    public static boolean f17269e;

    /* renamed from: f */
    public static final Lazy f17270f;

    /* renamed from: g */
    public static final Lazy f17271g;

    /* renamed from: h */
    public static final SharedPreferences.OnSharedPreferenceChangeListener f17272h;

    /* renamed from: i */
    public static AERNetworkClient f17273i;

    /* renamed from: j */
    public static String f17274j;

    /* renamed from: com.aliexpress.aer.core.analytics.network.ut.debug.e$a */
    /* loaded from: classes4.dex */
    public static final class a implements InterfaceC0180a {

        /* renamed from: a */
        public InterfaceC14221a f17275a;

        /* renamed from: b */
        public final int f17276b;

        /* renamed from: c */
        public final Class f17277c;

        /* renamed from: d */
        public final Object f17278d;

        /* renamed from: e */
        public final String f17279e;

        /* renamed from: f */
        public final Method f17280f;

        /* renamed from: g */
        public final Map f17281g;

        /* renamed from: h */
        public final String f17282h;

        public a(String consoleId, InterfaceC14221a interfaceC14221a) {
            Intrinsics.checkNotNullParameter(consoleId, "consoleId");
            this.f17275a = interfaceC14221a;
            this.f17277c = AbstractC12373i.class;
            this.f17279e = "/verify/start.json?trackDebugId=" + consoleId;
            this.f17280f = Method.GET;
            this.f17281g = MapsKt.emptyMap();
            this.f17282h = "UtConsoleStartRequest";
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Object getBody() {
            return this.f17278d;
        }

        @Override // ad.InterfaceC0180a
        public int getBusinessId() {
            return this.f17276b;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public CachePolicy getCachePolicy() {
            return InterfaceC0180a.a.m602a(this);
        }

        @Override // ad.InterfaceC0180a
        public InterfaceC14221a getCallback() {
            return this.f17275a;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Map getHeaders() {
            return this.f17281g;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getKey() {
            return this.f17282h;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Method getMethod() {
            return this.f17280f;
        }

        @Override // ad.InterfaceC0180a
        public Class getResponseClass() {
            return this.f17277c;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public C5225a getRetryPolicy() {
            return InterfaceC0180a.a.m603b(this);
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getUrl() {
            return this.f17279e;
        }

        @Override // ad.InterfaceC0180a
        public void setCallback(InterfaceC14221a interfaceC14221a) {
            this.f17275a = interfaceC14221a;
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.network.ut.debug.e$b */
    /* loaded from: classes4.dex */
    public static final class b implements InterfaceC14221a {
        @Override // p185ed.InterfaceC14221a
        /* renamed from: a */
        public void mo17466a(AERBusinessResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.getData() instanceof Exception) {
                C4819e.f17265a.m20123w(false);
            }
        }
    }

    static {
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(Boolean.FALSE);
        f17267c = interfaceC18369w0M58842a;
        f17268d = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
        f17270f = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.network.ut.debug.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4819e.m20105y();
            }
        });
        f17271g = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.network.ut.debug.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4819e.m20104x();
            }
        });
        f17272h = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.aliexpress.aer.core.analytics.network.ut.debug.d
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                C4819e.m20103r(sharedPreferences, str);
            }
        };
        f17274j = "";
    }

    /* renamed from: f */
    public static final void m20101f() {
        C4819e c4819e = f17265a;
        c4819e.m20123w(c4819e.m20113k().getBoolean("ut_analytics_console_enabled_on_start", false));
    }

    /* renamed from: p */
    public static final Field m20102p() throws NoSuchFieldException, SecurityException {
        Field declaredField = AnalyticsMgr.class.getDeclaredField("r");
        declaredField.setAccessible(true);
        return declaredField;
    }

    /* renamed from: r */
    public static final void m20103r(SharedPreferences sharedPreferences, String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode == -713945049) {
                if (str.equals("https://log.alibaba-inc.com")) {
                    f17273i = f17265a.m20108e();
                }
            } else if (iHashCode == -472318937 && str.equals("ut_debug_id")) {
                f17274j = f17265a.m20112j();
            }
        }
    }

    /* renamed from: x */
    public static final SharedPreferences m20104x() {
        return AbstractC2442b.m11462a(AbstractC8160a.m30717b());
    }

    /* renamed from: y */
    public static final b m20105y() {
        return new b();
    }

    /* renamed from: A */
    public final void m20106A() {
        try {
            UTAnalytics.getInstance().turnOffRealTimeDebug();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: B */
    public final void m20107B() {
        try {
            UTAnalytics.getInstance().turnOnRealTimeDebug(MapsKt.mapOf(TuplesKt.m57998to(DebugDO.COLUMN_DEBUG_KEY, m20112j()), TuplesKt.m57998to("debug_api_url", m20109g())));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    public final AERNetworkClient m20108e() {
        String strM20111i = m20111i();
        String strM69872g = C21861a.f64931a.m69872g();
        return new C4606g(strM20111i, new C3658c(), strM20111i, strM20111i, strM69872g, null, Long.valueOf(DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS), Protocol.HTTPS, 32, null).m19302f(new C14251a()).m19301d();
    }

    /* renamed from: g */
    public final String m20109g() {
        String string = m20113k().getString("ut_analytics_service_host", "https://service-usertrack.alibaba-inc.com/upload_records_from_client");
        return string == null ? "https://log.alibaba-inc.com" : string;
    }

    /* renamed from: h */
    public final boolean m20110h() {
        return m20113k().getBoolean("ut_analytics_console_enabled_on_start", false);
    }

    /* renamed from: i */
    public final String m20111i() {
        String string = m20113k().getString("ut_analytics_log_host", "https://log.alibaba-inc.com");
        return string == null ? "https://log.alibaba-inc.com" : string;
    }

    /* renamed from: j */
    public final String m20112j() {
        String string = m20113k().getString("ut_debug_id", "");
        return string == null ? "" : string;
    }

    /* renamed from: k */
    public final SharedPreferences m20113k() {
        return (SharedPreferences) f17271g.getValue();
    }

    /* renamed from: l */
    public final b m20114l() {
        return (b) f17270f.getValue();
    }

    /* renamed from: m */
    public final boolean m20115m() {
        return f17269e;
    }

    /* renamed from: n */
    public final InterfaceC18308h1 m20116n() {
        return f17268d;
    }

    /* renamed from: o */
    public final Field m20117o() {
        return (Field) f17266b.getValue();
    }

    /* renamed from: q */
    public final boolean m20118q() {
        return m20117o().getBoolean(null);
    }

    /* renamed from: s */
    public final void m20119s(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences sharedPreferencesM20113k = m20113k();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesM20113k, "<get-sharedPrefs>(...)");
        SharedPreferences.Editor editorEdit = sharedPreferencesM20113k.edit();
        editorEdit.putString("ut_analytics_service_host", value);
        editorEdit.apply();
    }

    /* renamed from: t */
    public final void m20120t(boolean z11) {
        SharedPreferences sharedPreferencesM20113k = m20113k();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesM20113k, "<get-sharedPrefs>(...)");
        SharedPreferences.Editor editorEdit = sharedPreferencesM20113k.edit();
        editorEdit.putBoolean("ut_analytics_console_enabled_on_start", z11);
        editorEdit.apply();
    }

    /* renamed from: u */
    public final void m20121u(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences sharedPreferencesM20113k = m20113k();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesM20113k, "<get-sharedPrefs>(...)");
        SharedPreferences.Editor editorEdit = sharedPreferencesM20113k.edit();
        editorEdit.putString("ut_analytics_log_host", value);
        editorEdit.apply();
    }

    /* renamed from: v */
    public final void m20122v(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences sharedPreferencesM20113k = m20113k();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesM20113k, "<get-sharedPrefs>(...)");
        SharedPreferences.Editor editorEdit = sharedPreferencesM20113k.edit();
        editorEdit.putString("ut_debug_id", value);
        editorEdit.apply();
    }

    /* renamed from: w */
    public final void m20123w(boolean z11) {
        if (f17269e == z11) {
            return;
        }
        if (z11) {
            m20107B();
            boolean zM20118q = m20118q();
            f17269e = zM20118q;
            if (!zM20118q) {
                return;
            }
            m20113k().registerOnSharedPreferenceChangeListener(f17272h);
            f17273i = m20108e();
            f17274j = m20112j();
            m20124z();
        } else {
            m20106A();
            boolean zM20118q2 = m20118q();
            f17269e = zM20118q2;
            if (zM20118q2) {
                return;
            } else {
                m20113k().unregisterOnSharedPreferenceChangeListener(f17272h);
            }
        }
        f17267c.mo58744b(Boolean.valueOf(f17269e));
    }

    /* renamed from: z */
    public final void m20124z() {
        AERNetworkClient aERNetworkClient = f17273i;
        if (aERNetworkClient != null) {
            AERNetworkClient.m19198p(aERNetworkClient, new a(f17274j, m20114l()), false, 2, null);
        } else {
            m20123w(false);
        }
    }
}
