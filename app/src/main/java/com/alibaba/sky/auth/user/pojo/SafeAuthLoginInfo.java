package com.alibaba.sky.auth.user.pojo;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003JY\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, m57991d2 = {"Lcom/alibaba/sky/auth/user/pojo/SafeAuthLoginInfo;", "Ljava/io/Serializable;", "aliId", "", "accountId", "accessToken", "accessTokenTimeout", "", "refreshToken", "refreshTokenTimeout", "authorizedTimeLocal", "userInfo", "Lcom/alibaba/sky/auth/user/pojo/UserInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JJLcom/alibaba/sky/auth/user/pojo/UserInfo;)V", "getAliId", "()Ljava/lang/String;", "getAccountId", "getAccessToken", "getAccessTokenTimeout", "()J", "getRefreshToken", "getRefreshTokenTimeout", "getAuthorizedTimeLocal", "setAuthorizedTimeLocal", "(J)V", "getUserInfo", "()Lcom/alibaba/sky/auth/user/pojo/UserInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "SkyAuth_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SafeAuthLoginInfo implements Serializable {

    @NotNull
    private final String accessToken;
    private final long accessTokenTimeout;

    @NotNull
    private final String accountId;

    @NotNull
    private final String aliId;
    private long authorizedTimeLocal;

    @NotNull
    private final String refreshToken;
    private final long refreshTokenTimeout;

    @NotNull
    private final UserInfo userInfo;

    public SafeAuthLoginInfo(@NotNull String aliId, @NotNull String accountId, @NotNull String accessToken, long j11, @NotNull String refreshToken, long j12, long j13, @NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(aliId, "aliId");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.aliId = aliId;
        this.accountId = accountId;
        this.accessToken = accessToken;
        this.accessTokenTimeout = j11;
        this.refreshToken = refreshToken;
        this.refreshTokenTimeout = j12;
        this.authorizedTimeLocal = j13;
        this.userInfo = userInfo;
    }

    public static /* synthetic */ SafeAuthLoginInfo copy$default(SafeAuthLoginInfo safeAuthLoginInfo, String str, String str2, String str3, long j11, String str4, long j12, long j13, UserInfo userInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = safeAuthLoginInfo.aliId;
        }
        if ((i11 & 2) != 0) {
            str2 = safeAuthLoginInfo.accountId;
        }
        if ((i11 & 4) != 0) {
            str3 = safeAuthLoginInfo.accessToken;
        }
        if ((i11 & 8) != 0) {
            j11 = safeAuthLoginInfo.accessTokenTimeout;
        }
        if ((i11 & 16) != 0) {
            str4 = safeAuthLoginInfo.refreshToken;
        }
        if ((i11 & 32) != 0) {
            j12 = safeAuthLoginInfo.refreshTokenTimeout;
        }
        if ((i11 & 64) != 0) {
            j13 = safeAuthLoginInfo.authorizedTimeLocal;
        }
        if ((i11 & 128) != 0) {
            userInfo = safeAuthLoginInfo.userInfo;
        }
        UserInfo userInfo2 = userInfo;
        String str5 = str4;
        long j14 = j11;
        String str6 = str3;
        return safeAuthLoginInfo.copy(str, str2, str6, j14, str5, j12, j13, userInfo2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAliId() {
        return this.aliId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getAccountId() {
        return this.accountId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* renamed from: component4, reason: from getter */
    public final long getAccessTokenTimeout() {
        return this.accessTokenTimeout;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* renamed from: component6, reason: from getter */
    public final long getRefreshTokenTimeout() {
        return this.refreshTokenTimeout;
    }

    /* renamed from: component7, reason: from getter */
    public final long getAuthorizedTimeLocal() {
        return this.authorizedTimeLocal;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    @NotNull
    public final SafeAuthLoginInfo copy(@NotNull String aliId, @NotNull String accountId, @NotNull String accessToken, long accessTokenTimeout, @NotNull String refreshToken, long refreshTokenTimeout, long authorizedTimeLocal, @NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(aliId, "aliId");
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        return new SafeAuthLoginInfo(aliId, accountId, accessToken, accessTokenTimeout, refreshToken, refreshTokenTimeout, authorizedTimeLocal, userInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SafeAuthLoginInfo)) {
            return false;
        }
        SafeAuthLoginInfo safeAuthLoginInfo = (SafeAuthLoginInfo) other;
        return Intrinsics.areEqual(this.aliId, safeAuthLoginInfo.aliId) && Intrinsics.areEqual(this.accountId, safeAuthLoginInfo.accountId) && Intrinsics.areEqual(this.accessToken, safeAuthLoginInfo.accessToken) && this.accessTokenTimeout == safeAuthLoginInfo.accessTokenTimeout && Intrinsics.areEqual(this.refreshToken, safeAuthLoginInfo.refreshToken) && this.refreshTokenTimeout == safeAuthLoginInfo.refreshTokenTimeout && this.authorizedTimeLocal == safeAuthLoginInfo.authorizedTimeLocal && Intrinsics.areEqual(this.userInfo, safeAuthLoginInfo.userInfo);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    public final long getAccessTokenTimeout() {
        return this.accessTokenTimeout;
    }

    @NotNull
    public final String getAccountId() {
        return this.accountId;
    }

    @NotNull
    public final String getAliId() {
        return this.aliId;
    }

    public final long getAuthorizedTimeLocal() {
        return this.authorizedTimeLocal;
    }

    @NotNull
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final long getRefreshTokenTimeout() {
        return this.refreshTokenTimeout;
    }

    @NotNull
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        return (((((((((((((this.aliId.hashCode() * 31) + this.accountId.hashCode()) * 31) + this.accessToken.hashCode()) * 31) + AbstractC0051k.m126a(this.accessTokenTimeout)) * 31) + this.refreshToken.hashCode()) * 31) + AbstractC0051k.m126a(this.refreshTokenTimeout)) * 31) + AbstractC0051k.m126a(this.authorizedTimeLocal)) * 31) + this.userInfo.hashCode();
    }

    public final void setAuthorizedTimeLocal(long j11) {
        this.authorizedTimeLocal = j11;
    }

    @NotNull
    public String toString() {
        return "SafeAuthLoginInfo(aliId=" + this.aliId + ", accountId=" + this.accountId + ", accessToken=" + this.accessToken + ", accessTokenTimeout=" + this.accessTokenTimeout + ", refreshToken=" + this.refreshToken + ", refreshTokenTimeout=" + this.refreshTokenTimeout + ", authorizedTimeLocal=" + this.authorizedTimeLocal + ", userInfo=" + this.userInfo + ")";
    }

    public /* synthetic */ SafeAuthLoginInfo(String str, String str2, String str3, long j11, String str4, long j12, long j13, UserInfo userInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, str3, j11, str4, j12, (i11 & 64) != 0 ? 0L : j13, userInfo);
    }
}
