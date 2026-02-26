package com.aliexpress.aer.tokenInfo;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/aer/tokenInfo/AerTokenData;", "", "", "accessToken", "", "accessTokenTimeout", "refreshToken", "refreshTokenTimeout", "<init>", "(Ljava/lang/String;JLjava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "J", "b", "()J", "c", "d", "module-token-info_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AerTokenData {

    @SerializedName("accessToken")
    @NotNull
    private final String accessToken;

    @SerializedName("accessTokenTimeout")
    private final long accessTokenTimeout;

    @SerializedName("refreshToken")
    @NotNull
    private final String refreshToken;

    @SerializedName("refreshTokenTimeout")
    private final long refreshTokenTimeout;

    public AerTokenData(@NotNull String accessToken, long j11, @NotNull String refreshToken, long j12) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        this.accessToken = accessToken;
        this.accessTokenTimeout = j11;
        this.refreshToken = refreshToken;
        this.refreshTokenTimeout = j12;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* renamed from: b, reason: from getter */
    public final long getAccessTokenTimeout() {
        return this.accessTokenTimeout;
    }

    /* renamed from: c, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* renamed from: d, reason: from getter */
    public final long getRefreshTokenTimeout() {
        return this.refreshTokenTimeout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AerTokenData)) {
            return false;
        }
        AerTokenData aerTokenData = (AerTokenData) other;
        return Intrinsics.areEqual(this.accessToken, aerTokenData.accessToken) && this.accessTokenTimeout == aerTokenData.accessTokenTimeout && Intrinsics.areEqual(this.refreshToken, aerTokenData.refreshToken) && this.refreshTokenTimeout == aerTokenData.refreshTokenTimeout;
    }

    public int hashCode() {
        return (((((this.accessToken.hashCode() * 31) + AbstractC0051k.m126a(this.accessTokenTimeout)) * 31) + this.refreshToken.hashCode()) * 31) + AbstractC0051k.m126a(this.refreshTokenTimeout);
    }

    public String toString() {
        return "AerTokenData(accessToken=" + this.accessToken + ", accessTokenTimeout=" + this.accessTokenTimeout + ", refreshToken=" + this.refreshToken + ", refreshTokenTimeout=" + this.refreshTokenTimeout + ")";
    }
}
