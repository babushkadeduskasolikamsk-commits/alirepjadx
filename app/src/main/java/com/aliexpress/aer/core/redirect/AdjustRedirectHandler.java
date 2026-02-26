package com.aliexpress.aer.core.redirect;

import android.net.Uri;
import android.webkit.WebSettings;
import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import com.aliexpress.aer.core.network.model.request.Configuration;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.service.app.AbstractC8160a;
import gh.AbstractC14848a;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.TimeoutKt;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;
import p187eh.C14251a;
import p555rh.C20818b;
import p555rh.C20819c;
import ph.AbstractC20193g;
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class AdjustRedirectHandler implements InterfaceC5263r {

    /* renamed from: a */
    public static final C5229b f18122a = new C5229b(null);

    /* renamed from: com.aliexpress.aer.core.redirect.AdjustRedirectHandler$a */
    public static final class C5228a extends AbstractC14848a {

        /* renamed from: b */
        public final Task.Get f18123b;

        /* renamed from: c */
        public final Class f18124c;

        /* renamed from: com.aliexpress.aer.core.redirect.AdjustRedirectHandler$a$a */
        public static final class a extends AerInterceptor {

            /* renamed from: a */
            public static final a f18125a = new a();

            @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
            public C19687a0 intercept(InterfaceC19766u.a chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                String defaultUserAgent = WebSettings.getDefaultUserAgent(AbstractC8160a.m30717b());
                Intrinsics.checkNotNullExpressionValue(defaultUserAgent, "getDefaultUserAgent(...)");
                return chain.mo57730a(chain.mo57731b().m63663i().m63671e("User-Agent", StringsKt.replace$default(defaultUserAgent, " Version/4.0", "", false, 4, (Object) null)).m63668b());
            }
        }

        /* renamed from: com.aliexpress.aer.core.redirect.AdjustRedirectHandler$a$b */
        public static final class b implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ Uri f18126a;

            /* renamed from: com.aliexpress.aer.core.redirect.AdjustRedirectHandler$a$b$a */
            public static final class a implements Function0 {

                /* renamed from: a */
                public final /* synthetic */ Uri f18127a;

                public a(Uri uri) {
                    this.f18127a = uri;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Domain invoke() {
                    String host = this.f18127a.getHost();
                    if (host == null) {
                        host = "";
                    }
                    return new Domain.Unknown(host);
                }
            }

            public b(Uri uri) {
                this.f18126a = uri;
            }

            /* renamed from: a */
            public final void m21339a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.domain(new a(this.f18126a));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21339a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.redirect.AdjustRedirectHandler$a$c */
        public static final class c implements Function1 {

            /* renamed from: com.aliexpress.aer.core.redirect.AdjustRedirectHandler$a$c$a */
            public static final class a implements Function1 {

                /* renamed from: a */
                public final /* synthetic */ RequestBuilder f18128a;

                public a(RequestBuilder requestBuilder) {
                    this.f18128a = requestBuilder;
                }

                /* renamed from: a */
                public final void m21342a(C20818b interceptors) {
                    Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
                    this.f18128a.getInterceptorStorage().m66667b(a.f18125a);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m21342a((C20818b) obj);
                    return Unit.INSTANCE;
                }
            }

            /* renamed from: a */
            public final void m21341a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.interceptors(new a(configure));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21341a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.redirect.AdjustRedirectHandler$a$d */
        public static final class d implements Function1 {

            /* renamed from: com.aliexpress.aer.core.redirect.AdjustRedirectHandler$a$d$a */
            public static final class a implements Function1 {

                /* renamed from: a */
                public final /* synthetic */ RequestBuilder f18129a;

                public a(RequestBuilder requestBuilder) {
                    this.f18129a = requestBuilder;
                }

                /* renamed from: a */
                public final void m21344a(C20819c options) {
                    Intrinsics.checkNotNullParameter(options, "$this$options");
                    this.f18129a.getOptionsStorage().m66669b(Options.NO_REDIRECT);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m21344a((C20819c) obj);
                    return Unit.INSTANCE;
                }
            }

            /* renamed from: a */
            public final void m21343a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.options(new a(configure));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21343a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.redirect.AdjustRedirectHandler$a$e */
        public static final class e implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ Uri f18130a;

            /* renamed from: com.aliexpress.aer.core.redirect.AdjustRedirectHandler$a$e$a */
            public static final class a implements Function0 {

                /* renamed from: a */
                public final /* synthetic */ Uri f18131a;

                public a(Uri uri) {
                    this.f18131a = uri;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    String path = this.f18131a.getPath();
                    return path == null ? "" : path;
                }
            }

            public e(Uri uri) {
                this.f18130a = uri;
            }

            /* renamed from: a */
            public final void m21345a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new a(this.f18130a));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21345a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public C5228a(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.f18123b = AbstractC20196j.m64677b(this);
            this.f18124c = Unit.class;
            Uri uri = Uri.parse(url);
            m52098a(new b(uri));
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
            m52098a(new c());
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Task.Get getTask() {
            return this.f18123b;
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Configuration getConfiguration() {
            return new C14251a();
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f18124c;
        }
    }

    /* renamed from: com.aliexpress.aer.core.redirect.AdjustRedirectHandler$b */
    public static final class C5229b {
        public /* synthetic */ C5229b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5229b() {
        }
    }

    @Override // com.aliexpress.aer.core.redirect.InterfaceC5263r
    /* renamed from: a */
    public Object mo21335a(String str, Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59438c(), new AdjustRedirectHandler$processLink$2(this, str, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m21336d(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.core.redirect.AdjustRedirectHandler$processViaNetworkLayer$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.core.redirect.AdjustRedirectHandler$processViaNetworkLayer$1 r0 = (com.aliexpress.aer.core.redirect.AdjustRedirectHandler$processViaNetworkLayer$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.redirect.AdjustRedirectHandler$processViaNetworkLayer$1 r0 = new com.aliexpress.aer.core.redirect.AdjustRedirectHandler$processViaNetworkLayer$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            oh.d r6 = p461oh.C19668d.f57656a
            zg.a r6 = r6.m62792c()
            com.aliexpress.aer.core.redirect.AdjustRedirectHandler$a r2 = new com.aliexpress.aer.core.redirect.AdjustRedirectHandler$a
            r2.<init>(r5)
            r0.label = r3
            java.lang.Object r6 = r6.mo15941b(r2, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            com.aliexpress.aer.core.network.pojo.Response r6 = (com.aliexpress.aer.core.network.pojo.Response) r6
            qh.d r5 = p519qh.C20481d.f60224a
            com.aliexpress.aer.core.network.pojo.Raw r0 = r6.getRaw()
            int r0 = r0.getNetworkCode()
            boolean r5 = r5.m65483a(r0)
            r0 = 0
            if (r5 == 0) goto L7c
            com.aliexpress.aer.core.network.pojo.Raw r5 = r6.getRaw()
            okhttp3.a0 r5 = r5.getOkResponse()
            if (r5 == 0) goto L71
            okhttp3.s r5 = r5.m62868n()
            if (r5 == 0) goto L71
            java.lang.String r6 = "Location"
            java.lang.String r0 = r5.m63262b(r6)
        L71:
            if (r0 == 0) goto L74
            return r0
        L74:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Required value was null."
            r5.<init>(r6)
            throw r5
        L7c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.redirect.AdjustRedirectHandler.m21336d(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: e */
    public final Object m21337e(String str, Continuation continuation) {
        return TimeoutKt.m58308c(30000L, new AdjustRedirectHandler$processViaWebView$2(str, null), continuation);
    }
}
