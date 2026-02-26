package com.aliexpress.aer.binding.data.models;

import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/binding/data/models/BindingVerifyInitResponse;", "", "", "code", "message", "Lcom/aliexpress/aer/binding/data/models/BindingVerifyInitResponse$Result;", IWaStat.KEY_VERIFY_RESULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/binding/data/models/BindingVerifyInitResponse$Result;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "Lcom/aliexpress/aer/binding/data/models/BindingVerifyInitResponse$Result;", "c", "()Lcom/aliexpress/aer/binding/data/models/BindingVerifyInitResponse$Result;", "Result", "module-binding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BindingVerifyInitResponse {

    @SerializedName("code")
    @Nullable
    private final String code;

    @SerializedName("message")
    @Nullable
    private final String message;

    @SerializedName(IWaStat.KEY_VERIFY_RESULT)
    @Nullable
    private final Result result;

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/binding/data/models/BindingVerifyInitResponse$Result;", "", "", "flowSessionId", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "channel", "Lcom/aliexpress/aer/login/tools/dto/ResendCodeData;", "resendCodeData", "", "codeLength", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;Lcom/aliexpress/aer/login/tools/dto/ResendCodeData;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "a", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "Lcom/aliexpress/aer/login/tools/dto/ResendCodeData;", "d", "()Lcom/aliexpress/aer/login/tools/dto/ResendCodeData;", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "module-binding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Result {

        @SerializedName("channel")
        @Nullable
        private final VerificationChannel channel;

        @SerializedName("codeLength")
        @Nullable
        private final Integer codeLength;

        @SerializedName("flowSessionId")
        @Nullable
        private final String flowSessionId;

        @SerializedName("resendCodeData")
        @Nullable
        private final ResendCodeData resendCodeData;

        public Result(@Nullable String str, @Nullable VerificationChannel verificationChannel, @Nullable ResendCodeData resendCodeData, @Nullable Integer num) {
            this.flowSessionId = str;
            this.channel = verificationChannel;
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
        public final String getFlowSessionId() {
            return this.flowSessionId;
        }

        /* renamed from: d, reason: from getter */
        public final ResendCodeData getResendCodeData() {
            return this.resendCodeData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.flowSessionId, result.flowSessionId) && this.channel == result.channel && Intrinsics.areEqual(this.resendCodeData, result.resendCodeData) && Intrinsics.areEqual(this.codeLength, result.codeLength);
        }

        public int hashCode() {
            String str = this.flowSessionId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            VerificationChannel verificationChannel = this.channel;
            int iHashCode2 = (iHashCode + (verificationChannel == null ? 0 : verificationChannel.hashCode())) * 31;
            ResendCodeData resendCodeData = this.resendCodeData;
            int iHashCode3 = (iHashCode2 + (resendCodeData == null ? 0 : resendCodeData.hashCode())) * 31;
            Integer num = this.codeLength;
            return iHashCode3 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "Result(flowSessionId=" + this.flowSessionId + ", channel=" + this.channel + ", resendCodeData=" + this.resendCodeData + ", codeLength=" + this.codeLength + ")";
        }
    }

    public BindingVerifyInitResponse(@Nullable String str, @Nullable String str2, @Nullable Result result) {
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
        if (!(other instanceof BindingVerifyInitResponse)) {
            return false;
        }
        BindingVerifyInitResponse bindingVerifyInitResponse = (BindingVerifyInitResponse) other;
        return Intrinsics.areEqual(this.code, bindingVerifyInitResponse.code) && Intrinsics.areEqual(this.message, bindingVerifyInitResponse.message) && Intrinsics.areEqual(this.result, bindingVerifyInitResponse.result);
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
        return "BindingVerifyInitResponse(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }
}
