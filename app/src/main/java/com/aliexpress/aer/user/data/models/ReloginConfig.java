package com.aliexpress.aer.user.data.models;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001c\u001a\u00020\u0003H\u0016J\u0006\u0010\u001d\u001a\u00020\u001eJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\bHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006*"}, m57991d2 = {"Lcom/aliexpress/aer/user/data/models/ReloginConfig;", "Ljava/io/Serializable;", "firstName", "", "accountName", "portraitUrl", "countryNum", "loginType", "", "snsType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", "getAccountName", "setAccountName", "getPortraitUrl", "setPortraitUrl", "getCountryNum", "setCountryNum", "getLoginType", "()I", "setLoginType", "(I)V", "getSnsType", "setSnsType", "toString", "isEmpty", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "SkyAuth_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ReloginConfig implements Serializable {

    @Nullable
    private String accountName;

    @Nullable
    private String countryNum;

    @Nullable
    private String firstName;
    private int loginType;

    @Nullable
    private String portraitUrl;

    @Nullable
    private String snsType;

    public ReloginConfig() {
        this(null, null, null, null, 0, null, 63, null);
    }

    public static /* synthetic */ ReloginConfig copy$default(ReloginConfig reloginConfig, String str, String str2, String str3, String str4, int i11, String str5, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = reloginConfig.firstName;
        }
        if ((i12 & 2) != 0) {
            str2 = reloginConfig.accountName;
        }
        if ((i12 & 4) != 0) {
            str3 = reloginConfig.portraitUrl;
        }
        if ((i12 & 8) != 0) {
            str4 = reloginConfig.countryNum;
        }
        if ((i12 & 16) != 0) {
            i11 = reloginConfig.loginType;
        }
        if ((i12 & 32) != 0) {
            str5 = reloginConfig.snsType;
        }
        int i13 = i11;
        String str6 = str5;
        return reloginConfig.copy(str, str2, str3, str4, i13, str6);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getAccountName() {
        return this.accountName;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getPortraitUrl() {
        return this.portraitUrl;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getCountryNum() {
        return this.countryNum;
    }

    /* renamed from: component5, reason: from getter */
    public final int getLoginType() {
        return this.loginType;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getSnsType() {
        return this.snsType;
    }

    @NotNull
    public final ReloginConfig copy(@Nullable String firstName, @Nullable String accountName, @Nullable String portraitUrl, @Nullable String countryNum, int loginType, @Nullable String snsType) {
        return new ReloginConfig(firstName, accountName, portraitUrl, countryNum, loginType, snsType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReloginConfig)) {
            return false;
        }
        ReloginConfig reloginConfig = (ReloginConfig) other;
        return Intrinsics.areEqual(this.firstName, reloginConfig.firstName) && Intrinsics.areEqual(this.accountName, reloginConfig.accountName) && Intrinsics.areEqual(this.portraitUrl, reloginConfig.portraitUrl) && Intrinsics.areEqual(this.countryNum, reloginConfig.countryNum) && this.loginType == reloginConfig.loginType && Intrinsics.areEqual(this.snsType, reloginConfig.snsType);
    }

    @Nullable
    public final String getAccountName() {
        return this.accountName;
    }

    @Nullable
    public final String getCountryNum() {
        return this.countryNum;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    public final int getLoginType() {
        return this.loginType;
    }

    @Nullable
    public final String getPortraitUrl() {
        return this.portraitUrl;
    }

    @Nullable
    public final String getSnsType() {
        return this.snsType;
    }

    public int hashCode() {
        String str = this.firstName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accountName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.portraitUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.countryNum;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.loginType) * 31;
        String str5 = this.snsType;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean isEmpty() {
        return this.firstName == null && this.accountName == null && this.portraitUrl == null && this.countryNum == null && this.loginType == 0 && this.snsType == null;
    }

    public final void setAccountName(@Nullable String str) {
        this.accountName = str;
    }

    public final void setCountryNum(@Nullable String str) {
        this.countryNum = str;
    }

    public final void setFirstName(@Nullable String str) {
        this.firstName = str;
    }

    public final void setLoginType(int i11) {
        this.loginType = i11;
    }

    public final void setPortraitUrl(@Nullable String str) {
        this.portraitUrl = str;
    }

    public final void setSnsType(@Nullable String str) {
        this.snsType = str;
    }

    @NotNull
    public String toString() {
        return "ReloginConfig{firstName='" + this.firstName + "'\n, accountName='" + this.accountName + "'\n, portraitUrl='" + this.portraitUrl + "'\n, countryNum='" + this.countryNum + "'\n, loginType=" + this.loginType + ", snsType='" + this.snsType + "'\n}";
    }

    public ReloginConfig(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i11, @Nullable String str5) {
        this.firstName = str;
        this.accountName = str2;
        this.portraitUrl = str3;
        this.countryNum = str4;
        this.loginType = i11;
        this.snsType = str5;
    }

    public /* synthetic */ ReloginConfig(String str, String str2, String str3, String str4, int i11, String str5, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? null : str3, (i12 & 8) != 0 ? null : str4, (i12 & 16) != 0 ? 0 : i11, (i12 & 32) != 0 ? null : str5);
    }
}
