package com.alibaba.sky.auth.user.pojo;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m57991d2 = {"Lcom/alibaba/sky/auth/user/pojo/AuthInfo;", "", "accessToken", "", "accessTokenTimeout", "", "refreshToken", "authorizedTimeLocal", "aliId", "accountId", "<init>", "(Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "SkyAuth_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AuthInfo {

    @JvmField
    @Nullable
    public final String accessToken;

    @JvmField
    public final long accessTokenTimeout;

    @JvmField
    @Nullable
    public final String accountId;

    @JvmField
    @Nullable
    public final String aliId;

    @JvmField
    public long authorizedTimeLocal;

    @JvmField
    @Nullable
    public final String refreshToken;

    public AuthInfo(@Nullable String str, long j11, @Nullable String str2, long j12, @Nullable String str3, @Nullable String str4) {
        this.accessToken = str;
        this.accessTokenTimeout = j11;
        this.refreshToken = str2;
        this.authorizedTimeLocal = j12;
        this.aliId = str3;
        this.accountId = str4;
    }

    public static /* synthetic */ AuthInfo copy$default(AuthInfo authInfo, String str, long j11, String str2, long j12, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = authInfo.accessToken;
        }
        if ((i11 & 2) != 0) {
            j11 = authInfo.accessTokenTimeout;
        }
        if ((i11 & 4) != 0) {
            str2 = authInfo.refreshToken;
        }
        if ((i11 & 8) != 0) {
            j12 = authInfo.authorizedTimeLocal;
        }
        if ((i11 & 16) != 0) {
            str3 = authInfo.aliId;
        }
        if ((i11 & 32) != 0) {
            str4 = authInfo.accountId;
        }
        String str5 = str2;
        return authInfo.copy(str, j11, str5, j12, str3, str4);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAccessTokenTimeout() {
        return this.accessTokenTimeout;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* renamed from: component4, reason: from getter */
    public final long getAuthorizedTimeLocal() {
        return this.authorizedTimeLocal;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getAliId() {
        return this.aliId;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getAccountId() {
        return this.accountId;
    }

    @NotNull
    public final AuthInfo copy(@Nullable String accessToken, long accessTokenTimeout, @Nullable String refreshToken, long authorizedTimeLocal, @Nullable String aliId, @Nullable String accountId) {
        return new AuthInfo(accessToken, accessTokenTimeout, refreshToken, authorizedTimeLocal, aliId, accountId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthInfo)) {
            return false;
        }
        AuthInfo authInfo = (AuthInfo) other;
        return Intrinsics.areEqual(this.accessToken, authInfo.accessToken) && this.accessTokenTimeout == authInfo.accessTokenTimeout && Intrinsics.areEqual(this.refreshToken, authInfo.refreshToken) && this.authorizedTimeLocal == authInfo.authorizedTimeLocal && Intrinsics.areEqual(this.aliId, authInfo.aliId) && Intrinsics.areEqual(this.accountId, authInfo.accountId);
    }

    public int hashCode() {
        String str = this.accessToken;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + AbstractC0051k.m126a(this.accessTokenTimeout)) * 31;
        String str2 = this.refreshToken;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + AbstractC0051k.m126a(this.authorizedTimeLocal)) * 31;
        String str3 = this.aliId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accountId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AuthInfo(accessToken=" + this.accessToken + ", accessTokenTimeout=" + this.accessTokenTimeout + ", refreshToken=" + this.refreshToken + ", authorizedTimeLocal=" + this.authorizedTimeLocal + ", aliId=" + this.aliId + ", accountId=" + this.accountId + ")";
    }

    public /* synthetic */ AuthInfo(String str, long j11, String str2, long j12, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j11, str2, j12, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4);
    }
}
