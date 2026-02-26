package com.aliexpress.aer.webview.data.pojo;

import com.aliexpress.aer.core.utils.C5291c;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.C19729s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001a¨\u0006\u001d"}, m57991d2 = {"Lcom/aliexpress/aer/webview/data/pojo/AerWebViewHeaders;", "", "<init>", "()V", "", "", "headers", "", "addHeaders", "(Ljava/util/Map;)V", "addXManAuthHeader", Headers.HEADER_KEY_ORIGIN, "addCORSHeaders", "(Ljava/lang/String;)V", "headerName", "getHeaderValue", "(Ljava/lang/String;)Ljava/lang/String;", "Lokhttp3/s;", "toHeaders", "()Lokhttp3/s;", "toMap", "()Ljava/util/Map;", "", "toMutableMap", "toString", "()Ljava/lang/String;", "Ljava/util/Map;", "Companion", "Builder", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAerWebViewHeaders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerWebViewHeaders.kt\ncom/aliexpress/aer/webview/data/pojo/AerWebViewHeaders\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,147:1\n216#2,2:148\n*S KotlinDebug\n*F\n+ 1 AerWebViewHeaders.kt\ncom/aliexpress/aer/webview/data/pojo/AerWebViewHeaders\n*L\n38#1:148,2\n*E\n"})
/* renamed from: com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders, reason: from toString */
/* loaded from: classes4.dex */
public final class Headers {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String HEADER_KEY_ACCEPT = "accept";

    @NotNull
    public static final String HEADER_KEY_ACCESS_CONTROL_ALLOW_CREDENTIALS = "access-control-allow-credentials";

    @NotNull
    public static final String HEADER_KEY_ACCESS_CONTROL_ALLOW_HEADERS = "access-control-allow-headers";

    @NotNull
    public static final String HEADER_KEY_ACCESS_CONTROL_ALLOW_METHODS = "access-control-allow-methods";

    @NotNull
    public static final String HEADER_KEY_ACCESS_CONTROL_ALLOW_ORIGIN = "access-control-allow-origin";

    @NotNull
    public static final String HEADER_KEY_CONTENT_TYPE = "content-type";

    @NotNull
    public static final String HEADER_KEY_ORIGIN = "origin";

    @NotNull
    public static final String HEADER_KEY_XMAN_AUTH = "x-aer-force-session-provider";

    @NotNull
    public static final String HEADER_VALUE_XMAN_AUTH = "xman";

    /* renamed from: headers, reason: from kotlin metadata and from toString */
    @NotNull
    private final Map<String, String> headersMap;

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\t\u001a\u00020\u00002\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bJ\u001c\u0010\f\u001a\u00020\u00002\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bJ\u0016\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\u0012R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/webview/data/pojo/AerWebViewHeaders$Builder;", "", "<init>", "()V", "lowPriorityHeaders", "", "", "highPriorityHeaders", Headers.HEADER_KEY_ORIGIN, "addLowPriorityHeaders", "headers", "", "addHeaders", "addHeader", "headerName", "headerValue", "addCORSHeaders", "build", "Lcom/aliexpress/aer/webview/data/pojo/AerWebViewHeaders;", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nAerWebViewHeaders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerWebViewHeaders.kt\ncom/aliexpress/aer/webview/data/pojo/AerWebViewHeaders$Builder\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n216#2,2:148\n216#2,2:150\n1#3:152\n*S KotlinDebug\n*F\n+ 1 AerWebViewHeaders.kt\ncom/aliexpress/aer/webview/data/pojo/AerWebViewHeaders$Builder\n*L\n71#1:148,2\n81#1:150,2\n*E\n"})
    /* renamed from: com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders$Builder */
    public static final class Builder {

        @Nullable
        private String origin;

        @NotNull
        private final Map<String, String> lowPriorityHeaders = new LinkedHashMap();

        @NotNull
        private final Map<String, String> highPriorityHeaders = new LinkedHashMap();

        @NotNull
        public final Builder addCORSHeaders(@NotNull String origin) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            this.origin = origin;
            return this;
        }

        @NotNull
        public final Builder addHeader(@NotNull String headerName, @NotNull String headerValue) {
            Intrinsics.checkNotNullParameter(headerName, "headerName");
            Intrinsics.checkNotNullParameter(headerValue, "headerValue");
            Map<String, String> map = this.highPriorityHeaders;
            String lowerCase = headerName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            map.put(lowerCase, headerValue);
            return this;
        }

        @NotNull
        public final Builder addHeaders(@Nullable Map<String, String> headers) {
            if (headers != null) {
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    Map<String, String> map = this.highPriorityHeaders;
                    String lowerCase = entry.getKey().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    map.put(lowerCase, entry.getValue());
                }
            }
            return this;
        }

        @NotNull
        public final Builder addLowPriorityHeaders(@Nullable Map<String, String> headers) {
            if (headers != null) {
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    Map<String, String> map = this.lowPriorityHeaders;
                    String lowerCase = entry.getKey().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    map.put(lowerCase, entry.getValue());
                }
            }
            return this;
        }

        @NotNull
        public final Headers build() {
            Headers headers = new Headers(null);
            headers.addHeaders(this.lowPriorityHeaders);
            headers.addHeaders(this.highPriorityHeaders);
            String str = this.origin;
            if (str != null) {
                headers.addCORSHeaders(str);
            }
            headers.addXManAuthHeader();
            return headers;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/webview/data/pojo/AerWebViewHeaders$Companion;", "", "<init>", "()V", "HEADER_KEY_XMAN_AUTH", "", "HEADER_VALUE_XMAN_AUTH", "HEADER_KEY_ACCESS_CONTROL_ALLOW_ORIGIN", "HEADER_KEY_ACCESS_CONTROL_ALLOW_METHODS", "HEADER_KEY_ACCESS_CONTROL_ALLOW_CREDENTIALS", "HEADER_KEY_ACCESS_CONTROL_ALLOW_HEADERS", "HEADER_KEY_ORIGIN", "HEADER_KEY_CONTENT_TYPE", "HEADER_KEY_ACCEPT", "getCORSHeadersMap", "", Headers.HEADER_KEY_ORIGIN, "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* renamed from: com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders$Companion, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Map<String, String> getCORSHeadersMap(@NotNull String origin) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{Headers.HEADER_KEY_ACCESS_CONTROL_ALLOW_ORIGIN, Headers.HEADER_KEY_ACCESS_CONTROL_ALLOW_METHODS, Headers.HEADER_KEY_CONTENT_TYPE});
            linkedHashMap.put(Headers.HEADER_KEY_ACCESS_CONTROL_ALLOW_ORIGIN, origin);
            linkedHashMap.put(Headers.HEADER_KEY_ACCESS_CONTROL_ALLOW_CREDENTIALS, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            linkedHashMap.put(Headers.HEADER_KEY_ACCESS_CONTROL_ALLOW_HEADERS, CollectionsKt.joinToString$default(listListOf, ",", null, null, 0, null, null, 62, null));
            return linkedHashMap;
        }

        private Companion() {
        }
    }

    public /* synthetic */ Headers(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addCORSHeaders(String origin) {
        addHeaders(INSTANCE.getCORSHeadersMap(origin));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addHeaders(Map<String, String> headers) {
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                Map<String, String> map = this.headersMap;
                String lowerCase = entry.getKey().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                map.put(lowerCase, entry.getValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addXManAuthHeader() {
        if (C5291c.m21533p().m21498c()) {
            Map<String, String> map = this.headersMap;
            String lowerCase = HEADER_KEY_XMAN_AUTH.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            map.put(lowerCase, HEADER_VALUE_XMAN_AUTH);
        }
    }

    @Nullable
    public final String getHeaderValue(@NotNull String headerName) {
        Intrinsics.checkNotNullParameter(headerName, "headerName");
        Map<String, String> map = this.headersMap;
        String lowerCase = headerName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return map.get(lowerCase);
    }

    @NotNull
    public final C19729s toHeaders() {
        return C19729s.f58158b.m63287g(this.headersMap);
    }

    @NotNull
    public final Map<String, String> toMap() {
        return MapsKt.toMap(this.headersMap);
    }

    @NotNull
    public final Map<String, String> toMutableMap() {
        return MapsKt.toMutableMap(this.headersMap);
    }

    @NotNull
    public String toString() {
        return "Headers(headersMap=" + this.headersMap + ")";
    }

    private Headers() {
        this.headersMap = new LinkedHashMap();
    }
}
