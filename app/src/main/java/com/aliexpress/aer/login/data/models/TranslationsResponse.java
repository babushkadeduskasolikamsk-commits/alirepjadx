package com.aliexpress.aer.login.data.models;

import androidx.annotation.Keep;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/TranslationsResponse;", "", "code", "", "message", IWaStat.KEY_VERIFY_RESULT, "Lcom/aliexpress/aer/login/data/models/TranslationsResponse$Result;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/data/models/TranslationsResponse$Result;)V", "getCode", "()Ljava/lang/String;", "getMessage", "getResult", "()Lcom/aliexpress/aer/login/data/models/TranslationsResponse$Result;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Result", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TranslationsResponse {

    @Nullable
    private final String code;

    @Nullable
    private final String message;

    @Nullable
    private final Result result;

    @Keep
    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/TranslationsResponse$Result;", "", "translations", "", "", "<init>", "(Ljava/util/Map;)V", "getTranslations", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Result {

        @NotNull
        private final Map<String, String> translations;

        public Result(@NotNull Map<String, String> translations) {
            Intrinsics.checkNotNullParameter(translations, "translations");
            this.translations = translations;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, Map map, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                map = result.translations;
            }
            return result.copy(map);
        }

        @NotNull
        public final Map<String, String> component1() {
            return this.translations;
        }

        @NotNull
        public final Result copy(@NotNull Map<String, String> translations) {
            Intrinsics.checkNotNullParameter(translations, "translations");
            return new Result(translations);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Result) && Intrinsics.areEqual(this.translations, ((Result) other).translations);
        }

        @NotNull
        public final Map<String, String> getTranslations() {
            return this.translations;
        }

        public int hashCode() {
            return this.translations.hashCode();
        }

        @NotNull
        public String toString() {
            return "Result(translations=" + this.translations + ")";
        }
    }

    public TranslationsResponse(@Nullable String str, @Nullable String str2, @Nullable Result result) {
        this.code = str;
        this.message = str2;
        this.result = result;
    }

    public static /* synthetic */ TranslationsResponse copy$default(TranslationsResponse translationsResponse, String str, String str2, Result result, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = translationsResponse.code;
        }
        if ((i11 & 2) != 0) {
            str2 = translationsResponse.message;
        }
        if ((i11 & 4) != 0) {
            result = translationsResponse.result;
        }
        return translationsResponse.copy(str, str2, result);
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
    public final TranslationsResponse copy(@Nullable String code, @Nullable String message, @Nullable Result result) {
        return new TranslationsResponse(code, message, result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslationsResponse)) {
            return false;
        }
        TranslationsResponse translationsResponse = (TranslationsResponse) other;
        return Intrinsics.areEqual(this.code, translationsResponse.code) && Intrinsics.areEqual(this.message, translationsResponse.message) && Intrinsics.areEqual(this.result, translationsResponse.result);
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
        return "TranslationsResponse(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }
}
