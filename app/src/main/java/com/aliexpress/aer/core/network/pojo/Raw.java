package com.aliexpress.aer.core.network.pojo;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JL\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0010R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0012R\u001f\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010\u0014¨\u0006%"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/pojo/Raw;", "", "", "networkCode", "", AgooConstants.MESSAGE_BODY, "", "headers", "Lokhttp3/a0;", "Lcom/aliexpress/aer/core/network/network/OkResponse;", "okResponse", "<init>", "(ILjava/lang/String;Ljava/util/Map;Lokhttp3/a0;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/Map;", "component4", "()Lokhttp3/a0;", "copy", "(ILjava/lang/String;Ljava/util/Map;Lokhttp3/a0;)Lcom/aliexpress/aer/core/network/pojo/Raw;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getNetworkCode", "Ljava/lang/String;", "getBody", "Ljava/util/Map;", "getHeaders", "Lokhttp3/a0;", "getOkResponse", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final /* data */ class Raw {

    @NotNull
    private final String body;

    @NotNull
    private final Map<String, String> headers;
    private final int networkCode;

    @Nullable
    private final C19687a0 okResponse;

    public Raw(int i11, @NotNull String body, @NotNull Map<String, String> headers, @Nullable C19687a0 c19687a0) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.networkCode = i11;
        this.body = body;
        this.headers = headers;
        this.okResponse = c19687a0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Raw copy$default(Raw raw, int i11, String str, Map map, C19687a0 c19687a0, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = raw.networkCode;
        }
        if ((i12 & 2) != 0) {
            str = raw.body;
        }
        if ((i12 & 4) != 0) {
            map = raw.headers;
        }
        if ((i12 & 8) != 0) {
            c19687a0 = raw.okResponse;
        }
        return raw.copy(i11, str, map, c19687a0);
    }

    /* renamed from: component1, reason: from getter */
    public final int getNetworkCode() {
        return this.networkCode;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.headers;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final C19687a0 getOkResponse() {
        return this.okResponse;
    }

    @NotNull
    public final Raw copy(int networkCode, @NotNull String body, @NotNull Map<String, String> headers, @Nullable C19687a0 okResponse) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new Raw(networkCode, body, headers, okResponse);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Raw)) {
            return false;
        }
        Raw raw = (Raw) other;
        return this.networkCode == raw.networkCode && Intrinsics.areEqual(this.body, raw.body) && Intrinsics.areEqual(this.headers, raw.headers) && Intrinsics.areEqual(this.okResponse, raw.okResponse);
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final int getNetworkCode() {
        return this.networkCode;
    }

    @Nullable
    public final C19687a0 getOkResponse() {
        return this.okResponse;
    }

    public int hashCode() {
        int iHashCode = ((((this.networkCode * 31) + this.body.hashCode()) * 31) + this.headers.hashCode()) * 31;
        C19687a0 c19687a0 = this.okResponse;
        return iHashCode + (c19687a0 == null ? 0 : c19687a0.hashCode());
    }

    @NotNull
    public String toString() {
        return "Raw(networkCode=" + this.networkCode + ", body=" + this.body + ", headers=" + this.headers + ", okResponse=" + this.okResponse + ")";
    }
}
