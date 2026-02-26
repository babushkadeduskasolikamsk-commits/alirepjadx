package com.aliexpress.aer.aernetwork.core.compatibility;

import android.net.Uri;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.InterfaceC4604e;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.model.request.Configuration;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.CachePolicy;
import com.aliexpress.aer.core.network.model.request.parts.DataType;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Protocol;
import com.aliexpress.aer.core.network.model.request.parts.RetryPolicy;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.C5221d;
import com.aliexpress.aer.core.network.shared.interceptors.old.auth.C5223a;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.RetryInterceptor;
import gh.AbstractC14848a;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import okhttp3.AbstractC19771z;
import okhttp3.InterfaceC19766u;
import p333jh.C17511c;
import p555rh.C20818b;
import p555rh.C20819c;
import ph.AbstractC20193g;

/* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.f */
/* loaded from: classes.dex */
public final class C4600f extends AbstractC14848a {

    /* renamed from: b */
    public final Configuration f16708b;

    /* renamed from: c */
    public final long f16709c;

    /* renamed from: d */
    public final InterfaceC4604e f16710d;

    /* renamed from: e */
    public final AbstractC19771z f16711e;

    /* renamed from: f */
    public final Class f16712f;

    /* renamed from: g */
    public final Lazy f16713g;

    /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.f$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16714a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f16715b;

        static {
            int[] iArr = new int[Method.values().length];
            try {
                iArr[Method.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Method.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Method.PUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Method.DELETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Method.PATCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Method.OPTIONS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f16714a = iArr;
            int[] iArr2 = new int[CachePolicy.values().length];
            try {
                iArr2[CachePolicy.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CachePolicy.IGNORE_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CachePolicy.CACHE_OR_LOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[CachePolicy.CACHE_OR_FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            f16715b = iArr2;
        }
    }

    /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.f$b */
    public static final class b implements Function1 {

        /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.f$b$a */
        public static final class a implements Function0 {

            /* renamed from: a */
            public final /* synthetic */ C4600f f16717a;

            public a(C4600f c4600f) {
                this.f16717a = c4600f;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Domain invoke() {
                Uri uriM19243g = this.f16717a.m19243g();
                String host = uriM19243g != null ? uriM19243g.getHost() : null;
                if (host == null) {
                    host = "";
                }
                return new Domain.Unknown(host);
            }
        }

        public b() {
        }

        /* renamed from: a */
        public final void m19244a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.domain(new a(C4600f.this));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m19244a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.f$c */
    public static final class c implements Function1 {

        /* renamed from: a */
        public final /* synthetic */ List f16718a;

        /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.f$c$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f16719a;

            /* renamed from: b */
            public final /* synthetic */ List f16720b;

            public a(RequestBuilder requestBuilder, List list) {
                this.f16719a = requestBuilder;
                this.f16720b = list;
            }

            /* renamed from: a */
            public final void m19247a(C20818b interceptors) {
                Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
                C20818b interceptorStorage = this.f16719a.getInterceptorStorage();
                List list = this.f16720b;
                if ((list instanceof Collection) && list.isEmpty()) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC19766u) it.next()) instanceof C17511c) {
                        interceptorStorage.m66667b(C5221d.f18102a);
                        return;
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m19247a((C20818b) obj);
                return Unit.INSTANCE;
            }
        }

        public c(List list) {
            this.f16718a = list;
        }

        /* renamed from: a */
        public final void m19246a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.interceptors(new a(configure, this.f16718a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m19246a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.f$d */
    public static final class d implements Function1 {

        /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.f$d$a */
        public static final class a implements Function0 {

            /* renamed from: a */
            public final /* synthetic */ C4600f f16722a;

            public a(C4600f c4600f) {
                this.f16722a = c4600f;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return this.f16722a.f16710d.getKey();
            }
        }

        public d() {
        }

        /* renamed from: a */
        public final void m19248a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.key(new a(C4600f.this));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m19248a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.f$e */
    public static final class e implements Function1 {

        /* renamed from: a */
        public final /* synthetic */ List f16723a;

        /* renamed from: b */
        public final /* synthetic */ boolean f16724b;

        /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.f$e$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f16725a;

            /* renamed from: b */
            public final /* synthetic */ List f16726b;

            /* renamed from: c */
            public final /* synthetic */ boolean f16727c;

            public a(RequestBuilder requestBuilder, List list, boolean z11) {
                this.f16725a = requestBuilder;
                this.f16726b = list;
                this.f16727c = z11;
            }

            /* renamed from: a */
            public final void m19251a(C20819c options) {
                Intrinsics.checkNotNullParameter(options, "$this$options");
                C20819c optionsStorage = this.f16725a.getOptionsStorage();
                List list = this.f16726b;
                if ((list instanceof Collection) && list.isEmpty()) {
                    optionsStorage.m66669b(Options.SKIP_AUTHORIZATION);
                } else {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((InterfaceC19766u) it.next()) instanceof C5223a) {
                            break;
                        }
                    }
                    optionsStorage.m66669b(Options.SKIP_AUTHORIZATION);
                }
                if (!this.f16727c) {
                    optionsStorage.m66669b(Options.NO_REDIRECT);
                }
                List list2 = this.f16726b;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((InterfaceC19766u) it2.next()) instanceof RetryInterceptor) {
                            return;
                        }
                    }
                }
                optionsStorage.m66669b(Options.SKIP_RETRY);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m19251a((C20819c) obj);
                return Unit.INSTANCE;
            }
        }

        public e(List list, boolean z11) {
            this.f16723a = list;
            this.f16724b = z11;
        }

        /* renamed from: a */
        public final void m19250a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.options(new a(configure, this.f16723a, this.f16724b));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m19250a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.f$f */
    public static final class f implements Function1 {

        /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.f$f$a */
        public static final class a implements Function0 {

            /* renamed from: a */
            public final /* synthetic */ C4600f f16729a;

            public a(C4600f c4600f) {
                this.f16729a = c4600f;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String path;
                Uri uriM19243g = this.f16729a.m19243g();
                return (uriM19243g == null || (path = uriM19243g.getPath()) == null) ? this.f16729a.f16710d.getUrl() : path;
            }
        }

        public f() {
        }

        /* renamed from: a */
        public final void m19252a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a(C4600f.this));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m19252a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public C4600f(Configuration configuration, List oldClientInterceptors, boolean z11, long j11, final String fullUrl, InterfaceC4604e oldRequest, AbstractC19771z abstractC19771z, Class responseClass) {
        Set<String> queryParameterNames;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(oldClientInterceptors, "oldClientInterceptors");
        Intrinsics.checkNotNullParameter(fullUrl, "fullUrl");
        Intrinsics.checkNotNullParameter(oldRequest, "oldRequest");
        Intrinsics.checkNotNullParameter(responseClass, "responseClass");
        this.f16708b = configuration;
        this.f16709c = j11;
        this.f16710d = oldRequest;
        this.f16711e = abstractC19771z;
        this.f16712f = responseClass;
        this.f16713g = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.aernetwork.core.compatibility.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4600f.m19241h(this.f16706a, fullUrl);
            }
        });
        m52098a(new d());
        m52098a(new b());
        AbstractC20193g.m64668e(this, oldRequest.getHeaders());
        m52098a(new f());
        Uri uriM19243g = m19243g();
        Map map = null;
        if (uriM19243g != null && (queryParameterNames = uriM19243g.getQueryParameterNames()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(queryParameterNames, 10)), 16));
            for (Object obj : queryParameterNames) {
                String str = (String) obj;
                Uri uriM19243g2 = m19243g();
                String queryParameter = uriM19243g2 != null ? uriM19243g2.getQueryParameter(str) : null;
                Intrinsics.checkNotNull(queryParameter);
                linkedHashMap.put(obj, queryParameter);
            }
            map = linkedHashMap;
        }
        AbstractC20193g.m64672i(this, map == null ? MapsKt.emptyMap() : map);
        m52098a(new c(oldClientInterceptors));
        m52098a(new e(oldClientInterceptors, z11));
    }

    /* renamed from: h */
    public static final Uri m19241h(C4600f c4600f, String str) {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(Uri.parse(str));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        return (Uri) objM74317constructorimpl;
    }

    /* renamed from: f */
    public final DataType m19242f(Object obj) {
        AbstractC19771z abstractC19771z = this.f16711e;
        return abstractC19771z == null ? Task.INSTANCE.jsonOrEmptyDataType(obj) : new DataType.RequestBody(abstractC19771z);
    }

    /* renamed from: g */
    public final Uri m19243g() {
        return (Uri) this.f16713g.getValue();
    }

    @Override // gh.AbstractC14852e, com.aliexpress.aer.core.network.model.request.Request
    public com.aliexpress.aer.core.network.model.request.parts.CachePolicy getCachePolicy() {
        int i11 = a.f16715b[this.f16710d.getCachePolicy().ordinal()];
        if (i11 == 1) {
            return CachePolicy.ClientDefault.INSTANCE;
        }
        if (i11 == 2) {
            return CachePolicy.IgnoreCache.INSTANCE;
        }
        if (i11 == 3) {
            return CachePolicy.CacheOrLoad.INSTANCE;
        }
        if (i11 == 4) {
            return CachePolicy.CacheOrFail.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Configuration getConfiguration() {
        return this.f16708b;
    }

    @Override // gh.AbstractC14852e, com.aliexpress.aer.core.network.model.request.Request
    public Protocol getProtocol() {
        String scheme;
        Protocol next;
        Uri uriM19243g = m19243g();
        if (uriM19243g != null && (scheme = uriM19243g.getScheme()) != null) {
            Iterator<Protocol> it = Protocol.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(next.getValue(), scheme)) {
                    break;
                }
            }
            Protocol protocol = next;
            if (protocol != null) {
                return protocol;
            }
        }
        return Protocol.HTTPS;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f16712f;
    }

    @Override // gh.AbstractC14852e, com.aliexpress.aer.core.network.model.request.Request
    public RetryPolicy getRetryPolicy() {
        C5225a retryPolicy = this.f16710d.getRetryPolicy();
        return new RetryPolicy(retryPolicy.m21327b(), retryPolicy.m21331f(), retryPolicy.m21330e(), retryPolicy.m21328c(), retryPolicy.m21329d());
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Task getTask() {
        switch (a.f16714a[this.f16710d.getMethod().ordinal()]) {
            case 1:
                return new Task.Get(null, 1, null);
            case 2:
                return new Task.Post(m19242f(this.f16710d.getBody()));
            case 3:
                return new Task.Put(m19242f(this.f16710d.getBody()));
            case 4:
                return new Task.Delete(m19242f(this.f16710d.getBody()));
            case 5:
                return new Task.Patch(m19242f(this.f16710d.getBody()));
            case 6:
                return Task.Options.INSTANCE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // gh.AbstractC14852e, com.aliexpress.aer.core.network.model.request.Request
    public long getTimeout() {
        return this.f16709c;
    }
}
