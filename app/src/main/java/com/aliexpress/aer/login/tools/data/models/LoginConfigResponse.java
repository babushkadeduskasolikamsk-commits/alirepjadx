package com.aliexpress.aer.login.tools.data.models;

import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/LoginConfigResponse;", "", "", "code", "message", "Lcom/aliexpress/aer/login/tools/data/models/LoginConfigResponse$Result;", IWaStat.KEY_VERIFY_RESULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/tools/data/models/LoginConfigResponse$Result;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "a", "Lcom/aliexpress/aer/login/tools/data/models/LoginConfigResponse$Result;", "b", "()Lcom/aliexpress/aer/login/tools/data/models/LoginConfigResponse$Result;", "Result", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LoginConfigResponse {

    @SerializedName("code")
    @Nullable
    private final String code;

    @SerializedName("message")
    @Nullable
    private final String message;

    @SerializedName(IWaStat.KEY_VERIFY_RESULT)
    @Nullable
    private final Result result;

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dBQ\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/LoginConfigResponse$Result;", "", "", "Lcom/aliexpress/aer/login/tools/data/models/LoginConfigResponse$Result$CountryInfo;", "countries", "", "snsConfig", "globalSnsConfig", "accessRecoverySupportUrl", "supportedEmailDomains", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "d", "c", "Ljava/lang/String;", "a", "e", "CountryInfo", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Result {

        @SerializedName("accessRecoverySupportUrl")
        @Nullable
        private final String accessRecoverySupportUrl;

        @SerializedName("countries")
        @Nullable
        private final List<CountryInfo> countries;

        @SerializedName("globalSnsConfig")
        @Nullable
        private final List<String> globalSnsConfig;

        @SerializedName("snsConfig")
        @Nullable
        private final List<String> snsConfig;

        @SerializedName("supportedEmailDomains")
        @Nullable
        private final List<String> supportedEmailDomains;

        @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/LoginConfigResponse$Result$CountryInfo;", "", "", "countryCode", "phoneCode", "phoneMask", "countryName", "iconURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCountryCode", "a", "b", "getCountryName", "getIconURL", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class CountryInfo {

            @SerializedName("countryCode")
            @Nullable
            private final String countryCode;

            @SerializedName("countryName")
            @Nullable
            private final String countryName;

            @SerializedName("iconURL")
            @Nullable
            private final String iconURL;

            @SerializedName("phoneCode")
            @Nullable
            private final String phoneCode;

            @SerializedName("phoneMask")
            @Nullable
            private final String phoneMask;

            public CountryInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
                this.countryCode = str;
                this.phoneCode = str2;
                this.phoneMask = str3;
                this.countryName = str4;
                this.iconURL = str5;
            }

            /* renamed from: a, reason: from getter */
            public final String getPhoneCode() {
                return this.phoneCode;
            }

            /* renamed from: b, reason: from getter */
            public final String getPhoneMask() {
                return this.phoneMask;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CountryInfo)) {
                    return false;
                }
                CountryInfo countryInfo = (CountryInfo) other;
                return Intrinsics.areEqual(this.countryCode, countryInfo.countryCode) && Intrinsics.areEqual(this.phoneCode, countryInfo.phoneCode) && Intrinsics.areEqual(this.phoneMask, countryInfo.phoneMask) && Intrinsics.areEqual(this.countryName, countryInfo.countryName) && Intrinsics.areEqual(this.iconURL, countryInfo.iconURL);
            }

            public int hashCode() {
                String str = this.countryCode;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.phoneCode;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.phoneMask;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.countryName;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.iconURL;
                return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
            }

            public String toString() {
                return "CountryInfo(countryCode=" + this.countryCode + ", phoneCode=" + this.phoneCode + ", phoneMask=" + this.phoneMask + ", countryName=" + this.countryName + ", iconURL=" + this.iconURL + ")";
            }
        }

        public Result(@Nullable List<CountryInfo> list, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable String str, @Nullable List<String> list4) {
            this.countries = list;
            this.snsConfig = list2;
            this.globalSnsConfig = list3;
            this.accessRecoverySupportUrl = str;
            this.supportedEmailDomains = list4;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessRecoverySupportUrl() {
            return this.accessRecoverySupportUrl;
        }

        /* renamed from: b, reason: from getter */
        public final List getCountries() {
            return this.countries;
        }

        /* renamed from: c, reason: from getter */
        public final List getGlobalSnsConfig() {
            return this.globalSnsConfig;
        }

        /* renamed from: d, reason: from getter */
        public final List getSnsConfig() {
            return this.snsConfig;
        }

        /* renamed from: e, reason: from getter */
        public final List getSupportedEmailDomains() {
            return this.supportedEmailDomains;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.countries, result.countries) && Intrinsics.areEqual(this.snsConfig, result.snsConfig) && Intrinsics.areEqual(this.globalSnsConfig, result.globalSnsConfig) && Intrinsics.areEqual(this.accessRecoverySupportUrl, result.accessRecoverySupportUrl) && Intrinsics.areEqual(this.supportedEmailDomains, result.supportedEmailDomains);
        }

        public int hashCode() {
            List<CountryInfo> list = this.countries;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<String> list2 = this.snsConfig;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<String> list3 = this.globalSnsConfig;
            int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
            String str = this.accessRecoverySupportUrl;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            List<String> list4 = this.supportedEmailDomains;
            return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
        }

        public String toString() {
            return "Result(countries=" + this.countries + ", snsConfig=" + this.snsConfig + ", globalSnsConfig=" + this.globalSnsConfig + ", accessRecoverySupportUrl=" + this.accessRecoverySupportUrl + ", supportedEmailDomains=" + this.supportedEmailDomains + ")";
        }
    }

    public LoginConfigResponse(@Nullable String str, @Nullable String str2, @Nullable Result result) {
        this.code = str;
        this.message = str2;
        this.result = result;
    }

    /* renamed from: a, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: b, reason: from getter */
    public final Result getResult() {
        return this.result;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginConfigResponse)) {
            return false;
        }
        LoginConfigResponse loginConfigResponse = (LoginConfigResponse) other;
        return Intrinsics.areEqual(this.code, loginConfigResponse.code) && Intrinsics.areEqual(this.message, loginConfigResponse.message) && Intrinsics.areEqual(this.result, loginConfigResponse.result);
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
        return "LoginConfigResponse(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }
}
