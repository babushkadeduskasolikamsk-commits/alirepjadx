package com.aliexpress.aer.login.data.models;

import androidx.annotation.Keep;
import com.aliexpress.module.share.service.ShareConstants;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/OfferRegistrationLayoutResponse;", "", "code", "", "message", IWaStat.KEY_VERIFY_RESULT, "Lcom/aliexpress/aer/login/data/models/OfferRegistrationLayoutResponse$Result;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/data/models/OfferRegistrationLayoutResponse$Result;)V", "getCode", "()Ljava/lang/String;", "getMessage", "getResult", "()Lcom/aliexpress/aer/login/data/models/OfferRegistrationLayoutResponse$Result;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Result", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class OfferRegistrationLayoutResponse {

    @Nullable
    private final String code;

    @Nullable
    private final String message;

    @Nullable
    private final Result result;

    @Keep
    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/OfferRegistrationLayoutResponse$Result;", "", "iconUrl", "", ShareConstants.SHARE_TITLE, "subtitle", "ctaButton", "secondaryButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIconUrl", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getCtaButton", "getSecondaryButton", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Result {

        @Nullable
        private final String ctaButton;

        @Nullable
        private final String iconUrl;

        @Nullable
        private final String secondaryButton;

        @Nullable
        private final String subtitle;

        @Nullable
        private final String title;

        public Result(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.iconUrl = str;
            this.title = str2;
            this.subtitle = str3;
            this.ctaButton = str4;
            this.secondaryButton = str5;
        }

        public static /* synthetic */ Result copy$default(Result result, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = result.iconUrl;
            }
            if ((i11 & 2) != 0) {
                str2 = result.title;
            }
            if ((i11 & 4) != 0) {
                str3 = result.subtitle;
            }
            if ((i11 & 8) != 0) {
                str4 = result.ctaButton;
            }
            if ((i11 & 16) != 0) {
                str5 = result.secondaryButton;
            }
            String str6 = str5;
            String str7 = str3;
            return result.copy(str, str2, str7, str4, str6);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getIconUrl() {
            return this.iconUrl;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getCtaButton() {
            return this.ctaButton;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getSecondaryButton() {
            return this.secondaryButton;
        }

        @NotNull
        public final Result copy(@Nullable String iconUrl, @Nullable String title, @Nullable String subtitle, @Nullable String ctaButton, @Nullable String secondaryButton) {
            return new Result(iconUrl, title, subtitle, ctaButton, secondaryButton);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.iconUrl, result.iconUrl) && Intrinsics.areEqual(this.title, result.title) && Intrinsics.areEqual(this.subtitle, result.subtitle) && Intrinsics.areEqual(this.ctaButton, result.ctaButton) && Intrinsics.areEqual(this.secondaryButton, result.secondaryButton);
        }

        @Nullable
        public final String getCtaButton() {
            return this.ctaButton;
        }

        @Nullable
        public final String getIconUrl() {
            return this.iconUrl;
        }

        @Nullable
        public final String getSecondaryButton() {
            return this.secondaryButton;
        }

        @Nullable
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.iconUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subtitle;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.ctaButton;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.secondaryButton;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Result(iconUrl=" + this.iconUrl + ", title=" + this.title + ", subtitle=" + this.subtitle + ", ctaButton=" + this.ctaButton + ", secondaryButton=" + this.secondaryButton + ")";
        }
    }

    public OfferRegistrationLayoutResponse(@Nullable String str, @Nullable String str2, @Nullable Result result) {
        this.code = str;
        this.message = str2;
        this.result = result;
    }

    public static /* synthetic */ OfferRegistrationLayoutResponse copy$default(OfferRegistrationLayoutResponse offerRegistrationLayoutResponse, String str, String str2, Result result, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = offerRegistrationLayoutResponse.code;
        }
        if ((i11 & 2) != 0) {
            str2 = offerRegistrationLayoutResponse.message;
        }
        if ((i11 & 4) != 0) {
            result = offerRegistrationLayoutResponse.result;
        }
        return offerRegistrationLayoutResponse.copy(str, str2, result);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Result getResult() {
        return this.result;
    }

    @NotNull
    public final OfferRegistrationLayoutResponse copy(@Nullable String code, @Nullable String message, @Nullable Result result) {
        return new OfferRegistrationLayoutResponse(code, message, result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferRegistrationLayoutResponse)) {
            return false;
        }
        OfferRegistrationLayoutResponse offerRegistrationLayoutResponse = (OfferRegistrationLayoutResponse) other;
        return Intrinsics.areEqual(this.code, offerRegistrationLayoutResponse.code) && Intrinsics.areEqual(this.message, offerRegistrationLayoutResponse.message) && Intrinsics.areEqual(this.result, offerRegistrationLayoutResponse.result);
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final Result getResult() {
        return this.result;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Result result = this.result;
        return iHashCode2 + (result != null ? result.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OfferRegistrationLayoutResponse(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }
}
