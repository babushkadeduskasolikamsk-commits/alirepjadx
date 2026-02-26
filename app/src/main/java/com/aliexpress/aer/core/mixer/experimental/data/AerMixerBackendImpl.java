package com.aliexpress.aer.core.mixer.experimental.data;

import ad.InterfaceC0180a;
import android.net.Uri;
import android.os.SystemClock;
import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.core.network.pojo.Result;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import ge0.C14820b;
import gh.AbstractC14850c;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import ki.C17775a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import p185ed.InterfaceC14221a;
import p364kf.C17759a;
import p555rh.C20819c;
import ph.AbstractC20193g;
import ph.AbstractC20196j;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import ru.aliexpress.mixer.experimental.data.dataSources.FusionNetworkException;
import ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20918b;
import ru.aliexpress.mobile.performance.AbstractC21011s;
import ru.aliexpress.mobile.performance.InterfaceC20987c0;
import s30.C21415i;

/* loaded from: classes.dex */
public final class AerMixerBackendImpl implements InterfaceC20918b {

    /* renamed from: a */
    public static final C4955a f17523a = new C4955a(null);

    /* renamed from: b */
    public static final MixerRequestMeta.C20899a f17524b = new MixerRequestMeta.C20899a("Accept", MimeType.JSON);

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl$a */
    public static final class C4955a {
        public /* synthetic */ C4955a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4955a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl$b */
    public static final class C4956b extends AbstractC14850c {

        /* renamed from: d */
        public final Class f17525d;

        /* renamed from: e */
        public final Task f17526e;

        /* renamed from: com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl$b$a */
        public static final class a implements Function1 {

            /* renamed from: com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl$b$a$a, reason: collision with other inner class name */
            public static final class C23550a implements Function1 {

                /* renamed from: a */
                public final /* synthetic */ RequestBuilder f17527a;

                public C23550a(RequestBuilder requestBuilder) {
                    this.f17527a = requestBuilder;
                }

                /* renamed from: a */
                public final void m20529a(C20819c options) {
                    Intrinsics.checkNotNullParameter(options, "$this$options");
                    this.f17527a.getOptionsStorage().m66669b(Options.UNIQUE);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m20529a((C20819c) obj);
                    return Unit.INSTANCE;
                }
            }

            /* renamed from: a */
            public final void m20528a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.options(new C23550a(configure));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20528a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl$b$b */
        public static final class b implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ Uri f17528a;

            /* renamed from: com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl$b$b$a */
            public static final class a implements Function0 {

                /* renamed from: a */
                public final /* synthetic */ Uri f17529a;

                public a(Uri uri) {
                    this.f17529a = uri;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    String path = this.f17529a.getPath();
                    Intrinsics.checkNotNull(path);
                    return path;
                }
            }

            public b(Uri uri) {
                this.f17528a = uri;
            }

            /* renamed from: a */
            public final void m20530a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new a(this.f17528a));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20530a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public C4956b(AerMixerBackendImpl aerMixerBackendImpl, Uri uri, Map map, MixerRequestMeta mixerRequestMeta) {
            m52098a(new b(uri));
            AbstractC20193g.m64672i(this, aerMixerBackendImpl.m20524m(uri));
            AbstractC20193g.m64668e(this, map);
            m52098a(new a());
            this.f17525d = Unit.class;
            this.f17526e = AbstractC20196j.m64683h(this, mixerRequestMeta.m66884j().name(), mixerRequestMeta.m66881g());
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f17525d;
        }

        @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
        public Task getTask() {
            return this.f17526e;
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl$c */
    public static final class C4957c implements InterfaceC0180a {

        /* renamed from: a */
        public final long f17530a = SystemClock.elapsedRealtime();

        /* renamed from: b */
        public final Class f17531b = String.class;

        /* renamed from: c */
        public final int f17532c;

        /* renamed from: d */
        public final Map f17533d;

        /* renamed from: e */
        public final String f17534e;

        /* renamed from: f */
        public final Method f17535f;

        /* renamed from: g */
        public final Object f17536g;

        /* renamed from: h */
        public final String f17537h;

        /* renamed from: i */
        public InterfaceC14221a f17538i;

        /* renamed from: com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl$c$a */
        public static final class a implements InterfaceC14221a {

            /* renamed from: b */
            public final /* synthetic */ AerMixerBackendImpl f17540b;

            /* renamed from: c */
            public final /* synthetic */ MixerRequestMeta f17541c;

            /* renamed from: d */
            public final /* synthetic */ Continuation f17542d;

            public a(AerMixerBackendImpl aerMixerBackendImpl, MixerRequestMeta mixerRequestMeta, Continuation continuation) {
                this.f17540b = aerMixerBackendImpl;
                this.f17541c = mixerRequestMeta;
                this.f17542d = continuation;
            }

            @Override // p185ed.InterfaceC14221a
            /* renamed from: a */
            public void mo17466a(AERBusinessResult result) throws FusionNetworkException {
                Intrinsics.checkNotNullParameter(result, "result");
                try {
                    this.f17540b.m20526o(this.f17541c, SystemClock.elapsedRealtime() - C4957c.this.f17530a);
                    Object data = result.getData();
                    if (data instanceof Exception) {
                        throw new FusionNetworkException(Integer.valueOf(result.getResponseCode()), ((Exception) data).getMessage(), (Throwable) data);
                    }
                    Continuation continuation = this.f17542d;
                    Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) data;
                    Map<String, String> responseHeaders = result.getResponseHeaders();
                    if (responseHeaders == null) {
                        responseHeaders = MapsKt.emptyMap();
                    }
                    continuation.resumeWith(Result.m74317constructorimpl(new C14820b(str, responseHeaders)));
                } catch (Exception e11) {
                    AerMixerBackendImpl aerMixerBackendImpl = this.f17540b;
                    C21415i c21415iM68740b = C21415i.m68740b();
                    Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
                    aerMixerBackendImpl.m20525n(c21415iM68740b, e11);
                    Continuation continuation2 = this.f17542d;
                    Result.Companion companion = Result.INSTANCE;
                    continuation2.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(e11)));
                }
            }
        }

        public C4957c(Map map, Uri uri, MixerRequestMeta mixerRequestMeta, AerMixerBackendImpl aerMixerBackendImpl, Continuation continuation) {
            this.f17533d = map;
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.f17534e = string;
            this.f17535f = mixerRequestMeta.m66884j() == MixerRequestMeta.Method.POST ? Method.POST : Method.GET;
            this.f17536g = mixerRequestMeta.m66881g();
            UUID uuidRandomUUID = UUID.randomUUID();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(uri);
            sb2.append(uuidRandomUUID);
            this.f17537h = sb2.toString();
            this.f17538i = new a(aerMixerBackendImpl, mixerRequestMeta, continuation);
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Object getBody() {
            return this.f17536g;
        }

        @Override // ad.InterfaceC0180a
        public int getBusinessId() {
            return this.f17532c;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public CachePolicy getCachePolicy() {
            return InterfaceC0180a.a.m602a(this);
        }

        @Override // ad.InterfaceC0180a
        public InterfaceC14221a getCallback() {
            return this.f17538i;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Map getHeaders() {
            return this.f17533d;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getKey() {
            return this.f17537h;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Method getMethod() {
            return this.f17535f;
        }

        @Override // ad.InterfaceC0180a
        public Class getResponseClass() {
            return this.f17531b;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public C5225a getRetryPolicy() {
            return InterfaceC0180a.a.m603b(this);
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getUrl() {
            return this.f17534e;
        }

        @Override // ad.InterfaceC0180a
        public void setCallback(InterfaceC14221a interfaceC14221a) {
            this.f17538i = interfaceC14221a;
        }
    }

    @Override // ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20918b
    /* renamed from: a */
    public Object mo20516a(MixerRequestMeta mixerRequestMeta, Continuation continuation) {
        return m20523l(mixerRequestMeta, m20518g(mixerRequestMeta), new MixerRequestMeta.C20899a[0], continuation);
    }

    @Override // ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20918b
    /* renamed from: b */
    public Object mo20517b(MixerRequestMeta mixerRequestMeta, String str, Continuation continuation) {
        Uri uriM20518g = m20518g(mixerRequestMeta);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(uriM20518g.getScheme());
        builder.authority(uriM20518g.getAuthority());
        builder.appendPath("widget");
        builder.appendQueryParameter(CommonUrlParts.UUID, str);
        Uri uriBuild = builder.build();
        Intrinsics.checkNotNull(uriBuild);
        String string = uriM20518g.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return m20523l(mixerRequestMeta, uriBuild, new MixerRequestMeta.C20899a[]{new MixerRequestMeta.C20899a("Aer-Url", string)}, continuation);
    }

    /* renamed from: g */
    public final Uri m20518g(MixerRequestMeta mixerRequestMeta) {
        if (mixerRequestMeta.m66880f() == null) {
            mixerRequestMeta.m66886l(C17775a.f52774a.m57927a());
        }
        String strM66879e = mixerRequestMeta.m66879e();
        if (strM66879e == null) {
            throw new NullPointerException("MixerRequestMeta.baseUrl must not be null");
        }
        Uri.Builder builderBuildUpon = Uri.parse(strM66879e).buildUpon();
        for (MixerRequestMeta.C20899a c20899a : mixerRequestMeta.m66878d()) {
            builderBuildUpon.appendQueryParameter(c20899a.m66892a(), c20899a.m66893b());
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20519h(com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r7, ru.aliexpress.mixer.data.MixerRequestMeta r8, android.net.Uri r9, java.util.Map r10, kotlin.coroutines.Continuation r11) throws java.lang.Exception {
        /*
            r6 = this;
            boolean r0 = r11 instanceof com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl$handleNewNetworkLayer$1
            if (r0 == 0) goto L13
            r0 = r11
            com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl$handleNewNetworkLayer$1 r0 = (com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl$handleNewNetworkLayer$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl$handleNewNetworkLayer$1 r0 = new com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl$handleNewNetworkLayer$1
            r0.<init>(r6, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            long r7 = r0.J$0
            java.lang.Object r9 = r0.L$0
            ru.aliexpress.mixer.data.MixerRequestMeta r9 = (ru.aliexpress.mixer.data.MixerRequestMeta) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto L53
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.throwOnFailure(r11)
            gh.c r9 = r6.m20521j(r8, r9, r10)
            long r10 = android.os.SystemClock.elapsedRealtime()
            r0.L$0 = r8
            r0.J$0 = r10
            r0.label = r3
            java.lang.Object r7 = r7.m19228g(r9, r0)
            if (r7 != r1) goto L4f
            return r1
        L4f:
            r9 = r8
            r4 = r10
            r11 = r7
            r7 = r4
        L53:
            com.aliexpress.aer.core.network.pojo.Response r11 = (com.aliexpress.aer.core.network.pojo.Response) r11
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r0 = r0 - r7
            r6.m20526o(r9, r0)
            com.aliexpress.aer.core.network.pojo.Raw r7 = r11.getRaw()
            int r7 = r7.getNetworkCode()
            com.aliexpress.aer.core.network.pojo.Result r8 = r11.getResult()     // Catch: java.lang.Exception -> L87
            boolean r9 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Error     // Catch: java.lang.Exception -> L87
            if (r9 != 0) goto L91
            boolean r7 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Success     // Catch: java.lang.Exception -> L87
            if (r7 == 0) goto L89
            ge0.b r7 = new ge0.b     // Catch: java.lang.Exception -> L87
            com.aliexpress.aer.core.network.pojo.Raw r8 = r11.getRaw()     // Catch: java.lang.Exception -> L87
            java.lang.String r8 = r8.getBody()     // Catch: java.lang.Exception -> L87
            com.aliexpress.aer.core.network.pojo.Raw r9 = r11.getRaw()     // Catch: java.lang.Exception -> L87
            java.util.Map r9 = r9.getHeaders()     // Catch: java.lang.Exception -> L87
            r7.<init>(r8, r9)     // Catch: java.lang.Exception -> L87
            return r7
        L87:
            r7 = move-exception
            goto L98
        L89:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L87
            java.lang.String r8 = "Error or success expected"
            r7.<init>(r8)     // Catch: java.lang.Exception -> L87
            throw r7     // Catch: java.lang.Exception -> L87
        L91:
            com.aliexpress.aer.core.network.pojo.Result$Error r8 = (com.aliexpress.aer.core.network.pojo.Result.Error) r8     // Catch: java.lang.Exception -> L87
            ru.aliexpress.mixer.experimental.data.dataSources.FusionNetworkException r7 = r6.m20527p(r8, r7)     // Catch: java.lang.Exception -> L87
            throw r7     // Catch: java.lang.Exception -> L87
        L98:
            s30.i r8 = s30.C21415i.m68740b()
            java.lang.String r9 = "getInstance(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
            r6.m20525n(r8, r7)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl.m20519h(com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat, ru.aliexpress.mixer.data.MixerRequestMeta, android.net.Uri, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i */
    public final Object m20520i(ClientCompat clientCompat, MixerRequestMeta mixerRequestMeta, Uri uri, Map map, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        clientCompat.m19229h(m20522k(mixerRequestMeta, uri, safeContinuation, map));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* renamed from: j */
    public final AbstractC14850c m20521j(MixerRequestMeta mixerRequestMeta, Uri uri, Map map) {
        return new C4956b(this, uri, map, mixerRequestMeta);
    }

    /* renamed from: k */
    public final InterfaceC0180a m20522k(MixerRequestMeta mixerRequestMeta, Uri uri, Continuation continuation, Map map) {
        return new C4957c(map, uri, mixerRequestMeta, this, continuation);
    }

    /* renamed from: l */
    public final Object m20523l(MixerRequestMeta mixerRequestMeta, Uri uri, MixerRequestMeta.C20899a[] c20899aArr, Continuation continuation) {
        ClientCompat clientCompatM19235a = AbstractC4595a.m19235a(C4603d.f16735t.m19281d());
        List<MixerRequestMeta.C20899a> listPlus = CollectionsKt.plus((Collection<? extends MixerRequestMeta.C20899a>) CollectionsKt.plus((Collection) mixerRequestMeta.m66877c(), (Object[]) c20899aArr), f17524b);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listPlus, 10)), 16));
        for (MixerRequestMeta.C20899a c20899a : listPlus) {
            Pair pairM57998to = TuplesKt.m57998to(c20899a.m66892a(), c20899a.m66893b());
            linkedHashMap.put(pairM57998to.getFirst(), pairM57998to.getSecond());
        }
        return C17759a.m57868v0() ? m20519h(clientCompatM19235a, mixerRequestMeta, uri, linkedHashMap, continuation) : m20520i(clientCompatM19235a, mixerRequestMeta, uri, linkedHashMap, continuation);
    }

    /* renamed from: m */
    public final Map m20524m(Uri uri) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        ArrayList arrayList = new ArrayList();
        for (String str : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str);
            Pair pairM57998to = queryParameter != null ? TuplesKt.m57998to(str, queryParameter) : null;
            if (pairM57998to != null) {
                arrayList.add(pairM57998to);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    /* renamed from: n */
    public final void m20525n(C21415i c21415i, Exception exc) {
        if ((exc instanceof ConnectException) || (exc instanceof SocketTimeoutException) || (exc instanceof UnknownHostException)) {
            return;
        }
        c21415i.m68743e(exc);
    }

    /* renamed from: o */
    public final void m20526o(MixerRequestMeta mixerRequestMeta, long j11) {
        InterfaceC20987c0.a.m67296b(AbstractC21011s.m67327a(), "server_response_time", StringsKt.removePrefix(mixerRequestMeta.m66885k(), (CharSequence) "/"), null, j11, 4, null);
    }

    /* renamed from: p */
    public final FusionNetworkException m20527p(Result.Error error, int i11) {
        String str;
        boolean z11 = error instanceof Result.Error.ReadError;
        if (z11) {
            str = "Read error";
        } else if (error instanceof Result.Error.DeserializationError) {
            str = "Deserialization error";
        } else if (error instanceof Result.Error.HasErrorObject) {
            str = "Has error object: " + ((Result.Error.HasErrorObject) error).getError();
        } else if (error instanceof Result.Error.NotSuccessful) {
            str = "Not successful";
        } else {
            if (!(error instanceof Result.Error.SomethingWentWrong)) {
                throw new NoWhenBranchMatchedException();
            }
            str = "Something went wrong";
        }
        return new FusionNetworkException(Integer.valueOf(i11), str, z11 ? ((Result.Error.ReadError) error).getReason() : error instanceof Result.Error.SomethingWentWrong ? ((Result.Error.SomethingWentWrong) error).getReason() : null);
    }
}
