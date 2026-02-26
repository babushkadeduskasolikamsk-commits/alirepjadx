package com.aliexpress.aer.webview.domain.usecase;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.DataType;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.core.network.pojo.Raw;
import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.webview.data.pojo.B64EncodedFile;
import com.aliexpress.aer.webview.data.pojo.Headers;
import com.aliexpress.aer.webview.data.pojo.WebRequest;
import com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import fo.C14530l;
import gh.AbstractC14850c;
import gh.AbstractC14852e;
import io.C16834j;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18384i;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19729s;
import okhttp3.C19767v;
import okhttp3.C19768w;
import okio.C19781e;
import p248go.C14936a;
import p461oh.C19668d;
import p555rh.C20818b;
import p555rh.C20819c;
import p815zg.InterfaceC23407a;
import ph.AbstractC20193g;
import ph.AbstractC20196j;
import ph.C20195i;

/* loaded from: classes4.dex */
public final class ShouldInterceptRequest2 implements InterfaceC7565v {

    /* renamed from: h */
    public static final C7537a f23396h = new C7537a(null);

    /* renamed from: a */
    public final AndroidJavaScriptBridge f23397a;

    /* renamed from: b */
    public final C16834j f23398b;

    /* renamed from: c */
    public final C14936a f23399c;

    /* renamed from: d */
    public final C7562s f23400d;

    /* renamed from: e */
    public final InterfaceC23407a f23401e;

    /* renamed from: f */
    public final Function1 f23402f;

    /* renamed from: g */
    public final C7553j f23403g;

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2$a */
    public static final class C7537a {
        public /* synthetic */ C7537a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7537a() {
        }
    }

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2$b */
    public static final class C7538b implements Function1 {

        /* renamed from: a */
        public final /* synthetic */ Uri f23404a;

        /* renamed from: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2$b$a */
        public static final class a implements Function0 {

            /* renamed from: a */
            public final /* synthetic */ Uri f23405a;

            public a(Uri uri) {
                this.f23405a = uri;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Domain invoke() {
                return new Domain.Unknown(String.valueOf(this.f23405a.getHost()));
            }
        }

        public C7538b(Uri uri) {
            this.f23404a = uri;
        }

        /* renamed from: a */
        public final void m28585a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.domain(new a(this.f23404a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m28585a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2$c */
    public static final class C7539c implements Function1 {

        /* renamed from: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2$c$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f23406a;

            public a(RequestBuilder requestBuilder) {
                this.f23406a = requestBuilder;
            }

            /* renamed from: a */
            public final void m28588a(C20818b interceptors) {
                Intrinsics.checkNotNullParameter(interceptors, "$this$interceptors");
                this.f23406a.getInterceptorStorage().m66667b(C14530l.f42920a);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m28588a((C20818b) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m28587a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.interceptors(new a(configure));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m28587a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2$d */
    public static final class C7540d implements Function1 {

        /* renamed from: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2$d$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f23407a;

            public a(RequestBuilder requestBuilder) {
                this.f23407a = requestBuilder;
            }

            /* renamed from: a */
            public final void m28590a(C20819c options) {
                Intrinsics.checkNotNullParameter(options, "$this$options");
                this.f23407a.getOptionsStorage().m66669b(Options.UNIQUE);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m28590a((C20819c) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m28589a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.options(new a(configure));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m28589a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2$e */
    public static final class C7541e implements Function1 {

        /* renamed from: a */
        public final /* synthetic */ Uri f23408a;

        /* renamed from: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2$e$a */
        public static final class a implements Function0 {

            /* renamed from: a */
            public final /* synthetic */ Uri f23409a;

            public a(Uri uri) {
                this.f23409a = uri;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String path = this.f23409a.getPath();
                return path == null ? "" : path;
            }
        }

        public C7541e(Uri uri) {
            this.f23408a = uri;
        }

        /* renamed from: a */
        public final void m28591a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a(this.f23408a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m28591a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2$f */
    public static final class C7542f extends AbstractC14850c {

        /* renamed from: d */
        public final Class f23410d;

        /* renamed from: e */
        public final Task f23411e;

        public C7542f(Class cls, ShouldInterceptRequest2 shouldInterceptRequest2, Map map, AbstractC19771z abstractC19771z, String str) {
            this.f23410d = cls;
            this.f23411e = shouldInterceptRequest2.m28572f(this, map, abstractC19771z, str);
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f23410d;
        }

        @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
        public Task getTask() {
            return this.f23411e;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2$g */
    public static final class C7543g extends InputStream {
        @Override // java.io.InputStream
        public int read() {
            return -1;
        }
    }

    public ShouldInterceptRequest2(AndroidJavaScriptBridge jsBridge, C16834j postUrlPageProcessor, C14936a analyticsService, C7562s rewriteUrl, InterfaceC23407a client, Function1 function1) {
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        Intrinsics.checkNotNullParameter(postUrlPageProcessor, "postUrlPageProcessor");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(rewriteUrl, "rewriteUrl");
        Intrinsics.checkNotNullParameter(client, "client");
        this.f23397a = jsBridge;
        this.f23398b = postUrlPageProcessor;
        this.f23399c = analyticsService;
        this.f23400d = rewriteUrl;
        this.f23401e = client;
        this.f23402f = function1;
        this.f23403g = new C7553j();
    }

    /* renamed from: p */
    public static /* synthetic */ Response m28569p(ShouldInterceptRequest2 shouldInterceptRequest2, String str, String str2, Headers headers, AbstractC19771z abstractC19771z, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            abstractC19771z = null;
        }
        return shouldInterceptRequest2.m28581o(str, str2, headers, abstractC19771z);
    }

    @Override // com.aliexpress.aer.webview.domain.usecase.InterfaceC7565v
    /* renamed from: a */
    public WebResourceResponse mo28560a(WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Function1 function1 = this.f23402f;
        if (function1 != null) {
            function1.invoke("onStartInvoke");
        }
        Headers headersBuild = new Headers.Builder().addLowPriorityHeaders(request.getRequestHeaders()).build();
        C16834j c16834j = this.f23398b;
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AbstractC19771z abstractC19771zM55711a = c16834j.m55711a(string);
        if (StringsKt.equals$default(request.getUrl().getPath(), "/favicon.ico", false, 2, null)) {
            return new WebResourceResponse("image/png", null, null);
        }
        C7553j c7553j = this.f23403g;
        Uri url = request.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        if (!c7553j.m28609a(url)) {
            return null;
        }
        C7562s c7562s = this.f23400d;
        String string2 = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) c7562s.m28626a(string2), new String[]{"(~)"}, false, 0, 6, (Object) null);
        return listSplit$default.size() == 3 ? m28583r(request, headersBuild, listSplit$default) : m28584s(request, headersBuild, listSplit$default, abstractC19771zM55711a);
    }

    /* renamed from: d */
    public final AbstractC14850c m28570d(String str, String str2, AbstractC19771z abstractC19771z, Map map, Class cls) {
        Uri uri = Uri.parse(str);
        C7542f c7542f = new C7542f(cls, this, map, abstractC19771z, str2);
        c7542f.m52098a(new C7538b(uri));
        c7542f.m52098a(new C7541e(uri));
        c7542f.m52098a(new C7539c());
        c7542f.m52098a(new C7540d());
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
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((String) entry.getValue()).length() > 0) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        AbstractC20193g.m64672i(c7542f, linkedHashMap2);
        AbstractC20193g.m64668e(c7542f, map);
        return c7542f;
    }

    /* renamed from: e */
    public final C19768w m28571e(AbstractC19771z abstractC19771z) {
        try {
            Type typeM44864e = new TypeToken<Map<String, ? extends String>>() { // from class: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2$createMultipartBody$token$1
            }.m44864e();
            C19781e c19781e = new C19781e();
            abstractC19771z.writeTo(c19781e);
            Unit unit = Unit.INSTANCE;
            Map map = (Map) new Gson().m44586o(c19781e.m63801U(), typeM44864e);
            C19768w.a aVar = new C19768w.a(null, 1, null);
            aVar.m63561f(C19767v.f58299g.m63552a(MimeType.MULTIPART_FORM));
            Intrinsics.checkNotNull(map);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "file") && !Intrinsics.areEqual(entry.getKey(), "fileName")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                aVar.m63556a((String) entry2.getKey(), (String) entry2.getValue());
            }
            Object obj = map.get("file");
            Intrinsics.checkNotNull(obj);
            B64EncodedFile b64EncodedFile = new B64EncodedFile((String) obj, (String) map.get("fileName"));
            aVar.m63557b("file", b64EncodedFile.getName(), b64EncodedFile.toRequestBody$module_aer_webview_release());
            return aVar.m63560e();
        } catch (Exception e11) {
            this.f23399c.m52292c("Failed to parse multipart body", e11);
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: f */
    public final Task m28572f(AbstractC14852e abstractC14852e, Map map, AbstractC19771z abstractC19771z, String str) {
        DataType.RequestBody requestBody;
        if (m28578l(map)) {
            C19768w c19768wM28571e = abstractC19771z != null ? m28571e(abstractC19771z) : null;
            new C20195i();
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            switch (upperCase.hashCode()) {
                case -531492226:
                    if (upperCase.equals("OPTIONS")) {
                        return AbstractC20196j.m64679d(abstractC14852e);
                    }
                    break;
                case 70454:
                    if (upperCase.equals("GET")) {
                        requestBody = c19768wM28571e != null ? new DataType.RequestBody(c19768wM28571e) : null;
                        return requestBody != null ? new Task.Get(requestBody) : AbstractC20196j.m64677b(abstractC14852e);
                    }
                    break;
                case 79599:
                    if (upperCase.equals("PUT")) {
                        requestBody = c19768wM28571e != null ? new DataType.RequestBody(c19768wM28571e) : null;
                        if (requestBody != null) {
                            return new Task.Put(requestBody);
                        }
                        throw new IllegalArgumentException("DataType can't be null with PUT");
                    }
                    break;
                case 2461856:
                    if (upperCase.equals("POST")) {
                        requestBody = c19768wM28571e != null ? new DataType.RequestBody(c19768wM28571e) : null;
                        if (requestBody != null) {
                            return new Task.Post(requestBody);
                        }
                        throw new IllegalArgumentException("DataType can't be null with POST");
                    }
                    break;
                case 75900968:
                    if (upperCase.equals("PATCH")) {
                        requestBody = c19768wM28571e != null ? new DataType.RequestBody(c19768wM28571e) : null;
                        if (requestBody != null) {
                            return new Task.Patch(requestBody);
                        }
                        throw new IllegalArgumentException("DataType can't be null with PATCH");
                    }
                    break;
                case 2012838315:
                    if (upperCase.equals("DELETE")) {
                        DataType.RequestBody requestBody2 = c19768wM28571e != null ? new DataType.RequestBody(c19768wM28571e) : null;
                        if (requestBody2 != null) {
                            return new Task.Delete(requestBody2);
                        }
                        new C20195i();
                        return new Task.Delete(null, null, 2, null);
                    }
                    break;
            }
            throw new IllegalArgumentException("There is no method like " + str);
        }
        if (abstractC19771z != null) {
            new C20195i();
            String upperCase2 = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            switch (upperCase2.hashCode()) {
                case -531492226:
                    if (upperCase2.equals("OPTIONS")) {
                        return AbstractC20196j.m64679d(abstractC14852e);
                    }
                    break;
                case 70454:
                    if (upperCase2.equals("GET")) {
                        return new Task.Get(new DataType.RequestBody(abstractC19771z));
                    }
                    break;
                case 79599:
                    if (upperCase2.equals("PUT")) {
                        return new Task.Put(new DataType.RequestBody(abstractC19771z));
                    }
                    break;
                case 2461856:
                    if (upperCase2.equals("POST")) {
                        return new Task.Post(new DataType.RequestBody(abstractC19771z));
                    }
                    break;
                case 75900968:
                    if (upperCase2.equals("PATCH")) {
                        return new Task.Patch(new DataType.RequestBody(abstractC19771z));
                    }
                    break;
                case 2012838315:
                    if (upperCase2.equals("DELETE")) {
                        return new Task.Delete(new DataType.RequestBody(abstractC19771z));
                    }
                    break;
            }
            throw new IllegalArgumentException("There is no method like " + str);
        }
        new C20195i();
        String upperCase3 = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
        switch (upperCase3.hashCode()) {
            case -531492226:
                if (upperCase3.equals("OPTIONS")) {
                    return AbstractC20196j.m64679d(abstractC14852e);
                }
                break;
            case 70454:
                if (upperCase3.equals("GET")) {
                    return AbstractC20196j.m64677b(abstractC14852e);
                }
                break;
            case 79599:
                if (upperCase3.equals("PUT")) {
                    throw new IllegalArgumentException("DataType can't be null with PUT");
                }
                break;
            case 2461856:
                if (upperCase3.equals("POST")) {
                    throw new IllegalArgumentException("DataType can't be null with POST");
                }
                break;
            case 75900968:
                if (upperCase3.equals("PATCH")) {
                    throw new IllegalArgumentException("DataType can't be null with PATCH");
                }
                break;
            case 2012838315:
                if (upperCase3.equals("DELETE")) {
                    new C20195i();
                    return new Task.Delete(null, null, 2, null);
                }
                break;
        }
        throw new IllegalArgumentException("There is no method like " + str);
    }

    /* renamed from: g */
    public final InputStream m28573g() {
        return new C7543g();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
    
        if (r2.equals("application") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003e, code lost:
    
        if (r2.equals("video") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0047, code lost:
    
        if (r2.equals("image") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0050, code lost:
    
        if (r2.equals("audio") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0057, code lost:
    
        return r1.m62891a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005e, code lost:
    
        if (r2.equals("text") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0061, code lost:
    
        r6 = r6.getRaw().getBody().getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "getBytes(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0077, code lost:
    
        return new java.io.ByteArrayInputStream(r6);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.InputStream m28574h(com.aliexpress.aer.core.network.pojo.Response r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L14
            com.aliexpress.aer.core.network.pojo.Raw r1 = r6.getRaw()
            if (r1 == 0) goto L14
            okhttp3.a0 r1 = r1.getOkResponse()
            if (r1 == 0) goto L14
            okhttp3.b0 r1 = r1.m62859a()
            goto L15
        L14:
            r1 = r0
        L15:
            if (r1 == 0) goto L22
            okhttp3.v r2 = r1.mo29880h()
            if (r2 == 0) goto L22
            java.lang.String r2 = r2.m63551h()
            goto L23
        L22:
            r2 = r0
        L23:
            java.lang.String r3 = "getBytes(...)"
            if (r2 == 0) goto L78
            int r4 = r2.hashCode()
            switch(r4) {
                case 3556653: goto L58;
                case 93166550: goto L4a;
                case 100313435: goto L41;
                case 112202875: goto L38;
                case 1554253136: goto L2f;
                default: goto L2e;
            }
        L2e:
            goto L78
        L2f:
            java.lang.String r1 = "application"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L61
            goto L78
        L38:
            java.lang.String r4 = "video"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L53
            goto L78
        L41:
            java.lang.String r4 = "image"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L53
            goto L78
        L4a:
            java.lang.String r4 = "audio"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L53
            goto L78
        L53:
            java.io.InputStream r6 = r1.m62891a()
            return r6
        L58:
            java.lang.String r1 = "text"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L61
            goto L78
        L61:
            com.aliexpress.aer.core.network.pojo.Raw r6 = r6.getRaw()
            java.lang.String r6 = r6.getBody()
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            byte[] r6 = r6.getBytes(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r3)
            r1.<init>(r6)
            return r1
        L78:
            if (r6 == 0) goto L95
            com.aliexpress.aer.core.network.pojo.Raw r6 = r6.getRaw()
            if (r6 == 0) goto L95
            java.lang.String r6 = r6.getBody()
            if (r6 == 0) goto L95
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            byte[] r6 = r6.getBytes(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r3)
            r1.<init>(r6)
            return r1
        L95:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2.m28574h(com.aliexpress.aer.core.network.pojo.Response):java.io.InputStream");
    }

    /* renamed from: i */
    public final String m28575i(C19687a0 c19687a0) {
        C19729s c19729sM62868n;
        String strM63262b;
        List listSplit$default;
        String str;
        List listSplit$default2;
        String str2;
        if (c19687a0 == null || (c19729sM62868n = c19687a0.m62868n()) == null || (strM63262b = c19729sM62868n.m63262b(Headers.HEADER_KEY_CONTENT_TYPE)) == null || (listSplit$default = StringsKt.split$default((CharSequence) strM63262b, new String[]{FixedSizeBlockingDeque.SEPERATOR_1}, false, 0, 6, (Object) null)) == null) {
            return Constants.ENCODING;
        }
        if (listSplit$default.size() <= 1) {
            listSplit$default = null;
        }
        if (listSplit$default == null || (str = (String) listSplit$default.get(1)) == null || (listSplit$default2 = StringsKt.split$default((CharSequence) str, new String[]{"="}, false, 0, 6, (Object) null)) == null) {
            return Constants.ENCODING;
        }
        List list = listSplit$default2.size() > 1 ? listSplit$default2 : null;
        return (list == null || (str2 = (String) list.get(1)) == null) ? Constants.ENCODING : str2;
    }

    /* renamed from: j */
    public final String m28576j(C19687a0 c19687a0) {
        C19729s c19729sM62868n;
        String strM63262b;
        List listSplit$default;
        String str;
        return (c19687a0 == null || (c19729sM62868n = c19687a0.m62868n()) == null || (strM63262b = c19729sM62868n.m63262b(Headers.HEADER_KEY_CONTENT_TYPE)) == null || (listSplit$default = StringsKt.split$default((CharSequence) strM63262b, new String[]{FixedSizeBlockingDeque.SEPERATOR_1}, false, 0, 6, (Object) null)) == null || (str = (String) listSplit$default.get(0)) == null) ? "text/html" : str;
    }

    /* renamed from: k */
    public final WebResourceResponse m28577k(WebResourceRequest webResourceRequest) {
        Headers.Companion companion = Headers.INSTANCE;
        String headerValue = new Headers.Builder().addLowPriorityHeaders(webResourceRequest.getRequestHeaders()).build().getHeaderValue(Headers.HEADER_KEY_ORIGIN);
        if (headerValue == null) {
            headerValue = "https://aliexpress.ru";
        }
        return new WebResourceResponse(MimeType.TEXT, Constants.ENCODING, 200, "OK", companion.getCORSHeadersMap(headerValue), null);
    }

    /* renamed from: l */
    public final boolean m28578l(Map map) {
        String lowerCase;
        Object obj;
        String string;
        if (map == null || (obj = map.get(Headers.HEADER_KEY_CONTENT_TYPE)) == null || (string = obj.toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        String lowerCase2 = MimeType.MULTIPART_FORM.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return Intrinsics.areEqual(lowerCase, lowerCase2);
    }

    /* renamed from: m */
    public final Response m28579m(String str, AbstractC19771z abstractC19771z) {
        return (Response) AbstractC18384i.m58950b(null, new ShouldInterceptRequest2$makePostUrlRequest$response$1(this, m28570d(str, "POST", abstractC19771z, new Headers.Builder().build().toMap(), Unit.class), null), 1, null);
    }

    /* renamed from: n */
    public final Response m28580n(String str, String str2, Headers headers) {
        WebRequest webRequestM28932h = this.f23397a.m28932h(str2);
        Intrinsics.checkNotNull(webRequestM28932h);
        Headers headersBuild = new Headers.Builder().addLowPriorityHeaders(headers.toMap()).addHeaders(webRequestM28932h.getHeaders()).build();
        String method = webRequestM28932h.getMethod();
        AbstractC19771z.a aVar = AbstractC19771z.Companion;
        String str3 = (String) webRequestM28932h.getBody();
        if (str3 == null) {
            str3 = "";
        }
        return (Response) AbstractC18384i.m58950b(null, new ShouldInterceptRequest2$makeProxyFetchRequest$response$1(this, m28570d(str, method, AbstractC19771z.a.m63680i(aVar, str3, null, 1, null), headersBuild.toMap(), Unit.class), null), 1, null);
    }

    /* renamed from: o */
    public final Response m28581o(String str, String str2, Headers headers, AbstractC19771z abstractC19771z) {
        return (Response) AbstractC18384i.m58950b(null, new ShouldInterceptRequest2$makeUsualRequest$response$1(this, m28570d(str, str2, abstractC19771z, new Headers.Builder().addLowPriorityHeaders(headers.toMap()).build().toMap(), Unit.class), null), 1, null);
    }

    /* renamed from: q */
    public final WebResourceResponse m28582q(C19687a0 c19687a0, InputStream inputStream, Headers headers) {
        int iM62863g;
        if (c19687a0 == null || (300 <= (iM62863g = c19687a0.m62863g()) && iM62863g < 400)) {
            this.f23399c.m52291b(new Exception("Response is null or redirect with code 300..399: " + c19687a0));
            WebResourceResponse webResourceResponse = new WebResourceResponse(m28576j(c19687a0), m28575i(c19687a0), 555, "Unexpected error", MapsKt.emptyMap(), m28573g());
            Function1 function1 = this.f23402f;
            if (function1 != null) {
                function1.invoke("makeWebResourceResponse");
            }
            return webResourceResponse;
        }
        String strM28576j = m28576j(c19687a0);
        String strM28575i = m28575i(c19687a0);
        int iM62863g2 = c19687a0.m62863g();
        String strM62869s = c19687a0.m62869s();
        if (StringsKt.isBlank(strM62869s)) {
            strM62869s = "OK";
        }
        String str = strM62869s;
        Headers.Builder builderAddHeaders = new Headers.Builder().addHeaders(MapsKt.toMap(c19687a0.m62868n()));
        String headerValue = headers.getHeaderValue(Headers.HEADER_KEY_ORIGIN);
        if (headerValue == null) {
            headerValue = "https://aliexpress.ru";
        }
        WebResourceResponse webResourceResponse2 = new WebResourceResponse(strM28576j, strM28575i, iM62863g2, str, builderAddHeaders.addCORSHeaders(headerValue).build().toMap(), inputStream);
        Function1 function12 = this.f23402f;
        if (function12 != null) {
            function12.invoke("makeWebResourceResponse");
        }
        return webResourceResponse2;
    }

    /* renamed from: r */
    public final WebResourceResponse m28583r(WebResourceRequest webResourceRequest, Headers headers, List list) {
        Response responseM28580n;
        Raw raw;
        if (Intrinsics.areEqual(webResourceRequest.getMethod(), "OPTIONS")) {
            return m28577k(webResourceRequest);
        }
        C19687a0 okResponse = null;
        if (Intrinsics.areEqual(headers.getHeaderValue(Headers.HEADER_KEY_ACCEPT), "text/event-stream")) {
            return null;
        }
        String str = (String) list.get(0);
        String str2 = (String) list.get(1);
        try {
            try {
                responseM28580n = m28580n(str + ((String) list.get(2)), str2, headers);
            } catch (Exception e11) {
                this.f23399c.m52292c("Some error appeared while processing request [" + webResourceRequest.getUrl() + "]", e11);
                this.f23397a.m28930f(str2);
                responseM28580n = null;
            }
            if (responseM28580n != null && (raw = responseM28580n.getRaw()) != null) {
                okResponse = raw.getOkResponse();
            }
            return m28582q(okResponse, m28574h(responseM28580n), headers);
        } finally {
            this.f23397a.m28930f(str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.webkit.WebResourceResponse m28584s(android.webkit.WebResourceRequest r10, com.aliexpress.aer.webview.data.pojo.Headers r11, java.util.List r12, okhttp3.AbstractC19771z r13) {
        /*
            r9 = this;
            java.lang.String r0 = r10.getMethod()
            java.lang.String r1 = "POST"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r1 = 0
            if (r0 == 0) goto L10
            if (r13 != 0) goto L10
            return r1
        L10:
            java.lang.String r0 = "accept"
            java.lang.String r0 = r11.getHeaderValue(r0)
            java.lang.String r2 = "text/event-stream"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L1f
            return r1
        L1f:
            int r0 = r12.size()     // Catch: java.lang.Exception -> L80
            r2 = 1
            if (r0 == r2) goto L58
            go.a r13 = r9.f23399c     // Catch: java.lang.Exception -> L53
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L53
            int r12 = r12.size()     // Catch: java.lang.Exception -> L53
            int r12 = r12 - r2
            android.net.Uri r2 = r10.getUrl()     // Catch: java.lang.Exception -> L53
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L53
            r3.<init>()     // Catch: java.lang.Exception -> L53
            java.lang.String r4 = "Url contains one or more than two `(~)` characters: "
            r3.append(r4)     // Catch: java.lang.Exception -> L53
            r3.append(r12)     // Catch: java.lang.Exception -> L53
            java.lang.String r12 = " characters in url: "
            r3.append(r12)     // Catch: java.lang.Exception -> L53
            r3.append(r2)     // Catch: java.lang.Exception -> L53
            java.lang.String r12 = r3.toString()     // Catch: java.lang.Exception -> L53
            r0.<init>(r12)     // Catch: java.lang.Exception -> L53
            r13.m52291b(r0)     // Catch: java.lang.Exception -> L53
            return r1
        L53:
            r0 = move-exception
            r12 = r0
            r2 = r9
            r5 = r11
            goto L84
        L58:
            r0 = 0
            java.lang.Object r12 = r12.get(r0)     // Catch: java.lang.Exception -> L80
            r3 = r12
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L80
            if (r13 == 0) goto L69
            com.aliexpress.aer.core.network.pojo.Response r10 = r9.m28579m(r3, r13)     // Catch: java.lang.Exception -> L53
            r2 = r9
            r5 = r11
            goto La4
        L69:
            java.lang.String r4 = r10.getMethod()     // Catch: java.lang.Exception -> L80
            java.lang.String r12 = "getMethod(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r12)     // Catch: java.lang.Exception -> L80
            r7 = 8
            r8 = 0
            r6 = 0
            r2 = r9
            r5 = r11
            com.aliexpress.aer.core.network.pojo.Response r10 = m28569p(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L7d
            goto La4
        L7d:
            r0 = move-exception
        L7e:
            r12 = r0
            goto L84
        L80:
            r0 = move-exception
            r2 = r9
            r5 = r11
            goto L7e
        L84:
            go.a r11 = r2.f23399c
            android.net.Uri r10 = r10.getUrl()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r0 = "Some error appeared while processing request ["
            r13.append(r0)
            r13.append(r10)
            java.lang.String r10 = "]"
            r13.append(r10)
            java.lang.String r10 = r13.toString()
            r11.m52292c(r10, r12)
            r10 = r1
        La4:
            if (r10 == 0) goto Lb0
            com.aliexpress.aer.core.network.pojo.Raw r11 = r10.getRaw()
            if (r11 == 0) goto Lb0
            okhttp3.a0 r1 = r11.getOkResponse()
        Lb0:
            java.io.InputStream r10 = r9.m28574h(r10)
            android.webkit.WebResourceResponse r10 = r9.m28582q(r1, r10, r5)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2.m28584s(android.webkit.WebResourceRequest, com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders, java.util.List, okhttp3.z):android.webkit.WebResourceResponse");
    }

    public /* synthetic */ ShouldInterceptRequest2(AndroidJavaScriptBridge androidJavaScriptBridge, C16834j c16834j, C14936a c14936a, C7562s c7562s, InterfaceC23407a interfaceC23407a, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(androidJavaScriptBridge, c16834j, c14936a, c7562s, (i11 & 16) != 0 ? C19668d.f57656a.m62792c() : interfaceC23407a, (i11 & 32) != 0 ? null : function1);
    }
}
