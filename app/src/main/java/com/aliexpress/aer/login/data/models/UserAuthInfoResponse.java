package com.aliexpress.aer.login.data.models;

import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.aliexpress.aer.login.tools.dto.TokenData;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001f B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/UserAuthInfoResponse;", "", "", "code", "message", "Lcom/aliexpress/aer/login/data/models/UserAuthInfoResponse$Result;", IWaStat.KEY_VERIFY_RESULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/data/models/UserAuthInfoResponse$Result;)V", "Lcom/aliexpress/aer/login/tools/dto/TokenData;", "tokenData", "encryptedTrackerContext", "", "isJv", "Lcom/alibaba/sky/auth/user/pojo/SafeAuthLoginInfo;", "b", "(Lcom/aliexpress/aer/login/tools/dto/TokenData;Ljava/lang/String;Z)Lcom/alibaba/sky/auth/user/pojo/SafeAuthLoginInfo;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getMessage", "Lcom/aliexpress/aer/login/data/models/UserAuthInfoResponse$Result;", "a", "()Lcom/aliexpress/aer/login/data/models/UserAuthInfoResponse$Result;", "Result", "LoginMobile", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UserAuthInfoResponse {

    @SerializedName("code")
    @Nullable
    private final String code;

    @SerializedName("message")
    @Nullable
    private final String message;

    @SerializedName(IWaStat.KEY_VERIFY_RESULT)
    @Nullable
    private final Result result;

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/UserAuthInfoResponse$LoginMobile;", "", "", "phoneNumber", "phoneCountryCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class LoginMobile {

        @SerializedName("phoneCountryCode")
        @Nullable
        private final String phoneCountryCode;

        @SerializedName("phoneNumber")
        @Nullable
        private final String phoneNumber;

        public LoginMobile(@Nullable String str, @Nullable String str2) {
            this.phoneNumber = str;
            this.phoneCountryCode = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getPhoneCountryCode() {
            return this.phoneCountryCode;
        }

        /* renamed from: b, reason: from getter */
        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoginMobile)) {
                return false;
            }
            LoginMobile loginMobile = (LoginMobile) other;
            return Intrinsics.areEqual(this.phoneNumber, loginMobile.phoneNumber) && Intrinsics.areEqual(this.phoneCountryCode, loginMobile.phoneCountryCode);
        }

        public int hashCode() {
            String str = this.phoneNumber;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.phoneCountryCode;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "LoginMobile(phoneNumber=" + this.phoneNumber + ", phoneCountryCode=" + this.phoneCountryCode + ")";
        }
    }

    @Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b$\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b%\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b&\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b'\u0010\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b+\u0010*R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b/\u0010\u0016R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b0\u0010\u001f¨\u00061"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/UserAuthInfoResponse$Result;", "", "", "accountId", "aliId", "", "loginId", "adminSeq", "firstName", "lastName", "portraitUrl", "gender", "", "guestAccount", "isAdmin", "Lcom/aliexpress/aer/login/data/models/UserAuthInfoResponse$LoginMobile;", "loginMobile", "email", "companyId", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/aliexpress/aer/login/data/models/UserAuthInfoResponse$LoginMobile;Ljava/lang/String;Ljava/lang/Long;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "a", "()Ljava/lang/Long;", "c", "Ljava/lang/String;", "j", "b", "f", "i", "l", "g", "Ljava/lang/Boolean;", "h", "()Ljava/lang/Boolean;", "m", "Lcom/aliexpress/aer/login/data/models/UserAuthInfoResponse$LoginMobile;", "k", "()Lcom/aliexpress/aer/login/data/models/UserAuthInfoResponse$LoginMobile;", "e", "d", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Result {

        @SerializedName("accountId")
        @Nullable
        private final Long accountId;

        @SerializedName("adminAccountId")
        @Nullable
        private final Long adminSeq;

        @SerializedName("havanaId")
        @Nullable
        private final Long aliId;

        @SerializedName("companyId")
        @Nullable
        private final Long companyId;

        @SerializedName("email")
        @Nullable
        private final String email;

        @SerializedName("firstName")
        @Nullable
        private final String firstName;

        @SerializedName("gender")
        @Nullable
        private final String gender;

        @SerializedName("guestAccount")
        @Nullable
        private final Boolean guestAccount;

        @SerializedName("adminAccount")
        @Nullable
        private final Boolean isAdmin;

        @SerializedName("lastName")
        @Nullable
        private final String lastName;

        @SerializedName("loginId")
        @Nullable
        private final String loginId;

        @SerializedName("loginMobile")
        @Nullable
        private final LoginMobile loginMobile;

        @SerializedName("portraitUrl")
        @Nullable
        private final String portraitUrl;

        public Result(@Nullable Long l11, @Nullable Long l12, @Nullable String str, @Nullable Long l13, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable LoginMobile loginMobile, @Nullable String str6, @Nullable Long l14) {
            this.accountId = l11;
            this.aliId = l12;
            this.loginId = str;
            this.adminSeq = l13;
            this.firstName = str2;
            this.lastName = str3;
            this.portraitUrl = str4;
            this.gender = str5;
            this.guestAccount = bool;
            this.isAdmin = bool2;
            this.loginMobile = loginMobile;
            this.email = str6;
            this.companyId = l14;
        }

        /* renamed from: a, reason: from getter */
        public final Long getAccountId() {
            return this.accountId;
        }

        /* renamed from: b, reason: from getter */
        public final Long getAdminSeq() {
            return this.adminSeq;
        }

        /* renamed from: c, reason: from getter */
        public final Long getAliId() {
            return this.aliId;
        }

        /* renamed from: d, reason: from getter */
        public final Long getCompanyId() {
            return this.companyId;
        }

        /* renamed from: e, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.accountId, result.accountId) && Intrinsics.areEqual(this.aliId, result.aliId) && Intrinsics.areEqual(this.loginId, result.loginId) && Intrinsics.areEqual(this.adminSeq, result.adminSeq) && Intrinsics.areEqual(this.firstName, result.firstName) && Intrinsics.areEqual(this.lastName, result.lastName) && Intrinsics.areEqual(this.portraitUrl, result.portraitUrl) && Intrinsics.areEqual(this.gender, result.gender) && Intrinsics.areEqual(this.guestAccount, result.guestAccount) && Intrinsics.areEqual(this.isAdmin, result.isAdmin) && Intrinsics.areEqual(this.loginMobile, result.loginMobile) && Intrinsics.areEqual(this.email, result.email) && Intrinsics.areEqual(this.companyId, result.companyId);
        }

        /* renamed from: f, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        /* renamed from: g, reason: from getter */
        public final String getGender() {
            return this.gender;
        }

        /* renamed from: h, reason: from getter */
        public final Boolean getGuestAccount() {
            return this.guestAccount;
        }

        public int hashCode() {
            Long l11 = this.accountId;
            int iHashCode = (l11 == null ? 0 : l11.hashCode()) * 31;
            Long l12 = this.aliId;
            int iHashCode2 = (iHashCode + (l12 == null ? 0 : l12.hashCode())) * 31;
            String str = this.loginId;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Long l13 = this.adminSeq;
            int iHashCode4 = (iHashCode3 + (l13 == null ? 0 : l13.hashCode())) * 31;
            String str2 = this.firstName;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.lastName;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.portraitUrl;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.gender;
            int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Boolean bool = this.guestAccount;
            int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.isAdmin;
            int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            LoginMobile loginMobile = this.loginMobile;
            int iHashCode11 = (iHashCode10 + (loginMobile == null ? 0 : loginMobile.hashCode())) * 31;
            String str6 = this.email;
            int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Long l14 = this.companyId;
            return iHashCode12 + (l14 != null ? l14.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        /* renamed from: j, reason: from getter */
        public final String getLoginId() {
            return this.loginId;
        }

        /* renamed from: k, reason: from getter */
        public final LoginMobile getLoginMobile() {
            return this.loginMobile;
        }

        /* renamed from: l, reason: from getter */
        public final String getPortraitUrl() {
            return this.portraitUrl;
        }

        /* renamed from: m, reason: from getter */
        public final Boolean getIsAdmin() {
            return this.isAdmin;
        }

        public String toString() {
            return "Result(accountId=" + this.accountId + ", aliId=" + this.aliId + ", loginId=" + this.loginId + ", adminSeq=" + this.adminSeq + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", portraitUrl=" + this.portraitUrl + ", gender=" + this.gender + ", guestAccount=" + this.guestAccount + ", isAdmin=" + this.isAdmin + ", loginMobile=" + this.loginMobile + ", email=" + this.email + ", companyId=" + this.companyId + ")";
        }
    }

    public UserAuthInfoResponse(@Nullable String str, @Nullable String str2, @Nullable Result result) {
        this.code = str;
        this.message = str2;
        this.result = result;
    }

    /* renamed from: c */
    public static /* synthetic */ SafeAuthLoginInfo m22806c(UserAuthInfoResponse userAuthInfoResponse, TokenData tokenData, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        return userAuthInfoResponse.m22808b(tokenData, str, z11);
    }

    /* renamed from: a, reason: from getter */
    public final Result getResult() {
        return this.result;
    }

    /* renamed from: b */
    public final SafeAuthLoginInfo m22808b(TokenData tokenData, String encryptedTrackerContext, boolean isJv) {
        String phoneCountryCode;
        LoginMobile loginMobile;
        String phoneNumber;
        LoginMobile loginMobile2;
        Boolean guestAccount;
        Long companyId;
        Long accountId;
        Intrinsics.checkNotNullParameter(tokenData, "tokenData");
        String accessToken = tokenData.getAccessToken();
        long accessTokenTimeout = tokenData.getAccessTokenTimeout();
        String refreshToken = tokenData.getRefreshToken();
        long refreshTokenTimeout = tokenData.getRefreshTokenTimeout();
        Result result = this.result;
        String strValueOf = String.valueOf(result != null ? result.getAliId() : null);
        Result result2 = this.result;
        String strValueOf2 = String.valueOf(result2 != null ? result2.getAccountId() : null);
        UserInfo userInfo = new UserInfo(null, 0L, null, null, null, null, 0L, null, null, null, false, null, null, null, false, 32767, null);
        Result result3 = this.result;
        userInfo.setLoginId(result3 != null ? result3.getLoginId() : null);
        Result result4 = this.result;
        userInfo.setLastName(result4 != null ? result4.getLastName() : null);
        Result result5 = this.result;
        userInfo.setEmail(result5 != null ? result5.getEmail() : null);
        Result result6 = this.result;
        long jLongValue = -1;
        userInfo.setMemberSeq((result6 == null || (accountId = result6.getAccountId()) == null) ? -1L : accountId.longValue());
        Result result7 = this.result;
        userInfo.setAdmin(String.valueOf(result7 != null ? result7.getIsAdmin() : null));
        Result result8 = this.result;
        if (result8 != null && (companyId = result8.getCompanyId()) != null) {
            jLongValue = companyId.longValue();
        }
        userInfo.setCompanyId(jLongValue);
        Result result9 = this.result;
        userInfo.setFirstName(result9 != null ? result9.getFirstName() : null);
        Result result10 = this.result;
        userInfo.setAdminSeq(String.valueOf(result10 != null ? result10.getAdminSeq() : null));
        Result result11 = this.result;
        userInfo.setPortraitUrl(result11 != null ? result11.getPortraitUrl() : null);
        Result result12 = this.result;
        userInfo.setGender(result12 != null ? result12.getGender() : null);
        Result result13 = this.result;
        userInfo.setGuestAccount((result13 == null || (guestAccount = result13.getGuestAccount()) == null) ? false : guestAccount.booleanValue());
        Result result14 = this.result;
        String str = "";
        if (result14 == null || (loginMobile2 = result14.getLoginMobile()) == null || (phoneCountryCode = loginMobile2.getPhoneCountryCode()) == null) {
            phoneCountryCode = "";
        }
        userInfo.setPhoneCountryCode(phoneCountryCode);
        Result result15 = this.result;
        if (result15 != null && (loginMobile = result15.getLoginMobile()) != null && (phoneNumber = loginMobile.getPhoneNumber()) != null) {
            str = phoneNumber;
        }
        userInfo.setPhoneNumber(str);
        userInfo.setEncryptedTrackerContext(encryptedTrackerContext);
        userInfo.setJv(isJv);
        return new SafeAuthLoginInfo(strValueOf, strValueOf2, accessToken, accessTokenTimeout, refreshToken, refreshTokenTimeout, 0L, userInfo, 64, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAuthInfoResponse)) {
            return false;
        }
        UserAuthInfoResponse userAuthInfoResponse = (UserAuthInfoResponse) other;
        return Intrinsics.areEqual(this.code, userAuthInfoResponse.code) && Intrinsics.areEqual(this.message, userAuthInfoResponse.message) && Intrinsics.areEqual(this.result, userAuthInfoResponse.result);
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Result result = this.result;
        return iHashCode2 + (result != null ? result.hashCode() : 0);
    }

    public String toString() {
        return "UserAuthInfoResponse(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }
}
