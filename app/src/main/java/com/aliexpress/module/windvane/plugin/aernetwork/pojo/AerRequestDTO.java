package com.aliexpress.module.windvane.plugin.aernetwork.pojo;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003JW\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\"\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R$\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/module/windvane/plugin/aernetwork/pojo/AerRequestDTO;", "", "path", "", "method", "headers", "", AgooConstants.MESSAGE_BODY, "queryParams", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Object;Ljava/util/Map;)V", "getPath", "()Ljava/lang/String;", "getMethod", "getHeaders", "()Ljava/util/Map;", "getBody", "()Ljava/lang/Object;", "getQueryParams", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "module-windvane_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AerRequestDTO {

    @SerializedName(AgooConstants.MESSAGE_BODY)
    @Nullable
    private final Object body;

    @SerializedName("headers")
    @NotNull
    private final Map<String, String> headers;

    @SerializedName("method")
    @NotNull
    private final String method;

    @SerializedName("path")
    @NotNull
    private final String path;

    @SerializedName("queryParams")
    @Nullable
    private final Map<String, String> queryParams;

    public AerRequestDTO() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ AerRequestDTO copy$default(AerRequestDTO aerRequestDTO, String str, String str2, Map map, Object obj, Map map2, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            str = aerRequestDTO.path;
        }
        if ((i11 & 2) != 0) {
            str2 = aerRequestDTO.method;
        }
        if ((i11 & 4) != 0) {
            map = aerRequestDTO.headers;
        }
        if ((i11 & 8) != 0) {
            obj = aerRequestDTO.body;
        }
        if ((i11 & 16) != 0) {
            map2 = aerRequestDTO.queryParams;
        }
        Map map3 = map2;
        Map map4 = map;
        return aerRequestDTO.copy(str, str2, map4, obj, map3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.headers;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Object getBody() {
        return this.body;
    }

    @Nullable
    public final Map<String, String> component5() {
        return this.queryParams;
    }

    @NotNull
    public final AerRequestDTO copy(@NotNull String path, @NotNull String method, @NotNull Map<String, String> headers, @Nullable Object body, @Nullable Map<String, String> queryParams) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new AerRequestDTO(path, method, headers, body, queryParams);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AerRequestDTO)) {
            return false;
        }
        AerRequestDTO aerRequestDTO = (AerRequestDTO) other;
        return Intrinsics.areEqual(this.path, aerRequestDTO.path) && Intrinsics.areEqual(this.method, aerRequestDTO.method) && Intrinsics.areEqual(this.headers, aerRequestDTO.headers) && Intrinsics.areEqual(this.body, aerRequestDTO.body) && Intrinsics.areEqual(this.queryParams, aerRequestDTO.queryParams);
    }

    @Nullable
    public final Object getBody() {
        return this.body;
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    @Nullable
    public final Map<String, String> getQueryParams() {
        return this.queryParams;
    }

    public int hashCode() {
        int iHashCode = ((((this.path.hashCode() * 31) + this.method.hashCode()) * 31) + this.headers.hashCode()) * 31;
        Object obj = this.body;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Map<String, String> map = this.queryParams;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AerRequestDTO(path=" + this.path + ", method=" + this.method + ", headers=" + this.headers + ", body=" + this.body + ", queryParams=" + this.queryParams + ")";
    }

    public AerRequestDTO(@NotNull String path, @NotNull String method, @NotNull Map<String, String> headers, @Nullable Object obj, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.path = path;
        this.method = method;
        this.headers = headers;
        this.body = obj;
        this.queryParams = map;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ AerRequestDTO(java.lang.String r2, java.lang.String r3, java.util.Map r4, java.lang.Object r5, java.util.Map r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L6
            java.lang.String r2 = ""
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lc
            java.lang.String r3 = "GET"
        Lc:
            r8 = r7 & 4
            if (r8 == 0) goto L14
            java.util.Map r4 = kotlin.collections.MapsKt.emptyMap()
        L14:
            r8 = r7 & 8
            r0 = 0
            if (r8 == 0) goto L1a
            r5 = r0
        L1a:
            r7 = r7 & 16
            if (r7 == 0) goto L25
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L2b
        L25:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L2b:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.windvane.plugin.aernetwork.pojo.AerRequestDTO.<init>(java.lang.String, java.lang.String, java.util.Map, java.lang.Object, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
