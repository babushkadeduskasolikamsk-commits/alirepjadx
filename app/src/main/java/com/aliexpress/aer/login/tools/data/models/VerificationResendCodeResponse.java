package com.aliexpress.aer.login.tools.data.models;

import androidx.annotation.Keep;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/VerificationResendCodeResponse;", "", "code", "", "message", IWaStat.KEY_VERIFY_RESULT, "Lcom/aliexpress/aer/login/tools/data/models/VerificationResendCodeData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/tools/data/models/VerificationResendCodeData;)V", "getCode", "()Ljava/lang/String;", "getMessage", "getResult", "()Lcom/aliexpress/aer/login/tools/data/models/VerificationResendCodeData;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class VerificationResendCodeResponse {

    @Nullable
    private final String code;

    @Nullable
    private final String message;

    @Nullable
    private final VerificationResendCodeData result;

    public VerificationResendCodeResponse(@Nullable String str, @Nullable String str2, @Nullable VerificationResendCodeData verificationResendCodeData) {
        this.code = str;
        this.message = str2;
        this.result = verificationResendCodeData;
    }

    public static /* synthetic */ VerificationResendCodeResponse copy$default(VerificationResendCodeResponse verificationResendCodeResponse, String str, String str2, VerificationResendCodeData verificationResendCodeData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = verificationResendCodeResponse.code;
        }
        if ((i11 & 2) != 0) {
            str2 = verificationResendCodeResponse.message;
        }
        if ((i11 & 4) != 0) {
            verificationResendCodeData = verificationResendCodeResponse.result;
        }
        return verificationResendCodeResponse.copy(str, str2, verificationResendCodeData);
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
    public final VerificationResendCodeData getResult() {
        return this.result;
    }

    @NotNull
    public final VerificationResendCodeResponse copy(@Nullable String code, @Nullable String message, @Nullable VerificationResendCodeData result) {
        return new VerificationResendCodeResponse(code, message, result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerificationResendCodeResponse)) {
            return false;
        }
        VerificationResendCodeResponse verificationResendCodeResponse = (VerificationResendCodeResponse) other;
        return Intrinsics.areEqual(this.code, verificationResendCodeResponse.code) && Intrinsics.areEqual(this.message, verificationResendCodeResponse.message) && Intrinsics.areEqual(this.result, verificationResendCodeResponse.result);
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
    public final VerificationResendCodeData getResult() {
        return this.result;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        VerificationResendCodeData verificationResendCodeData = this.result;
        return iHashCode2 + (verificationResendCodeData != null ? verificationResendCodeData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VerificationResendCodeResponse(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }
}
