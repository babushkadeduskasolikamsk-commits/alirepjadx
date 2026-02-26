package com.aliexpress.aer.affiliate.tracker.repository;

import ad.InterfaceC0180a;
import android.net.Uri;
import android.util.Log;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.module.navigation.service.UrlPreProcessUtil;
import com.taobao.orange.OConstant;
import fr.InterfaceC14535a;
import gh.AbstractC14850c;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18432j0;
import kotlinx.coroutines.InterfaceC18448n0;
import p185ed.InterfaceC14221a;
import p555rh.C20819c;
import ph.AbstractC20193g;

/* loaded from: classes.dex */
public final class TrafficRedirectProcessor {

    /* renamed from: j */
    public static final C4610b f16778j = new C4610b(null);

    /* renamed from: k */
    public static final List f16779k = CollectionsKt.listOf((Object[]) new String[]{OConstant.HTTP, "https", "aliexpress", "aliexpressru"});

    /* renamed from: l */
    public static final List f16780l = CollectionsKt.listOf("aff_platform");

    /* renamed from: m */
    public static final List f16781m = CollectionsKt.listOf((Object[]) new String[]{"aliexpress.ru", "m.aliexpress.ru"});

    /* renamed from: a */
    public final InterfaceC4616a f16782a;

    /* renamed from: b */
    public final InterfaceC4618c f16783b;

    /* renamed from: c */
    public final AbstractC18385i0 f16784c;

    /* renamed from: d */
    public final InterfaceC18432j0 f16785d;

    /* renamed from: e */
    public final CoroutineContext f16786e;

    /* renamed from: f */
    public final InterfaceC18448n0 f16787f;

    /* renamed from: g */
    public final List f16788g;

    /* renamed from: h */
    public final List f16789h;

    /* renamed from: i */
    public final List f16790i;

    /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$a */
    /* loaded from: classes4.dex */
    public static final class C4609a implements InterfaceC0180a {

        /* renamed from: a */
        public final String f16791a;

        /* renamed from: b */
        public InterfaceC14221a f16792b;

        /* renamed from: c */
        public final int f16793c;

        /* renamed from: d */
        public final Class f16794d;

        /* renamed from: e */
        public final Method f16795e;

        /* renamed from: f */
        public final Object f16796f;

        /* renamed from: g */
        public final Map f16797g;

        /* renamed from: h */
        public final String f16798h;

        public C4609a(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.f16791a = url;
            this.f16794d = Object.class;
            this.f16795e = Method.GET;
            this.f16797g = MapsKt.emptyMap();
            this.f16798h = "affRedirect";
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Object getBody() {
            return this.f16796f;
        }

        @Override // ad.InterfaceC0180a
        public int getBusinessId() {
            return this.f16793c;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public CachePolicy getCachePolicy() {
            return InterfaceC0180a.a.m602a(this);
        }

        @Override // ad.InterfaceC0180a
        public InterfaceC14221a getCallback() {
            return this.f16792b;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Map getHeaders() {
            return this.f16797g;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getKey() {
            return this.f16798h;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Method getMethod() {
            return this.f16795e;
        }

        @Override // ad.InterfaceC0180a
        public Class getResponseClass() {
            return this.f16794d;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public C5225a getRetryPolicy() {
            return InterfaceC0180a.a.m603b(this);
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getUrl() {
            return this.f16791a;
        }

        @Override // ad.InterfaceC0180a
        public void setCallback(InterfaceC14221a interfaceC14221a) {
            this.f16792b = interfaceC14221a;
        }
    }

    /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$b */
    public static final class C4610b {
        public /* synthetic */ C4610b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4610b() {
        }
    }

    /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$c */
    /* loaded from: classes4.dex */
    public static final class C4611c extends AbstractC14850c {

        /* renamed from: d */
        public final Class f16799d;

        /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$c$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ Uri f16800a;

            /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$c$a$a, reason: collision with other inner class name */
            public static final class C23540a implements Function0 {

                /* renamed from: a */
                public final /* synthetic */ Uri f16801a;

                public C23540a(Uri uri) {
                    this.f16801a = uri;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Domain invoke() {
                    String host = this.f16801a.getHost();
                    if (host == null) {
                        host = "";
                    }
                    return new Domain.Unknown(host);
                }
            }

            public a(Uri uri) {
                this.f16800a = uri;
            }

            /* renamed from: a */
            public final void m19332a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.domain(new C23540a(this.f16800a));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m19332a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$c$b */
        public static final class b implements Function1 {

            /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$c$b$a */
            public static final class a implements Function1 {

                /* renamed from: a */
                public final /* synthetic */ RequestBuilder f16802a;

                public a(RequestBuilder requestBuilder) {
                    this.f16802a = requestBuilder;
                }

                /* renamed from: a */
                public final void m19335a(C20819c options) {
                    Intrinsics.checkNotNullParameter(options, "$this$options");
                    this.f16802a.getOptionsStorage().m66669b(Options.NO_REDIRECT);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m19335a((C20819c) obj);
                    return Unit.INSTANCE;
                }
            }

            /* renamed from: a */
            public final void m19334a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.options(new a(configure));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m19334a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$c$c */
        public static final class c implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ Uri f16803a;

            /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$c$c$a */
            public static final class a implements Function0 {

                /* renamed from: a */
                public final /* synthetic */ Uri f16804a;

                public a(Uri uri) {
                    this.f16804a = uri;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    String path = this.f16804a.getPath();
                    return path == null ? "" : path;
                }
            }

            public c(Uri uri) {
                this.f16803a = uri;
            }

            /* renamed from: a */
            public final void m19336a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new a(this.f16803a));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m19336a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public C4611c(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.f16799d = Unit.class;
            Uri uri = Uri.parse(url);
            m52098a(new a(uri));
            m52098a(new c(uri));
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(queryParameterNames, 10)), 16));
            for (Object obj : queryParameterNames) {
                String queryParameter = uri.getQueryParameter((String) obj);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                linkedHashMap.put(obj, queryParameter);
            }
            AbstractC20193g.m64672i(this, linkedHashMap);
            m52098a(new b());
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f16799d;
        }
    }

    /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor$d */
    public static final class C4612d extends AbstractCoroutineContextElement implements InterfaceC18432j0 {

        /* renamed from: a */
        public final /* synthetic */ TrafficRedirectProcessor f16805a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4612d(InterfaceC18432j0.a aVar, TrafficRedirectProcessor trafficRedirectProcessor) {
            super(aVar);
            this.f16805a = trafficRedirectProcessor;
        }

        @Override // kotlinx.coroutines.InterfaceC18432j0
        /* renamed from: N */
        public void mo16075N(CoroutineContext coroutineContext, Throwable th2) {
            TrafficRedirectProcessor.m19319h(this.f16805a, th2, null, 2, null);
        }
    }

    public TrafficRedirectProcessor(InterfaceC4616a repository, AbstractC18385i0 dispatcher, InterfaceC4618c interfaceC4618c, AbstractC18385i0 callbackDispatcher) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(callbackDispatcher, "callbackDispatcher");
        this.f16782a = repository;
        this.f16783b = interfaceC4618c;
        this.f16784c = callbackDispatcher;
        C4612d c4612d = new C4612d(InterfaceC18432j0.f53654l0, this);
        this.f16785d = c4612d;
        CoroutineContext coroutineContextPlus = AbstractC18450n2.m59144b(null, 1, null).plus(dispatcher).plus(c4612d);
        this.f16786e = coroutineContextPlus;
        this.f16787f = AbstractC18452o0.m59180a(coroutineContextPlus);
        this.f16788g = CollectionsKt.listOf((Object[]) new String[]{UrlPreProcessUtil.A_ALIEXPRESS_HOST, UrlPreProcessUtil.S_CLICK_ALIEXPRESS_HOST});
        this.f16789h = CollectionsKt.listOf((Object[]) new String[]{UrlPreProcessUtil.S_ALIEXPRESS_HOST, UrlPreProcessUtil.SDEV_ALIEXPRESS_HOST});
        this.f16790i = CollectionsKt.listOf((Object[]) new String[]{"aliexpress.ru/aff/redirect", "mixer-dev.aliexpress.ru/aff/redirect"});
    }

    /* renamed from: h */
    public static /* synthetic */ void m19319h(TrafficRedirectProcessor trafficRedirectProcessor, Throwable th2, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            th2 = null;
        }
        if ((i11 & 2) != 0) {
            str = th2 != null ? th2.getMessage() : null;
        }
        trafficRedirectProcessor.m19325g(th2, str);
    }

    /* renamed from: o */
    public static /* synthetic */ void m19320o(TrafficRedirectProcessor trafficRedirectProcessor, String str, String str2, String str3, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        trafficRedirectProcessor.m19331n(str, str2, str3, function1);
    }

    /* renamed from: c */
    public final void m19321c(String url, InterfaceC14535a callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AbstractC18431j.m59116d(this.f16787f, null, null, new TrafficRedirectProcessor$handleAffiliateRedirect$1(url, this, callback, null), 3, null);
    }

    /* renamed from: d */
    public final boolean m19322d(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        String host = uri.getHost();
        if (host == null) {
            return false;
        }
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        String str = host + path;
        List list = this.f16790i;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.startsWith$default(str, (String) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final boolean m19323e(Uri uri) {
        return CollectionsKt.contains(f16781m, uri.getHost()) && uri.getQueryParameterNames().contains("mt_sub2") && Intrinsics.areEqual(uri.getQueryParameter("mt_sub2"), "feedportlet");
    }

    /* renamed from: f */
    public final void m19324f(String str, String str2, String str3, Function1 function1) {
        AbstractC18431j.m59116d(this.f16787f, null, null, new TrafficRedirectProcessor$launchTrafficRedirect$1(this, str, str2, str3, function1, null), 3, null);
    }

    /* renamed from: g */
    public final void m19325g(Throwable th2, String str) {
        TrafficRedirectException trafficRedirectException = new TrafficRedirectException(str, th2);
        InterfaceC4618c interfaceC4618c = this.f16783b;
        if (interfaceC4618c != null) {
            interfaceC4618c.mo19311a(trafficRedirectException);
        }
        Log.e("TrafficRedirect", str, th2);
    }

    /* renamed from: i */
    public final boolean m19326i(Uri uri) {
        if (!CollectionsKt.contains(f16779k, uri.getScheme())) {
            return false;
        }
        if (CollectionsKt.contains(this.f16788g, uri.getHost()) || CollectionsKt.contains(this.f16789h, uri.getHost())) {
            return true;
        }
        Iterator it = f16780l.iterator();
        while (it.hasNext()) {
            if (uri.getQueryParameterNames().contains((String) it.next())) {
                return true;
            }
        }
        return m19323e(uri);
    }

    /* renamed from: j */
    public final boolean m19327j(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNull(uri);
        return m19326i(uri);
    }

    /* renamed from: k */
    public final void m19328k(String campaign, String creative) {
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        Intrinsics.checkNotNullParameter(creative, "creative");
        AbstractC18431j.m59116d(this.f16787f, null, null, new TrafficRedirectProcessor$trackInstallInfo$1(this, campaign, creative, null), 3, null);
    }

    /* renamed from: l */
    public final void m19329l(String str, String str2) {
        AbstractC18431j.m59116d(this.f16787f, null, null, new TrafficRedirectProcessor$trackPageView$1(this, str, str2, null), 3, null);
    }

    /* renamed from: m */
    public final void m19330m(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        AbstractC18431j.m59116d(this.f16787f, null, null, new TrafficRedirectProcessor$trackRecommendationClick$1(this, str, str2, null), 3, null);
    }

    /* renamed from: n */
    public final void m19331n(String url, String str, String str2, Function1 function1) {
        Intrinsics.checkNotNullParameter(url, "url");
        m19324f(url, str, str2, function1);
    }

    public /* synthetic */ TrafficRedirectProcessor(InterfaceC4616a interfaceC4616a, AbstractC18385i0 abstractC18385i0, InterfaceC4618c interfaceC4618c, AbstractC18385i0 abstractC18385i02, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC4616a, abstractC18385i0, (i11 & 4) != 0 ? null : interfaceC4618c, (i11 & 8) != 0 ? C18527z0.m59438c() : abstractC18385i02);
    }
}
