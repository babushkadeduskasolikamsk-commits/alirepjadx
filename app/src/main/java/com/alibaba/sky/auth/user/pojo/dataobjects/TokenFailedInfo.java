package com.alibaba.sky.auth.user.pojo.dataobjects;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003JH\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006 "}, m57991d2 = {"Lcom/alibaba/sky/auth/user/pojo/dataobjects/TokenFailedInfo;", "", "errCode", "", "errMsg", "", "serverErrorCode", "eagleAyeTraceId", "detailMessage", "<init>", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getErrCode", "()I", "getErrMsg", "()Ljava/lang/String;", "getServerErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEagleAyeTraceId", "getDetailMessage", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/alibaba/sky/auth/user/pojo/dataobjects/TokenFailedInfo;", "equals", "", "other", "hashCode", "toString", "SkyAuth_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TokenFailedInfo {

    @Nullable
    private final String detailMessage;

    @Nullable
    private final String eagleAyeTraceId;
    private final int errCode;

    @Nullable
    private final String errMsg;

    @Nullable
    private final Integer serverErrorCode;

    public TokenFailedInfo(int i11, @Nullable String str, @Nullable Integer num, @Nullable String str2, @Nullable String str3) {
        this.errCode = i11;
        this.errMsg = str;
        this.serverErrorCode = num;
        this.eagleAyeTraceId = str2;
        this.detailMessage = str3;
    }

    public static /* synthetic */ TokenFailedInfo copy$default(TokenFailedInfo tokenFailedInfo, int i11, String str, Integer num, String str2, String str3, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = tokenFailedInfo.errCode;
        }
        if ((i12 & 2) != 0) {
            str = tokenFailedInfo.errMsg;
        }
        if ((i12 & 4) != 0) {
            num = tokenFailedInfo.serverErrorCode;
        }
        if ((i12 & 8) != 0) {
            str2 = tokenFailedInfo.eagleAyeTraceId;
        }
        if ((i12 & 16) != 0) {
            str3 = tokenFailedInfo.detailMessage;
        }
        String str4 = str3;
        Integer num2 = num;
        return tokenFailedInfo.copy(i11, str, num2, str2, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getErrCode() {
        return this.errCode;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getErrMsg() {
        return this.errMsg;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getServerErrorCode() {
        return this.serverErrorCode;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getEagleAyeTraceId() {
        return this.eagleAyeTraceId;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getDetailMessage() {
        return this.detailMessage;
    }

    @NotNull
    public final TokenFailedInfo copy(int errCode, @Nullable String errMsg, @Nullable Integer serverErrorCode, @Nullable String eagleAyeTraceId, @Nullable String detailMessage) {
        return new TokenFailedInfo(errCode, errMsg, serverErrorCode, eagleAyeTraceId, detailMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenFailedInfo)) {
            return false;
        }
        TokenFailedInfo tokenFailedInfo = (TokenFailedInfo) other;
        return this.errCode == tokenFailedInfo.errCode && Intrinsics.areEqual(this.errMsg, tokenFailedInfo.errMsg) && Intrinsics.areEqual(this.serverErrorCode, tokenFailedInfo.serverErrorCode) && Intrinsics.areEqual(this.eagleAyeTraceId, tokenFailedInfo.eagleAyeTraceId) && Intrinsics.areEqual(this.detailMessage, tokenFailedInfo.detailMessage);
    }

    @Nullable
    public final String getDetailMessage() {
        return this.detailMessage;
    }

    @Nullable
    public final String getEagleAyeTraceId() {
        return this.eagleAyeTraceId;
    }

    public final int getErrCode() {
        return this.errCode;
    }

    @Nullable
    public final String getErrMsg() {
        return this.errMsg;
    }

    @Nullable
    public final Integer getServerErrorCode() {
        return this.serverErrorCode;
    }

    public int hashCode() {
        int i11 = this.errCode * 31;
        String str = this.errMsg;
        int iHashCode = (i11 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.serverErrorCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.eagleAyeTraceId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.detailMessage;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TokenFailedInfo(errCode=" + this.errCode + ", errMsg=" + this.errMsg + ", serverErrorCode=" + this.serverErrorCode + ", eagleAyeTraceId=" + this.eagleAyeTraceId + ", detailMessage=" + this.detailMessage + ")";
    }
}
