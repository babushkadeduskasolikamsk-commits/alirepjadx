package com.alibaba.sky.auth.user.pojo;

import androidx.paging.AbstractC2394o;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bë\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0015HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0015HÆ\u0003Jí\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0015HÆ\u0001J\u0013\u00102\u001a\u00020\u00152\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u001b\u0010\u001cR\u0012\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u00067"}, m57991d2 = {"Lcom/alibaba/sky/auth/user/pojo/LoginInfo;", "", "accessToken", "", "accessTokenTimeout", "", "refreshToken", "authorizedTimeLocal", "loginId", "firstName", "lastName", "email", "memberSeq", "isAdmin", "companyId", "adminSeq", "gender", "portraitUrl", "aliId", "accountId", "guestAccount", "", "phoneCountryCode", "phoneNumber", "isJv", "<init>", "(Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Z)V", "getAccountId$annotations", "()V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "other", "hashCode", "", "toString", "SkyAuth_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final /* data */ class LoginInfo {

    @JvmField
    @Nullable
    public String accessToken;

    @JvmField
    public long accessTokenTimeout;

    @JvmField
    @Nullable
    public String accountId;

    @JvmField
    @Nullable
    public String adminSeq;

    @JvmField
    @Nullable
    public String aliId;

    @JvmField
    public long authorizedTimeLocal;

    @JvmField
    public long companyId;

    @JvmField
    @Nullable
    public String email;

    @JvmField
    @Nullable
    public String firstName;

    @JvmField
    @Nullable
    public String gender;

    @JvmField
    public boolean guestAccount;

    @JvmField
    @Nullable
    public String isAdmin;

    @JvmField
    public boolean isJv;

    @JvmField
    @Nullable
    public String lastName;

    @JvmField
    @Nullable
    public String loginId;

    @JvmField
    public long memberSeq;

    @JvmField
    @Nullable
    public String phoneCountryCode;

    @JvmField
    @Nullable
    public String phoneNumber;

    @JvmField
    @Nullable
    public String portraitUrl;

    @JvmField
    @Nullable
    public String refreshToken;

    public LoginInfo() {
        this(null, 0L, null, 0L, null, null, null, null, 0L, null, 0L, null, null, null, null, null, false, null, null, false, 1048575, null);
    }

    public static /* synthetic */ LoginInfo copy$default(LoginInfo loginInfo, String str, long j11, String str2, long j12, String str3, String str4, String str5, String str6, long j13, String str7, long j14, String str8, String str9, String str10, String str11, String str12, boolean z11, String str13, String str14, boolean z12, int i11, Object obj) {
        long j15;
        long j16;
        boolean z13;
        String str15;
        String str16 = (i11 & 1) != 0 ? loginInfo.accessToken : str;
        long j17 = (i11 & 2) != 0 ? loginInfo.accessTokenTimeout : j11;
        String str17 = (i11 & 4) != 0 ? loginInfo.refreshToken : str2;
        long j18 = (i11 & 8) != 0 ? loginInfo.authorizedTimeLocal : j12;
        String str18 = (i11 & 16) != 0 ? loginInfo.loginId : str3;
        String str19 = (i11 & 32) != 0 ? loginInfo.firstName : str4;
        String str20 = (i11 & 64) != 0 ? loginInfo.lastName : str5;
        String str21 = (i11 & 128) != 0 ? loginInfo.email : str6;
        long j19 = (i11 & 256) != 0 ? loginInfo.memberSeq : j13;
        String str22 = (i11 & 512) != 0 ? loginInfo.isAdmin : str7;
        String str23 = str16;
        if ((i11 & 1024) != 0) {
            j15 = j17;
            j16 = loginInfo.companyId;
        } else {
            j15 = j17;
            j16 = j14;
        }
        String str24 = (i11 & 2048) != 0 ? loginInfo.adminSeq : str8;
        long j21 = j16;
        String str25 = (i11 & 4096) != 0 ? loginInfo.gender : str9;
        String str26 = (i11 & 8192) != 0 ? loginInfo.portraitUrl : str10;
        String str27 = str25;
        String str28 = (i11 & 16384) != 0 ? loginInfo.aliId : str11;
        String str29 = (i11 & 32768) != 0 ? loginInfo.accountId : str12;
        boolean z14 = (i11 & 65536) != 0 ? loginInfo.guestAccount : z11;
        String str30 = (i11 & 131072) != 0 ? loginInfo.phoneCountryCode : str13;
        String str31 = (i11 & 262144) != 0 ? loginInfo.phoneNumber : str14;
        if ((i11 & 524288) != 0) {
            str15 = str31;
            z13 = loginInfo.isJv;
        } else {
            z13 = z12;
            str15 = str31;
        }
        return loginInfo.copy(str23, j15, str17, j18, str18, str19, str20, str21, j19, str22, j21, str24, str27, str26, str28, str29, z14, str30, str15, z13);
    }

    @Deprecated(message = "AE-specific member ID, do not use, use memberSeq instead")
    public static /* synthetic */ void getAccountId$annotations() {
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getIsAdmin() {
        return this.isAdmin;
    }

    /* renamed from: component11, reason: from getter */
    public final long getCompanyId() {
        return this.companyId;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getAdminSeq() {
        return this.adminSeq;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getPortraitUrl() {
        return this.portraitUrl;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getAliId() {
        return this.aliId;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getAccountId() {
        return this.accountId;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getGuestAccount() {
        return this.guestAccount;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final String getPhoneCountryCode() {
        return this.phoneCountryCode;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAccessTokenTimeout() {
        return this.accessTokenTimeout;
    }

    /* renamed from: component20, reason: from getter */
    public final boolean getIsJv() {
        return this.isJv;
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
    public final String getLoginId() {
        return this.loginId;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: component9, reason: from getter */
    public final long getMemberSeq() {
        return this.memberSeq;
    }

    @NotNull
    public final LoginInfo copy(@Nullable String accessToken, long accessTokenTimeout, @Nullable String refreshToken, long authorizedTimeLocal, @Nullable String loginId, @Nullable String firstName, @Nullable String lastName, @Nullable String email, long memberSeq, @Nullable String isAdmin, long companyId, @Nullable String adminSeq, @Nullable String gender, @Nullable String portraitUrl, @Nullable String aliId, @Nullable String accountId, boolean guestAccount, @Nullable String phoneCountryCode, @Nullable String phoneNumber, boolean isJv) {
        return new LoginInfo(accessToken, accessTokenTimeout, refreshToken, authorizedTimeLocal, loginId, firstName, lastName, email, memberSeq, isAdmin, companyId, adminSeq, gender, portraitUrl, aliId, accountId, guestAccount, phoneCountryCode, phoneNumber, isJv);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginInfo)) {
            return false;
        }
        LoginInfo loginInfo = (LoginInfo) other;
        return Intrinsics.areEqual(this.accessToken, loginInfo.accessToken) && this.accessTokenTimeout == loginInfo.accessTokenTimeout && Intrinsics.areEqual(this.refreshToken, loginInfo.refreshToken) && this.authorizedTimeLocal == loginInfo.authorizedTimeLocal && Intrinsics.areEqual(this.loginId, loginInfo.loginId) && Intrinsics.areEqual(this.firstName, loginInfo.firstName) && Intrinsics.areEqual(this.lastName, loginInfo.lastName) && Intrinsics.areEqual(this.email, loginInfo.email) && this.memberSeq == loginInfo.memberSeq && Intrinsics.areEqual(this.isAdmin, loginInfo.isAdmin) && this.companyId == loginInfo.companyId && Intrinsics.areEqual(this.adminSeq, loginInfo.adminSeq) && Intrinsics.areEqual(this.gender, loginInfo.gender) && Intrinsics.areEqual(this.portraitUrl, loginInfo.portraitUrl) && Intrinsics.areEqual(this.aliId, loginInfo.aliId) && Intrinsics.areEqual(this.accountId, loginInfo.accountId) && this.guestAccount == loginInfo.guestAccount && Intrinsics.areEqual(this.phoneCountryCode, loginInfo.phoneCountryCode) && Intrinsics.areEqual(this.phoneNumber, loginInfo.phoneNumber) && this.isJv == loginInfo.isJv;
    }

    public int hashCode() {
        String str = this.accessToken;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + AbstractC0051k.m126a(this.accessTokenTimeout)) * 31;
        String str2 = this.refreshToken;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + AbstractC0051k.m126a(this.authorizedTimeLocal)) * 31;
        String str3 = this.loginId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.firstName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lastName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.email;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + AbstractC0051k.m126a(this.memberSeq)) * 31;
        String str7 = this.isAdmin;
        int iHashCode7 = (((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + AbstractC0051k.m126a(this.companyId)) * 31;
        String str8 = this.adminSeq;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.gender;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.portraitUrl;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.aliId;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.accountId;
        int iHashCode12 = (((iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31) + AbstractC2394o.m11299a(this.guestAccount)) * 31;
        String str13 = this.phoneCountryCode;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.phoneNumber;
        return ((iHashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31) + AbstractC2394o.m11299a(this.isJv);
    }

    @NotNull
    public String toString() {
        return "LoginInfo(accessToken=" + this.accessToken + ", accessTokenTimeout=" + this.accessTokenTimeout + ", refreshToken=" + this.refreshToken + ", authorizedTimeLocal=" + this.authorizedTimeLocal + ", loginId=" + this.loginId + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", email=" + this.email + ", memberSeq=" + this.memberSeq + ", isAdmin=" + this.isAdmin + ", companyId=" + this.companyId + ", adminSeq=" + this.adminSeq + ", gender=" + this.gender + ", portraitUrl=" + this.portraitUrl + ", aliId=" + this.aliId + ", accountId=" + this.accountId + ", guestAccount=" + this.guestAccount + ", phoneCountryCode=" + this.phoneCountryCode + ", phoneNumber=" + this.phoneNumber + ", isJv=" + this.isJv + ")";
    }

    public LoginInfo(@Nullable String str, long j11, @Nullable String str2, long j12, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, long j13, @Nullable String str7, long j14, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, boolean z11, @Nullable String str13, @Nullable String str14, boolean z12) {
        this.accessToken = str;
        this.accessTokenTimeout = j11;
        this.refreshToken = str2;
        this.authorizedTimeLocal = j12;
        this.loginId = str3;
        this.firstName = str4;
        this.lastName = str5;
        this.email = str6;
        this.memberSeq = j13;
        this.isAdmin = str7;
        this.companyId = j14;
        this.adminSeq = str8;
        this.gender = str9;
        this.portraitUrl = str10;
        this.aliId = str11;
        this.accountId = str12;
        this.guestAccount = z11;
        this.phoneCountryCode = str13;
        this.phoneNumber = str14;
        this.isJv = z12;
    }

    public /* synthetic */ LoginInfo(String str, long j11, String str2, long j12, String str3, String str4, String str5, String str6, long j13, String str7, long j14, String str8, String str9, String str10, String str11, String str12, boolean z11, String str13, String str14, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? 0L : j11, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? 0L : j12, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? 0L : j13, (i11 & 512) != 0 ? null : str7, (i11 & 1024) != 0 ? 0L : j14, (i11 & 2048) != 0 ? null : str8, (i11 & 4096) != 0 ? null : str9, (i11 & 8192) != 0 ? null : str10, (i11 & 16384) != 0 ? null : str11, (i11 & 32768) != 0 ? null : str12, (i11 & 65536) != 0 ? false : z11, (i11 & 131072) != 0 ? null : str13, (i11 & 262144) != 0 ? null : str14, (i11 & 524288) != 0 ? true : z12);
    }
}
