package com.aliexpress.aer.core.redirect;

import ad.InterfaceC0180a;
import android.net.Uri;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.network.model.request.Configuration;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.C5219b;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.C5221d;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import gh.AbstractC14848a;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import p185ed.InterfaceC14221a;
import p187eh.C14251a;
import p555rh.C20818b;
import p555rh.C20819c;
import ph.AbstractC20193g;
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class AerNetworkRedirectHandler implements InterfaceC5263r {

    /* renamed from: a */
    public final ClientCompat f18134a;

    /* renamed from: b */
    public final Configuration f18135b;

    /* renamed from: com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$a */
    public static final class C5231a extends AbstractC14848a {

        /* renamed from: b */
        public final Configuration f18136b;

        /* renamed from: c */
        public final Task.Get f18137c;

        /* renamed from: d */
        public final Class f18138d;

        /* renamed from: com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$a$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ Uri f18139a;

            /* renamed from: com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$a$a$a, reason: collision with other inner class name */
            public static final class C23553a implements Function0 {

                /* renamed from: a */
                public final /* synthetic */ Uri f18140a;

                public C23553a(Uri uri) {
                    this.f18140a = uri;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Domain invoke() {
                    String host = this.f18140a.getHost();
                    if (host == null) {
                        host = "";
                    }
                    return new Domain.Unknown(host);
                }
            }

            public a(Uri uri) {
                this.f18139a = uri;
            }

            /* renamed from: a */
            public final void m21348a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.domain(new C23553a(this.f18139a));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21348a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$a$b */
        public static final class b implements Function1 {

            /* renamed from: com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$a$b$a */
            public static final class a implements Function1 {

                /* renamed from: a */
                public final /* synthetic */ RequestBuilder f18141a;

                public a(RequestBuilder requestBuilder) {
                    this.f18141a = requestBuilder;
                }

                /* renamed from: a */
                public final void m21351a(C20818b interceptors) {
                    Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
                    this.f18141a.getInterceptorStorage().m66667b(C5219b.f18100a);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m21351a((C20818b) obj);
                    return Unit.INSTANCE;
                }
            }

            /* renamed from: a */
            public final void m21350a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.interceptors(new a(configure));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21350a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$a$c */
        public static final class c implements Function1 {

            /* renamed from: com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$a$c$a */
            public static final class a implements Function1 {

                /* renamed from: a */
                public final /* synthetic */ RequestBuilder f18142a;

                public a(RequestBuilder requestBuilder) {
                    this.f18142a = requestBuilder;
                }

                /* renamed from: a */
                public final void m21353a(C20818b interceptors) {
                    Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
                    this.f18142a.getInterceptorStorage().m66667b(C5221d.f18102a);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m21353a((C20818b) obj);
                    return Unit.INSTANCE;
                }
            }

            /* renamed from: a */
            public final void m21352a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.interceptors(new a(configure));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21352a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$a$d */
        public static final class d implements Function1 {

            /* renamed from: com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$a$d$a */
            public static final class a implements Function1 {

                /* renamed from: a */
                public final /* synthetic */ RequestBuilder f18143a;

                public a(RequestBuilder requestBuilder) {
                    this.f18143a = requestBuilder;
                }

                /* renamed from: a */
                public final void m21355a(C20819c options) {
                    Intrinsics.checkNotNullParameter(options, "$this$options");
                    this.f18143a.getOptionsStorage().m66669b(Options.NO_REDIRECT);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m21355a((C20819c) obj);
                    return Unit.INSTANCE;
                }
            }

            /* renamed from: a */
            public final void m21354a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.options(new a(configure));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21354a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$a$e */
        public static final class e implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ Uri f18144a;

            /* renamed from: com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$a$e$a */
            public static final class a implements Function0 {

                /* renamed from: a */
                public final /* synthetic */ Uri f18145a;

                public a(Uri uri) {
                    this.f18145a = uri;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    String path = this.f18145a.getPath();
                    return path == null ? "" : path;
                }
            }

            public e(Uri uri) {
                this.f18144a = uri;
            }

            /* renamed from: a */
            public final void m21356a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new a(this.f18144a));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21356a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public C5231a(String url, Configuration configuration) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            this.f18136b = configuration;
            this.f18137c = AbstractC20196j.m64677b(this);
            this.f18138d = String.class;
            Uri uri = Uri.parse(url);
            m52098a(new a(uri));
            m52098a(new e(uri));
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
            m52098a(new d());
            if (getConfiguration() instanceof C14251a) {
                m52098a(new b());
            } else {
                m52098a(new c());
            }
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Task.Get getTask() {
            return this.f18137c;
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Configuration getConfiguration() {
            return this.f18136b;
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f18138d;
        }
    }

    /* renamed from: com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$b */
    public static final class C5232b implements InterfaceC0180a {

        /* renamed from: a */
        public final String f18146a;

        /* renamed from: b */
        public InterfaceC14221a f18147b;

        /* renamed from: c */
        public final int f18148c;

        /* renamed from: d */
        public final Class f18149d;

        /* renamed from: e */
        public final Method f18150e;

        /* renamed from: f */
        public final Object f18151f;

        /* renamed from: g */
        public final Map f18152g;

        /* renamed from: h */
        public final String f18153h;

        public C5232b(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.f18146a = url;
            this.f18149d = Object.class;
            this.f18150e = Method.GET;
            this.f18152g = MapsKt.emptyMap();
            this.f18153h = "affRedirect";
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Object getBody() {
            return this.f18151f;
        }

        @Override // ad.InterfaceC0180a
        public int getBusinessId() {
            return this.f18148c;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public CachePolicy getCachePolicy() {
            return InterfaceC0180a.a.m602a(this);
        }

        @Override // ad.InterfaceC0180a
        public InterfaceC14221a getCallback() {
            return this.f18147b;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Map getHeaders() {
            return this.f18152g;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getKey() {
            return this.f18153h;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Method getMethod() {
            return this.f18150e;
        }

        @Override // ad.InterfaceC0180a
        public Class getResponseClass() {
            return this.f18149d;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public C5225a getRetryPolicy() {
            return InterfaceC0180a.a.m603b(this);
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getUrl() {
            return this.f18146a;
        }

        @Override // ad.InterfaceC0180a
        public void setCallback(InterfaceC14221a interfaceC14221a) {
            this.f18147b = interfaceC14221a;
        }
    }

    public AerNetworkRedirectHandler(ClientCompat client, Configuration configuration) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f18134a = client;
        this.f18135b = configuration;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r9 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r9 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.redirect.InterfaceC5263r
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21335a(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$processLink$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$processLink$1 r0 = (com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$processLink$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$processLink$1 r0 = new com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$processLink$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            java.lang.String r3 = "Required value was null."
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L37
            if (r2 != r4) goto L2f
            kotlin.ResultKt.throwOnFailure(r9)
            goto L98
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L56
        L3b:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = p364kf.C17759a.m57865t0()
            if (r9 == 0) goto L88
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r9 = r7.f18134a
            com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$a r2 = new com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$a
            com.aliexpress.aer.core.network.model.request.Configuration r4 = r7.f18135b
            r2.<init>(r8, r4)
            r0.label = r5
            java.lang.Object r9 = r9.m19228g(r2, r0)
            if (r9 != r1) goto L56
            goto L97
        L56:
            com.aliexpress.aer.core.network.pojo.Response r9 = (com.aliexpress.aer.core.network.pojo.Response) r9
            qh.d r8 = p519qh.C20481d.f60224a
            com.aliexpress.aer.core.network.pojo.Raw r0 = r9.getRaw()
            int r0 = r0.getNetworkCode()
            boolean r8 = r8.m65483a(r0)
            if (r8 == 0) goto L87
            com.aliexpress.aer.core.network.pojo.Raw r8 = r9.getRaw()
            okhttp3.a0 r8 = r8.getOkResponse()
            if (r8 == 0) goto L7e
            okhttp3.s r8 = r8.m62868n()
            if (r8 == 0) goto L7e
            java.lang.String r9 = "Location"
            java.lang.String r6 = r8.m63262b(r9)
        L7e:
            if (r6 == 0) goto L81
            return r6
        L81:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r3)
            throw r8
        L87:
            return r6
        L88:
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r9 = r7.f18134a
            com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$b r2 = new com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler$b
            r2.<init>(r8)
            r0.label = r4
            java.lang.Object r9 = r9.m19231j(r2, r0)
            if (r9 != r1) goto L98
        L97:
            return r1
        L98:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r9 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r9
            qh.d r8 = p519qh.C20481d.f60224a
            int r0 = r9.getResponseCode()
            boolean r8 = r8.m65483a(r0)
            if (r8 == 0) goto Lba
            java.lang.Object r8 = r9.getData()
            boolean r9 = r8 instanceof java.lang.String
            if (r9 == 0) goto Lb1
            r6 = r8
            java.lang.String r6 = (java.lang.String) r6
        Lb1:
            if (r6 == 0) goto Lb4
            return r6
        Lb4:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r3)
            throw r8
        Lba:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.redirect.AerNetworkRedirectHandler.mo21335a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
