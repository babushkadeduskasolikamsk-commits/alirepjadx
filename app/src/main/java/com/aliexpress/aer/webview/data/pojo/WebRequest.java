package com.aliexpress.aer.webview.data.pojo;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B/\u0012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003JB\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0016\b\u0002\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u001f\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/webview/data/pojo/WebRequest;", "T", "", "headers", "", "", AgooConstants.MESSAGE_BODY, "method", "<init>", "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/String;)V", "getHeaders", "()Ljava/util/Map;", "getBody", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getMethod", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/String;)Lcom/aliexpress/aer/webview/data/pojo/WebRequest;", "equals", "", "other", "hashCode", "", "toString", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class WebRequest<T> {

    @Nullable
    private final T body;

    @Nullable
    private final Map<String, String> headers;

    @NotNull
    private final String method;

    public WebRequest(@Nullable Map<String, String> map, @Nullable T t11, @NotNull String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.headers = map;
        this.body = t11;
        this.method = method;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebRequest copy$default(WebRequest webRequest, Map map, Object obj, String str, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            map = webRequest.headers;
        }
        if ((i11 & 2) != 0) {
            obj = webRequest.body;
        }
        if ((i11 & 4) != 0) {
            str = webRequest.method;
        }
        return webRequest.copy(map, obj, str);
    }

    @Nullable
    public final Map<String, String> component1() {
        return this.headers;
    }

    @Nullable
    public final T component2() {
        return this.body;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    public final WebRequest<T> copy(@Nullable Map<String, String> headers, @Nullable T body, @NotNull String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        return new WebRequest<>(headers, body, method);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebRequest)) {
            return false;
        }
        WebRequest webRequest = (WebRequest) other;
        return Intrinsics.areEqual(this.headers, webRequest.headers) && Intrinsics.areEqual(this.body, webRequest.body) && Intrinsics.areEqual(this.method, webRequest.method);
    }

    @Nullable
    public final T getBody() {
        return this.body;
    }

    @Nullable
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }

    public int hashCode() {
        Map<String, String> map = this.headers;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        T t11 = this.body;
        return ((iHashCode + (t11 != null ? t11.hashCode() : 0)) * 31) + this.method.hashCode();
    }

    @NotNull
    public String toString() {
        return "WebRequest(headers=" + this.headers + ", body=" + this.body + ", method=" + this.method + ")";
    }
}
