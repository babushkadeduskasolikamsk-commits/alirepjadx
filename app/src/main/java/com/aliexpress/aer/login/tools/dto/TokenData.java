package com.aliexpress.aer.login.tools.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/dto/TokenData;", "", "accessToken", "", "accessTokenTimeout", "", "refreshToken", "refreshTokenTimeout", "<init>", "(Ljava/lang/String;JLjava/lang/String;J)V", "getAccessToken", "()Ljava/lang/String;", "getAccessTokenTimeout", "()J", "getRefreshToken", "getRefreshTokenTimeout", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TokenData {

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

    public TokenData(@NotNull String accessToken, long j11, @NotNull String refreshToken, long j12) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        this.accessToken = accessToken;
        this.accessTokenTimeout = j11;
        this.refreshToken = refreshToken;
        this.refreshTokenTimeout = j12;
    }

    public static /* synthetic */ TokenData copy$default(TokenData tokenData, String str, long j11, String str2, long j12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = tokenData.accessToken;
        }
        if ((i11 & 2) != 0) {
            j11 = tokenData.accessTokenTimeout;
        }
        if ((i11 & 4) != 0) {
            str2 = tokenData.refreshToken;
        }
        if ((i11 & 8) != 0) {
            j12 = tokenData.refreshTokenTimeout;
        }
        String str3 = str2;
        return tokenData.copy(str, j11, str3, j12);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAccessTokenTimeout() {
        return this.accessTokenTimeout;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* renamed from: component4, reason: from getter */
    public final long getRefreshTokenTimeout() {
        return this.refreshTokenTimeout;
    }

    @NotNull
    public final TokenData copy(@NotNull String accessToken, long accessTokenTimeout, @NotNull String refreshToken, long refreshTokenTimeout) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        return new TokenData(accessToken, accessTokenTimeout, refreshToken, refreshTokenTimeout);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) other;
        return Intrinsics.areEqual(this.accessToken, tokenData.accessToken) && this.accessTokenTimeout == tokenData.accessTokenTimeout && Intrinsics.areEqual(this.refreshToken, tokenData.refreshToken) && this.refreshTokenTimeout == tokenData.refreshTokenTimeout;
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    public final long getAccessTokenTimeout() {
        return this.accessTokenTimeout;
    }

    @NotNull
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final long getRefreshTokenTimeout() {
        return this.refreshTokenTimeout;
    }

    public int hashCode() {
        return (((((this.accessToken.hashCode() * 31) + AbstractC0051k.m126a(this.accessTokenTimeout)) * 31) + this.refreshToken.hashCode()) * 31) + AbstractC0051k.m126a(this.refreshTokenTimeout);
    }

    @NotNull
    public String toString() {
        return "TokenData(accessToken=" + this.accessToken + ", accessTokenTimeout=" + this.accessTokenTimeout + ", refreshToken=" + this.refreshToken + ", refreshTokenTimeout=" + this.refreshTokenTimeout + ")";
    }
}
