package com.alibaba.sky.auth.user.pojo;

import androidx.paging.AbstractC2394o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b<\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B³\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u00108\u001a\u00020\u000fJ\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u000fHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u000fHÆ\u0003Jµ\u0001\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u000fHÆ\u0001J\u0013\u0010I\u001a\u00020\u000f2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020LHÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0017\"\u0004\b$\u0010\u0019R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0017\"\u0004\b(\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0017\"\u0004\b*\u0010\u0019R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0017\"\u0004\b,\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0017\"\u0004\b2\u0010\u0019R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010\u0019R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u0010\u0019R\u001a\u0010\u0013\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010.\"\u0004\b7\u00100¨\u0006N"}, m57991d2 = {"Lcom/alibaba/sky/auth/user/pojo/UserInfo;", "", "loginId", "", "memberSeq", "", "firstName", "lastName", "email", "isAdmin", "companyId", "adminSeq", "portraitUrl", "gender", "guestAccount", "", "phoneCountryCode", "phoneNumber", "encryptedTrackerContext", "isJv", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getLoginId", "()Ljava/lang/String;", "setLoginId", "(Ljava/lang/String;)V", "getMemberSeq", "()J", "setMemberSeq", "(J)V", "getFirstName", "setFirstName", "getLastName", "setLastName", "getEmail", "setEmail", "setAdmin", "getCompanyId", "setCompanyId", "getAdminSeq", "setAdminSeq", "getPortraitUrl", "setPortraitUrl", "getGender", "setGender", "getGuestAccount", "()Z", "setGuestAccount", "(Z)V", "getPhoneCountryCode", "setPhoneCountryCode", "getPhoneNumber", "setPhoneNumber", "getEncryptedTrackerContext", "setEncryptedTrackerContext", "setJv", "isEmpty", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "", "toString", "SkyAuth_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UserInfo {

    @Nullable
    private String adminSeq;
    private long companyId;

    @Nullable
    private String email;

    @Nullable
    private String encryptedTrackerContext;

    @Nullable
    private String firstName;

    @Nullable
    private String gender;
    private boolean guestAccount;

    @Nullable
    private String isAdmin;
    private boolean isJv;

    @Nullable
    private String lastName;

    @Nullable
    private String loginId;
    private long memberSeq;

    @Nullable
    private String phoneCountryCode;

    @Nullable
    private String phoneNumber;

    @Nullable
    private String portraitUrl;

    public UserInfo() {
        this(null, 0L, null, null, null, null, 0L, null, null, null, false, null, null, null, false, 32767, null);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getLoginId() {
        return this.loginId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getGuestAccount() {
        return this.guestAccount;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getPhoneCountryCode() {
        return this.phoneCountryCode;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getEncryptedTrackerContext() {
        return this.encryptedTrackerContext;
    }

    /* renamed from: component15, reason: from getter */
    public final boolean getIsJv() {
        return this.isJv;
    }

    /* renamed from: component2, reason: from getter */
    public final long getMemberSeq() {
        return this.memberSeq;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getIsAdmin() {
        return this.isAdmin;
    }

    /* renamed from: component7, reason: from getter */
    public final long getCompanyId() {
        return this.companyId;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getAdminSeq() {
        return this.adminSeq;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getPortraitUrl() {
        return this.portraitUrl;
    }

    @NotNull
    public final UserInfo copy(@Nullable String loginId, long memberSeq, @Nullable String firstName, @Nullable String lastName, @Nullable String email, @Nullable String isAdmin, long companyId, @Nullable String adminSeq, @Nullable String portraitUrl, @Nullable String gender, boolean guestAccount, @Nullable String phoneCountryCode, @Nullable String phoneNumber, @Nullable String encryptedTrackerContext, boolean isJv) {
        return new UserInfo(loginId, memberSeq, firstName, lastName, email, isAdmin, companyId, adminSeq, portraitUrl, gender, guestAccount, phoneCountryCode, phoneNumber, encryptedTrackerContext, isJv);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) other;
        return Intrinsics.areEqual(this.loginId, userInfo.loginId) && this.memberSeq == userInfo.memberSeq && Intrinsics.areEqual(this.firstName, userInfo.firstName) && Intrinsics.areEqual(this.lastName, userInfo.lastName) && Intrinsics.areEqual(this.email, userInfo.email) && Intrinsics.areEqual(this.isAdmin, userInfo.isAdmin) && this.companyId == userInfo.companyId && Intrinsics.areEqual(this.adminSeq, userInfo.adminSeq) && Intrinsics.areEqual(this.portraitUrl, userInfo.portraitUrl) && Intrinsics.areEqual(this.gender, userInfo.gender) && this.guestAccount == userInfo.guestAccount && Intrinsics.areEqual(this.phoneCountryCode, userInfo.phoneCountryCode) && Intrinsics.areEqual(this.phoneNumber, userInfo.phoneNumber) && Intrinsics.areEqual(this.encryptedTrackerContext, userInfo.encryptedTrackerContext) && this.isJv == userInfo.isJv;
    }

    @Nullable
    public final String getAdminSeq() {
        return this.adminSeq;
    }

    public final long getCompanyId() {
        return this.companyId;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getEncryptedTrackerContext() {
        return this.encryptedTrackerContext;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getGender() {
        return this.gender;
    }

    public final boolean getGuestAccount() {
        return this.guestAccount;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getLoginId() {
        return this.loginId;
    }

    public final long getMemberSeq() {
        return this.memberSeq;
    }

    @Nullable
    public final String getPhoneCountryCode() {
        return this.phoneCountryCode;
    }

    @Nullable
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @Nullable
    public final String getPortraitUrl() {
        return this.portraitUrl;
    }

    public int hashCode() {
        String str = this.loginId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + AbstractC0051k.m126a(this.memberSeq)) * 31;
        String str2 = this.firstName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.email;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.isAdmin;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + AbstractC0051k.m126a(this.companyId)) * 31;
        String str6 = this.adminSeq;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.portraitUrl;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.gender;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + AbstractC2394o.m11299a(this.guestAccount)) * 31;
        String str9 = this.phoneCountryCode;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.phoneNumber;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.encryptedTrackerContext;
        return ((iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31) + AbstractC2394o.m11299a(this.isJv);
    }

    @Nullable
    public final String isAdmin() {
        return this.isAdmin;
    }

    public final boolean isEmpty() {
        String str = this.loginId;
        return str == null || str.length() == 0;
    }

    public final boolean isJv() {
        return this.isJv;
    }

    public final void setAdmin(@Nullable String str) {
        this.isAdmin = str;
    }

    public final void setAdminSeq(@Nullable String str) {
        this.adminSeq = str;
    }

    public final void setCompanyId(long j11) {
        this.companyId = j11;
    }

    public final void setEmail(@Nullable String str) {
        this.email = str;
    }

    public final void setEncryptedTrackerContext(@Nullable String str) {
        this.encryptedTrackerContext = str;
    }

    public final void setFirstName(@Nullable String str) {
        this.firstName = str;
    }

    public final void setGender(@Nullable String str) {
        this.gender = str;
    }

    public final void setGuestAccount(boolean z11) {
        this.guestAccount = z11;
    }

    public final void setJv(boolean z11) {
        this.isJv = z11;
    }

    public final void setLastName(@Nullable String str) {
        this.lastName = str;
    }

    public final void setLoginId(@Nullable String str) {
        this.loginId = str;
    }

    public final void setMemberSeq(long j11) {
        this.memberSeq = j11;
    }

    public final void setPhoneCountryCode(@Nullable String str) {
        this.phoneCountryCode = str;
    }

    public final void setPhoneNumber(@Nullable String str) {
        this.phoneNumber = str;
    }

    public final void setPortraitUrl(@Nullable String str) {
        this.portraitUrl = str;
    }

    @NotNull
    public String toString() {
        return "UserInfo(loginId=" + this.loginId + ", memberSeq=" + this.memberSeq + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", email=" + this.email + ", isAdmin=" + this.isAdmin + ", companyId=" + this.companyId + ", adminSeq=" + this.adminSeq + ", portraitUrl=" + this.portraitUrl + ", gender=" + this.gender + ", guestAccount=" + this.guestAccount + ", phoneCountryCode=" + this.phoneCountryCode + ", phoneNumber=" + this.phoneNumber + ", encryptedTrackerContext=" + this.encryptedTrackerContext + ", isJv=" + this.isJv + ")";
    }

    public UserInfo(@Nullable String str, long j11, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, long j12, @Nullable String str6, @Nullable String str7, @Nullable String str8, boolean z11, @Nullable String str9, @Nullable String str10, @Nullable String str11, boolean z12) {
        this.loginId = str;
        this.memberSeq = j11;
        this.firstName = str2;
        this.lastName = str3;
        this.email = str4;
        this.isAdmin = str5;
        this.companyId = j12;
        this.adminSeq = str6;
        this.portraitUrl = str7;
        this.gender = str8;
        this.guestAccount = z11;
        this.phoneCountryCode = str9;
        this.phoneNumber = str10;
        this.encryptedTrackerContext = str11;
        this.isJv = z12;
    }

    public /* synthetic */ UserInfo(String str, long j11, String str2, String str3, String str4, String str5, long j12, String str6, String str7, String str8, boolean z11, String str9, String str10, String str11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? 0L : j11, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : str5, (i11 & 64) == 0 ? j12 : 0L, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? null : str7, (i11 & 512) != 0 ? null : str8, (i11 & 1024) != 0 ? false : z11, (i11 & 2048) != 0 ? null : str9, (i11 & 4096) != 0 ? null : str10, (i11 & 8192) != 0 ? null : str11, (i11 & 16384) != 0 ? false : z12);
    }
}
