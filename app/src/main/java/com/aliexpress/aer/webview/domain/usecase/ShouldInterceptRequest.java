package com.aliexpress.aer.webview.domain.usecase;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.aer.webview.data.HttpClient;
import com.aliexpress.aer.webview.data.pojo.B64EncodedFile;
import com.aliexpress.aer.webview.data.pojo.Headers;
import com.aliexpress.aer.webview.data.pojo.WebRequest;
import com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.C16834j;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kc0.C17735f;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.AbstractC19689b0;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19729s;
import okhttp3.C19767v;
import okhttp3.C19768w;
import okhttp3.C19770y;
import p248go.C14936a;

/* loaded from: classes4.dex */
public final class ShouldInterceptRequest implements InterfaceC7565v {

    /* renamed from: h */
    public static final C7535a f23388h = new C7535a(null);

    /* renamed from: a */
    public final HttpClient f23389a;

    /* renamed from: b */
    public final AndroidJavaScriptBridge f23390b;

    /* renamed from: c */
    public final C16834j f23391c;

    /* renamed from: d */
    public final C14936a f23392d;

    /* renamed from: e */
    public final C7562s f23393e;

    /* renamed from: f */
    public final Function1 f23394f;

    /* renamed from: g */
    public final C7553j f23395g;

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest$a */
    public static final class C7535a {
        public /* synthetic */ C7535a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7535a() {
        }
    }

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest$b */
    public static final class C7536b extends InputStream {
        @Override // java.io.InputStream
        public int read() {
            return -1;
        }
    }

    public ShouldInterceptRequest(HttpClient httpClient, AndroidJavaScriptBridge jsBridge, C16834j postUrlPageProcessor, C14936a analyticsService, C7562s rewriteUrl, Function1 function1) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        Intrinsics.checkNotNullParameter(postUrlPageProcessor, "postUrlPageProcessor");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(rewriteUrl, "rewriteUrl");
        this.f23389a = httpClient;
        this.f23390b = jsBridge;
        this.f23391c = postUrlPageProcessor;
        this.f23392d = analyticsService;
        this.f23393e = rewriteUrl;
        this.f23394f = function1;
        this.f23395g = new C7553j();
    }

    /* renamed from: b */
    private final InputStream m28553b() {
        return new C7536b();
    }

    /* renamed from: c */
    private final String m28554c(C19687a0 c19687a0) {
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

    /* renamed from: d */
    private final String m28555d(C19687a0 c19687a0) {
        C19729s c19729sM62868n;
        String strM63262b;
        List listSplit$default;
        String str;
        return (c19687a0 == null || (c19729sM62868n = c19687a0.m62868n()) == null || (strM63262b = c19729sM62868n.m63262b(Headers.HEADER_KEY_CONTENT_TYPE)) == null || (listSplit$default = StringsKt.split$default((CharSequence) strM63262b, new String[]{FixedSizeBlockingDeque.SEPERATOR_1}, false, 0, 6, (Object) null)) == null || (str = (String) listSplit$default.get(0)) == null) ? "text/html" : str;
    }

    /* renamed from: e */
    private final WebResourceResponse m28556e(WebResourceRequest webResourceRequest) {
        Headers.Companion companion = Headers.INSTANCE;
        String headerValue = new Headers.Builder().addLowPriorityHeaders(webResourceRequest.getRequestHeaders()).build().getHeaderValue(Headers.HEADER_KEY_ORIGIN);
        if (headerValue == null) {
            headerValue = "https://aliexpress.ru";
        }
        return new WebResourceResponse(MimeType.TEXT, Constants.ENCODING, 200, "OK", companion.getCORSHeadersMap(headerValue), null);
    }

    /* renamed from: k */
    public static /* synthetic */ C19687a0 m28557k(ShouldInterceptRequest shouldInterceptRequest, String str, String str2, Headers headers, String str3, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str3 = null;
        }
        return shouldInterceptRequest.m28565j(str, str2, headers, str3);
    }

    /* renamed from: m */
    private final WebResourceResponse m28558m(WebResourceRequest webResourceRequest, Headers headers, List list) {
        if (Intrinsics.areEqual(webResourceRequest.getMethod(), "OPTIONS")) {
            return m28556e(webResourceRequest);
        }
        C19687a0 c19687a0M28564i = null;
        if (Intrinsics.areEqual(headers.getHeaderValue(Headers.HEADER_KEY_ACCEPT), "text/event-stream")) {
            return null;
        }
        String str = (String) list.get(0);
        String str2 = (String) list.get(1);
        try {
            try {
                c19687a0M28564i = m28564i(str + ((String) list.get(2)), str2, headers);
            } catch (Exception e11) {
                this.f23392d.m52292c("Some error appeared while processing request [" + webResourceRequest.getUrl() + "]", e11);
            }
            return m28566l(c19687a0M28564i, headers);
        } finally {
            this.f23390b.m28930f(str2);
        }
    }

    /* renamed from: n */
    private final WebResourceResponse m28559n(WebResourceRequest webResourceRequest, Headers headers, List list, AbstractC19771z abstractC19771z) {
        ShouldInterceptRequest shouldInterceptRequest;
        Headers headers2;
        Exception exc;
        C19687a0 c19687a0M28557k;
        C19687a0 c19687a0 = null;
        if ((Intrinsics.areEqual(webResourceRequest.getMethod(), "POST") && abstractC19771z == null) || Intrinsics.areEqual(headers.getHeaderValue(Headers.HEADER_KEY_ACCEPT), "text/event-stream")) {
            return null;
        }
        try {
        } catch (Exception e11) {
            e = e11;
            shouldInterceptRequest = this;
            headers2 = headers;
        }
        try {
        } catch (Exception e12) {
            exc = e12;
            shouldInterceptRequest = this;
            headers2 = headers;
            shouldInterceptRequest.f23392d.m52292c("Some error appeared while processing request [" + webResourceRequest.getUrl() + "]", exc);
            return m28566l(c19687a0, headers2);
        }
        if (list.size() != 1) {
            this.f23392d.m52291b(new IllegalStateException("Url contains one or more than two `(~)` characters: " + (list.size() - 1) + " characters in url: " + webResourceRequest.getUrl()));
            return null;
        }
        String str = (String) list.get(0);
        if (abstractC19771z != null) {
            c19687a0M28557k = m28563h(str, abstractC19771z);
            headers2 = headers;
        } else {
            String method = webResourceRequest.getMethod();
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            shouldInterceptRequest = this;
            headers2 = headers;
            try {
                c19687a0M28557k = m28557k(shouldInterceptRequest, str, method, headers2, null, 8, null);
            } catch (Exception e13) {
                e = e13;
                exc = e;
                shouldInterceptRequest.f23392d.m52292c("Some error appeared while processing request [" + webResourceRequest.getUrl() + "]", exc);
                return m28566l(c19687a0, headers2);
            }
        }
        c19687a0 = c19687a0M28557k;
        return m28566l(c19687a0, headers2);
    }

    @Override // com.aliexpress.aer.webview.domain.usecase.InterfaceC7565v
    /* renamed from: a */
    public WebResourceResponse mo28560a(WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Function1 function1 = this.f23394f;
        if (function1 != null) {
            function1.invoke("onStartInvoke");
        }
        Headers headersBuild = new Headers.Builder().addLowPriorityHeaders(request.getRequestHeaders()).build();
        C16834j c16834j = this.f23391c;
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AbstractC19771z abstractC19771zM55711a = c16834j.m55711a(string);
        if (StringsKt.equals$default(request.getUrl().getPath(), "/favicon.ico", false, 2, null)) {
            return new WebResourceResponse("image/png", null, null);
        }
        C7553j c7553j = this.f23395g;
        Uri url = request.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        if (!c7553j.m28609a(url)) {
            return null;
        }
        C7562s c7562s = this.f23393e;
        String string2 = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) c7562s.m28626a(string2), new String[]{"(~)"}, false, 0, 6, (Object) null);
        return listSplit$default.size() == 3 ? m28558m(request, headersBuild, listSplit$default) : m28559n(request, headersBuild, listSplit$default, abstractC19771zM55711a);
    }

    /* renamed from: f */
    public final boolean m28561f(WebRequest webRequest) {
        return Intrinsics.areEqual(new Headers.Builder().addHeaders(webRequest.getHeaders()).build().getHeaderValue(Headers.HEADER_KEY_CONTENT_TYPE), MimeType.MULTIPART_FORM);
    }

    /* renamed from: g */
    public final AbstractC19771z m28562g(WebRequest webRequest) {
        String str = (String) webRequest.getBody();
        if (str == null) {
            str = "";
        }
        if (m28561f(webRequest)) {
            try {
                Map map = (Map) new Gson().m44586o(str, new TypeToken<Map<String, ? extends String>>() { // from class: com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest$makeFetchRequestBody$token$1
                }.m44864e());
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
                this.f23392d.m52292c("Failed to parse multipart body", e11);
            }
        }
        AbstractC19771z abstractC19771zM63680i = AbstractC19771z.a.m63680i(AbstractC19771z.Companion, str, null, 1, null);
        if (C17735f.m57724b(webRequest.getMethod())) {
            return abstractC19771zM63680i;
        }
        return null;
    }

    /* renamed from: h */
    public final C19687a0 m28563h(String str, AbstractC19771z abstractC19771z) {
        Headers headersBuild = new Headers.Builder().build();
        C19770y.a aVar = new C19770y.a();
        aVar.m63678l(str);
        aVar.m63674h(abstractC19771z);
        aVar.m63672f(headersBuild.toHeaders());
        return this.f23389a.m28485m(aVar.m63668b());
    }

    /* renamed from: i */
    public final C19687a0 m28564i(String str, String str2, Headers headers) {
        WebRequest webRequestM28932h = this.f23390b.m28932h(str2);
        Intrinsics.checkNotNull(webRequestM28932h);
        Headers headersBuild = new Headers.Builder().addLowPriorityHeaders(headers.toMap()).addHeaders(webRequestM28932h.getHeaders()).build();
        C19770y.a aVar = new C19770y.a();
        aVar.m63678l(str);
        aVar.m63673g(webRequestM28932h.getMethod(), m28562g(webRequestM28932h));
        aVar.m63672f(headersBuild.toHeaders());
        return this.f23389a.m28485m(aVar.m63668b());
    }

    /* renamed from: j */
    public final C19687a0 m28565j(String str, String str2, Headers headers, String str3) {
        Headers headersBuild = new Headers.Builder().addLowPriorityHeaders(headers.toMap()).build();
        C19770y.a aVar = new C19770y.a();
        aVar.m63678l(str);
        aVar.m63673g(str2, str3 != null ? AbstractC19771z.a.m63680i(AbstractC19771z.Companion, str3, null, 1, null) : null);
        aVar.m63672f(headersBuild.toHeaders());
        return this.f23389a.m28485m(aVar.m63668b());
    }

    /* renamed from: l */
    public final WebResourceResponse m28566l(C19687a0 c19687a0, Headers headers) {
        int iM62863g;
        if (c19687a0 == null || (300 <= (iM62863g = c19687a0.m62863g()) && iM62863g < 400)) {
            this.f23392d.m52291b(new Exception("Response is null or redirect with code 300..399: " + c19687a0));
            WebResourceResponse webResourceResponse = new WebResourceResponse(m28555d(c19687a0), m28554c(c19687a0), 555, "Unexpected error", MapsKt.emptyMap(), m28553b());
            Function1 function1 = this.f23394f;
            if (function1 != null) {
                function1.invoke("makeWebResourceResponse");
            }
            return webResourceResponse;
        }
        String strM28555d = m28555d(c19687a0);
        String strM28554c = m28554c(c19687a0);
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
        Map<String, String> map = builderAddHeaders.addCORSHeaders(headerValue).build().toMap();
        AbstractC19689b0 abstractC19689b0M62859a = c19687a0.m62859a();
        Intrinsics.checkNotNull(abstractC19689b0M62859a);
        WebResourceResponse webResourceResponse2 = new WebResourceResponse(strM28555d, strM28554c, iM62863g2, str, map, abstractC19689b0M62859a.m62891a());
        Function1 function12 = this.f23394f;
        if (function12 != null) {
            function12.invoke("makeWebResourceResponse");
        }
        return webResourceResponse2;
    }
}
