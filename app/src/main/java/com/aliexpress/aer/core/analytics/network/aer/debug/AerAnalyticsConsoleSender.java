package com.aliexpress.aer.core.analytics.network.aer.debug;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.preference.AbstractC2442b;
import com.aliexpress.aer.aernetwork.core.C4606g;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.analytics.aer.AbstractC4733g;
import com.aliexpress.aer.core.analytics.aer.C4736j;
import com.aliexpress.aer.core.analytics.aer.InterfaceC4743n;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.DataType;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Protocol;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.core.network.shared.interceptors.common.C5205d;
import com.aliexpress.service.app.AbstractC8160a;
import gd.C14813b;
import gh.AbstractC14849b;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18432j0;
import p555rh.C20819c;
import pe.AbstractC20164a;
import pe.C20168e;
import ph.AbstractC20193g;
import th.C21861a;

/* loaded from: classes.dex */
public final class AerAnalyticsConsoleSender implements InterfaceC4795e {

    /* renamed from: a */
    public static final AerAnalyticsConsoleSender f17184a;

    /* renamed from: b */
    public static boolean f17185b;

    /* renamed from: c */
    public static final SharedPreferences f17186c;

    /* renamed from: d */
    public static final SharedPreferences.OnSharedPreferenceChangeListener f17187d;

    /* renamed from: e */
    public static final Lazy f17188e;

    /* renamed from: f */
    public static ClientCompat f17189f;

    /* renamed from: g */
    public static String f17190g;

    /* renamed from: h */
    public static String f17191h;

    /* renamed from: i */
    public static final InterfaceC4743n f17192i;

    /* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSender$a */
    /* loaded from: classes4.dex */
    public static final class C4785a extends AbstractC14849b {

        /* renamed from: c */
        public final Uri f17193c;

        /* renamed from: d */
        public final Protocol f17194d;

        /* renamed from: e */
        public final C4802l f17195e;

        /* renamed from: f */
        public final Task.Post f17196f;

        /* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSender$a$a */
        public static final class a implements Function1 {

            /* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSender$a$a$a, reason: collision with other inner class name */
            public static final class C23543a implements Function0 {

                /* renamed from: a */
                public final /* synthetic */ C4785a f17198a;

                public C23543a(C4785a c4785a) {
                    this.f17198a = c4785a;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    String path = this.f17198a.f17193c.getPath();
                    return path == null ? "" : path;
                }
            }

            public a() {
            }

            /* renamed from: a */
            public final void m20001a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new C23543a(C4785a.this));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20001a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSender$a$b */
        public static final class b implements Function1 {

            /* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSender$a$b$a */
            public static final class a implements Function0 {

                /* renamed from: a */
                public final /* synthetic */ C4785a f17200a;

                public a(C4785a c4785a) {
                    this.f17200a = c4785a;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Domain invoke() {
                    String host = this.f17200a.f17193c.getHost();
                    if (host == null) {
                        host = "";
                    }
                    return new Domain.Unknown(host);
                }
            }

            public b() {
            }

            /* renamed from: a */
            public final void m20003a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.domain(new a(C4785a.this));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20003a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSender$a$c */
        public static final class c implements Function1 {

            /* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSender$a$c$a */
            public static final class a implements Function1 {

                /* renamed from: a */
                public final /* synthetic */ RequestBuilder f17201a;

                public a(RequestBuilder requestBuilder) {
                    this.f17201a = requestBuilder;
                }

                /* renamed from: a */
                public final void m20006a(C20819c options) {
                    Intrinsics.checkNotNullParameter(options, "$this$options");
                    this.f17201a.getOptionsStorage().m66669b(Options.UNIQUE);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m20006a((C20819c) obj);
                    return Unit.INSTANCE;
                }
            }

            /* renamed from: a */
            public final void m20005a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.options(new a(configure));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20005a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSender$a$d */
        public static final class d implements Function1 {

            /* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSender$a$d$a */
            public static final class a implements Function0 {
                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "event";
                }
            }

            /* renamed from: a */
            public final void m20007a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.segment(new a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20007a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public C4785a(String baseUrl, String consoleId, C20168e event) {
            Protocol next;
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Intrinsics.checkNotNullParameter(consoleId, "consoleId");
            Intrinsics.checkNotNullParameter(event, "event");
            int i11 = 2;
            DataType dataType = null;
            byte b11 = 0;
            if (!StringsKt.contains$default((CharSequence) baseUrl, (CharSequence) "://", false, 2, (Object) null)) {
                baseUrl = "https://" + baseUrl;
            }
            this.f17193c = Uri.parse(baseUrl);
            Iterator<Protocol> it = Protocol.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getValue(), this.f17193c.getScheme())) {
                        break;
                    }
                }
            }
            Protocol protocol = next;
            this.f17194d = protocol == null ? Protocol.HTTPS : protocol;
            this.f17195e = C4802l.f17216a;
            this.f17196f = new Task.Post(event, dataType, i11, b11 == true ? 1 : 0);
            m20000f();
            m52098a(new d());
            AbstractC20193g.m64673j(this, TuplesKt.m57998to("consoleId", consoleId));
            m52098a(new c());
            m52098a(new b());
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C4802l getConfiguration() {
            return this.f17195e;
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Task.Post getTask() {
            return this.f17196f;
        }

        /* renamed from: f */
        public final void m20000f() {
            m52098a(new a());
            Set<String> queryParameterNames = this.f17193c.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(queryParameterNames, 10)), 16));
            for (Object obj : queryParameterNames) {
                String queryParameter = this.f17193c.getQueryParameter((String) obj);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                linkedHashMap.put(obj, queryParameter);
            }
            AbstractC20193g.m64672i(this, linkedHashMap);
        }

        @Override // gh.AbstractC14852e, com.aliexpress.aer.core.network.model.request.Request
        public Protocol getProtocol() {
            return this.f17194d;
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.network.aer.debug.AerAnalyticsConsoleSender$b */
    /* loaded from: classes4.dex */
    public static final class C4786b extends AbstractCoroutineContextElement implements InterfaceC18432j0 {
        public C4786b(InterfaceC18432j0.a aVar) {
            super(aVar);
        }

        @Override // kotlinx.coroutines.InterfaceC18432j0
        /* renamed from: N */
        public void mo16075N(CoroutineContext coroutineContext, Throwable th2) {
            th2.printStackTrace();
        }
    }

    static {
        AerAnalyticsConsoleSender aerAnalyticsConsoleSender = new AerAnalyticsConsoleSender();
        f17184a = aerAnalyticsConsoleSender;
        f17186c = AbstractC2442b.m11462a(AbstractC8160a.m30717b());
        f17187d = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.aliexpress.aer.core.analytics.network.aer.debug.b
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                AerAnalyticsConsoleSender.m19987o(sharedPreferences, str);
            }
        };
        f17188e = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.analytics.network.aer.debug.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerAnalyticsConsoleSender.m19984i();
            }
        });
        f17190g = aerAnalyticsConsoleSender.mo19988a();
        f17191h = aerAnalyticsConsoleSender.mo19989b();
        f17192i = new InterfaceC4743n() { // from class: com.aliexpress.aer.core.analytics.network.aer.debug.d
            @Override // com.aliexpress.aer.core.analytics.aer.InterfaceC4743n
            /* renamed from: a */
            public final void mo19777a(AbstractC20164a abstractC20164a, boolean z11) {
                AerAnalyticsConsoleSender.m19986n((C20168e) abstractC20164a, z11);
            }
        };
    }

    /* renamed from: i */
    public static final CoroutineContext m19984i() {
        return C18527z0.m59437b().plus(new C4786b(InterfaceC18432j0.f53654l0));
    }

    /* renamed from: k */
    public static final void m19985k() {
        f17184a.m19996s(f17186c.getBoolean("analytics_console_enabled_on_start", false));
    }

    /* renamed from: n */
    public static final void m19986n(C20168e event, boolean z11) {
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractC18431j.m59116d(C18457p1.f53675a, f17184a.m19992m(), null, new AerAnalyticsConsoleSender$listener$1$1(event, null), 2, null);
    }

    /* renamed from: o */
    public static final void m19987o(SharedPreferences sharedPreferences, String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -953827415) {
                if (iHashCode == 2112971612 && str.equals("analytics_console_id")) {
                    f17190g = f17184a.mo19988a();
                    return;
                }
                return;
            }
            if (str.equals("analytics_console_host")) {
                AerAnalyticsConsoleSender aerAnalyticsConsoleSender = f17184a;
                f17191h = aerAnalyticsConsoleSender.mo19989b();
                f17189f = aerAnalyticsConsoleSender.m19990j();
            }
        }
    }

    @Override // com.aliexpress.aer.core.analytics.network.aer.debug.InterfaceC4795e
    /* renamed from: a */
    public String mo19988a() {
        String string = f17186c.getString("analytics_console_id", "");
        return string == null ? "" : string;
    }

    @Override // com.aliexpress.aer.core.analytics.network.aer.debug.InterfaceC4795e
    /* renamed from: b */
    public String mo19989b() {
        String string = f17186c.getString("analytics_console_host", "https://mobile-analyticsconsoleservice-master.dev.aliexpress.ru");
        return string == null ? "https://mobile-analyticsconsoleservice-master.dev.aliexpress.ru" : string;
    }

    @Override // com.aliexpress.aer.core.analytics.network.aer.debug.InterfaceC4795e
    public boolean isEnabled() {
        return f17185b;
    }

    /* renamed from: j */
    public final ClientCompat m19990j() {
        String str = f17191h;
        return AbstractC4595a.m19235a(new C4606g(str, new C14813b(), str, str, C21861a.f64931a.m69872g(), null, null, com.aliexpress.aer.aernetwork.core.Protocol.HTTPS, 96, null).m19299b(new C5205d(true)).m19302f(C4802l.f17216a).m19301d());
    }

    /* renamed from: l */
    public final boolean m19991l() {
        return f17186c.getBoolean("analytics_console_enabled_on_start", false);
    }

    /* renamed from: m */
    public final CoroutineContext m19992m() {
        return (CoroutineContext) f17188e.getValue();
    }

    /* renamed from: p */
    public final void m19993p(boolean z11) {
        SharedPreferences sharedPrefs = f17186c;
        Intrinsics.checkNotNullExpressionValue(sharedPrefs, "sharedPrefs");
        SharedPreferences.Editor editorEdit = sharedPrefs.edit();
        editorEdit.putBoolean("analytics_console_enabled_on_start", z11);
        editorEdit.apply();
    }

    /* renamed from: q */
    public void m19994q(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences sharedPrefs = f17186c;
        Intrinsics.checkNotNullExpressionValue(sharedPrefs, "sharedPrefs");
        SharedPreferences.Editor editorEdit = sharedPrefs.edit();
        editorEdit.putString("analytics_console_host", value);
        editorEdit.apply();
    }

    /* renamed from: r */
    public void m19995r(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences sharedPrefs = f17186c;
        Intrinsics.checkNotNullExpressionValue(sharedPrefs, "sharedPrefs");
        SharedPreferences.Editor editorEdit = sharedPrefs.edit();
        editorEdit.putString("analytics_console_id", value);
        editorEdit.apply();
    }

    /* renamed from: s */
    public void m19996s(boolean z11) {
        if (f17185b == z11) {
            return;
        }
        f17185b = z11;
        if (!z11) {
            C4736j.f17066a.m19786b(AbstractC4733g.a.f17057b, f17192i);
            f17186c.unregisterOnSharedPreferenceChangeListener(f17187d);
            return;
        }
        f17191h = mo19989b();
        f17190g = mo19988a();
        f17189f = m19990j();
        C4736j.f17066a.m19785a(AbstractC4733g.a.f17057b, f17192i);
        f17186c.registerOnSharedPreferenceChangeListener(f17187d);
    }
}
