package com.aliexpress.aer.login.data.models;

import com.aliexpress.module.share.service.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/CreateAccountLayoutResponse;", "", "", "code", "message", "Lcom/aliexpress/aer/login/data/models/CreateAccountLayoutResponse$Result;", IWaStat.KEY_VERIFY_RESULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/data/models/CreateAccountLayoutResponse$Result;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getMessage", "Lcom/aliexpress/aer/login/data/models/CreateAccountLayoutResponse$Result;", "a", "()Lcom/aliexpress/aer/login/data/models/CreateAccountLayoutResponse$Result;", "Result", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CreateAccountLayoutResponse {

    @SerializedName("code")
    @Nullable
    private final String code;

    @SerializedName("message")
    @Nullable
    private final String message;

    @SerializedName(IWaStat.KEY_VERIFY_RESULT)
    @Nullable
    private final Result result;

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001d\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001e\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u001f\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b \u0010\u0010R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b!\u0010\u0010R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\"\u0010\u0010¨\u0006#"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/CreateAccountLayoutResponse$Result;", "", "", ShareConstants.SHARE_TITLE, "placeholder", "ctaButton", "snsTitle", "secondaryButton", "helpButton", "termsAgreement", "termsAgreementDetail", "emptyInputError", "invalidCredentialsError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "j", "e", "a", "g", "f", "c", "h", "i", "b", "d", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Result {

        @SerializedName("ctaButton")
        @Nullable
        private final String ctaButton;

        @SerializedName("emptyInputError")
        @Nullable
        private final String emptyInputError;

        @SerializedName("helpButton")
        @Nullable
        private final String helpButton;

        @SerializedName("invalidCredentialsError")
        @Nullable
        private final String invalidCredentialsError;

        @SerializedName("placeholder")
        @Nullable
        private final String placeholder;

        @SerializedName("secondaryButton")
        @Nullable
        private final String secondaryButton;

        @SerializedName("snsTitle")
        @Nullable
        private final String snsTitle;

        @SerializedName("termsAgreement")
        @Nullable
        private final String termsAgreement;

        @SerializedName("termsAgreementDetail")
        @Nullable
        private final String termsAgreementDetail;

        @SerializedName(ShareConstants.SHARE_TITLE)
        @Nullable
        private final String title;

        public Result(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
            this.title = str;
            this.placeholder = str2;
            this.ctaButton = str3;
            this.snsTitle = str4;
            this.secondaryButton = str5;
            this.helpButton = str6;
            this.termsAgreement = str7;
            this.termsAgreementDetail = str8;
            this.emptyInputError = str9;
            this.invalidCredentialsError = str10;
        }

        /* renamed from: a, reason: from getter */
        public final String getCtaButton() {
            return this.ctaButton;
        }

        /* renamed from: b, reason: from getter */
        public final String getEmptyInputError() {
            return this.emptyInputError;
        }

        /* renamed from: c, reason: from getter */
        public final String getHelpButton() {
            return this.helpButton;
        }

        /* renamed from: d, reason: from getter */
        public final String getInvalidCredentialsError() {
            return this.invalidCredentialsError;
        }

        /* renamed from: e, reason: from getter */
        public final String getPlaceholder() {
            return this.placeholder;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.title, result.title) && Intrinsics.areEqual(this.placeholder, result.placeholder) && Intrinsics.areEqual(this.ctaButton, result.ctaButton) && Intrinsics.areEqual(this.snsTitle, result.snsTitle) && Intrinsics.areEqual(this.secondaryButton, result.secondaryButton) && Intrinsics.areEqual(this.helpButton, result.helpButton) && Intrinsics.areEqual(this.termsAgreement, result.termsAgreement) && Intrinsics.areEqual(this.termsAgreementDetail, result.termsAgreementDetail) && Intrinsics.areEqual(this.emptyInputError, result.emptyInputError) && Intrinsics.areEqual(this.invalidCredentialsError, result.invalidCredentialsError);
        }

        /* renamed from: f, reason: from getter */
        public final String getSecondaryButton() {
            return this.secondaryButton;
        }

        /* renamed from: g, reason: from getter */
        public final String getSnsTitle() {
            return this.snsTitle;
        }

        /* renamed from: h, reason: from getter */
        public final String getTermsAgreement() {
            return this.termsAgreement;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.placeholder;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ctaButton;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.snsTitle;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.secondaryButton;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.helpButton;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.termsAgreement;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.termsAgreementDetail;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.emptyInputError;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.invalidCredentialsError;
            return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final String getTermsAgreementDetail() {
            return this.termsAgreementDetail;
        }

        /* renamed from: j, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public String toString() {
            return "Result(title=" + this.title + ", placeholder=" + this.placeholder + ", ctaButton=" + this.ctaButton + ", snsTitle=" + this.snsTitle + ", secondaryButton=" + this.secondaryButton + ", helpButton=" + this.helpButton + ", termsAgreement=" + this.termsAgreement + ", termsAgreementDetail=" + this.termsAgreementDetail + ", emptyInputError=" + this.emptyInputError + ", invalidCredentialsError=" + this.invalidCredentialsError + ")";
        }
    }

    public CreateAccountLayoutResponse(@Nullable String str, @Nullable String str2, @Nullable Result result) {
        this.code = str;
        this.message = str2;
        this.result = result;
    }

    /* renamed from: a, reason: from getter */
    public final Result getResult() {
        return this.result;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateAccountLayoutResponse)) {
            return false;
        }
        CreateAccountLayoutResponse createAccountLayoutResponse = (CreateAccountLayoutResponse) other;
        return Intrinsics.areEqual(this.code, createAccountLayoutResponse.code) && Intrinsics.areEqual(this.message, createAccountLayoutResponse.message) && Intrinsics.areEqual(this.result, createAccountLayoutResponse.result);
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
        return "CreateAccountLayoutResponse(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }
}
