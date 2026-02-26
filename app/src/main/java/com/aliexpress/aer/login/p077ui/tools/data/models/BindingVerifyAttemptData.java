package com.aliexpress.aer.login.p077ui.tools.data.models;

import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/data/models/BindingVerifyAttemptData;", "", "", "code", "message", "Lcom/aliexpress/aer/login/ui/tools/data/models/BindingVerifyAttemptData$Result;", IWaStat.KEY_VERIFY_RESULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/ui/tools/data/models/BindingVerifyAttemptData$Result;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "Lcom/aliexpress/aer/login/ui/tools/data/models/BindingVerifyAttemptData$Result;", "c", "()Lcom/aliexpress/aer/login/ui/tools/data/models/BindingVerifyAttemptData$Result;", "Result", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BindingVerifyAttemptData {

    @SerializedName("code")
    @Nullable
    private final String code;

    @SerializedName("message")
    @Nullable
    private final String message;

    @SerializedName(IWaStat.KEY_VERIFY_RESULT)
    @Nullable
    private final Result result;

    @Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001b\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001c\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/data/models/BindingVerifyAttemptData$Result;", "", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "channel", "", "phoneMask", "emailMask", "flowSessionId", "Lcom/aliexpress/aer/login/tools/dto/ResendCodeData;", "resendCodeData", "", "codeLength", "<init>", "(Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/ResendCodeData;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "a", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "Ljava/lang/String;", "e", "c", "d", "Lcom/aliexpress/aer/login/tools/dto/ResendCodeData;", "f", "()Lcom/aliexpress/aer/login/tools/dto/ResendCodeData;", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Result {

        @SerializedName("channel")
        @Nullable
        private final VerificationChannel channel;

        @SerializedName("codeLength")
        @Nullable
        private final Integer codeLength;

        @SerializedName("maskedEmail")
        @Nullable
        private final String emailMask;

        @SerializedName("flowSessionId")
        @Nullable
        private final String flowSessionId;

        @SerializedName("maskedPhone")
        @Nullable
        private final String phoneMask;

        @SerializedName("resendCodeData")
        @Nullable
        private final ResendCodeData resendCodeData;

        public Result(@Nullable VerificationChannel verificationChannel, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable ResendCodeData resendCodeData, @Nullable Integer num) {
            this.channel = verificationChannel;
            this.phoneMask = str;
            this.emailMask = str2;
            this.flowSessionId = str3;
            this.resendCodeData = resendCodeData;
            this.codeLength = num;
        }

        /* renamed from: a, reason: from getter */
        public final VerificationChannel getChannel() {
            return this.channel;
        }

        /* renamed from: b, reason: from getter */
        public final Integer getCodeLength() {
            return this.codeLength;
        }

        /* renamed from: c, reason: from getter */
        public final String getEmailMask() {
            return this.emailMask;
        }

        /* renamed from: d, reason: from getter */
        public final String getFlowSessionId() {
            return this.flowSessionId;
        }

        /* renamed from: e, reason: from getter */
        public final String getPhoneMask() {
            return this.phoneMask;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.channel == result.channel && Intrinsics.areEqual(this.phoneMask, result.phoneMask) && Intrinsics.areEqual(this.emailMask, result.emailMask) && Intrinsics.areEqual(this.flowSessionId, result.flowSessionId) && Intrinsics.areEqual(this.resendCodeData, result.resendCodeData) && Intrinsics.areEqual(this.codeLength, result.codeLength);
        }

        /* renamed from: f, reason: from getter */
        public final ResendCodeData getResendCodeData() {
            return this.resendCodeData;
        }

        public int hashCode() {
            VerificationChannel verificationChannel = this.channel;
            int iHashCode = (verificationChannel == null ? 0 : verificationChannel.hashCode()) * 31;
            String str = this.phoneMask;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.emailMask;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.flowSessionId;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            ResendCodeData resendCodeData = this.resendCodeData;
            int iHashCode5 = (iHashCode4 + (resendCodeData == null ? 0 : resendCodeData.hashCode())) * 31;
            Integer num = this.codeLength;
            return iHashCode5 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "Result(channel=" + this.channel + ", phoneMask=" + this.phoneMask + ", emailMask=" + this.emailMask + ", flowSessionId=" + this.flowSessionId + ", resendCodeData=" + this.resendCodeData + ", codeLength=" + this.codeLength + ")";
        }
    }

    public BindingVerifyAttemptData(@Nullable String str, @Nullable String str2, @Nullable Result result) {
        this.code = str;
        this.message = str2;
        this.result = result;
    }

    /* renamed from: a, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: b, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: c, reason: from getter */
    public final Result getResult() {
        return this.result;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BindingVerifyAttemptData)) {
            return false;
        }
        BindingVerifyAttemptData bindingVerifyAttemptData = (BindingVerifyAttemptData) other;
        return Intrinsics.areEqual(this.code, bindingVerifyAttemptData.code) && Intrinsics.areEqual(this.message, bindingVerifyAttemptData.message) && Intrinsics.areEqual(this.result, bindingVerifyAttemptData.result);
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
        return "BindingVerifyAttemptData(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }
}
