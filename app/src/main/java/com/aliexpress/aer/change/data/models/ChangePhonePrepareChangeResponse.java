package com.aliexpress.aer.change.data.models;

import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/change/data/models/ChangePhonePrepareChangeResponse;", "", "", "code", "message", "Lcom/aliexpress/aer/change/data/models/ChangePhonePrepareChangeResponse$Result;", IWaStat.KEY_VERIFY_RESULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/change/data/models/ChangePhonePrepareChangeResponse$Result;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "Lcom/aliexpress/aer/change/data/models/ChangePhonePrepareChangeResponse$Result;", "c", "()Lcom/aliexpress/aer/change/data/models/ChangePhonePrepareChangeResponse$Result;", "Result", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ChangePhonePrepareChangeResponse {

    @SerializedName("code")
    @Nullable
    private final String code;

    @SerializedName("message")
    @Nullable
    private final String message;

    @SerializedName(IWaStat.KEY_VERIFY_RESULT)
    @Nullable
    private final Result result;

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m57991d2 = {"Lcom/aliexpress/aer/change/data/models/ChangePhonePrepareChangeResponse$Result;", "", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "channel", "", "flowSessionId", "Lcom/aliexpress/aer/change/data/models/ChangePhonePrepareChangeResponse$Result$ResendSettings;", "resendSettings", "", "codeLength", "<init>", "(Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;Ljava/lang/String;Lcom/aliexpress/aer/change/data/models/ChangePhonePrepareChangeResponse$Result$ResendSettings;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "a", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "Ljava/lang/String;", "c", "Lcom/aliexpress/aer/change/data/models/ChangePhonePrepareChangeResponse$Result$ResendSettings;", "d", "()Lcom/aliexpress/aer/change/data/models/ChangePhonePrepareChangeResponse$Result$ResendSettings;", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "ResendSettings", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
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

        @SerializedName("resendSettings")
        @Nullable
        private final ResendSettings resendSettings;

        @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/change/data/models/ChangePhonePrepareChangeResponse$Result$ResendSettings;", "", "", "resendIntervalSec", "", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "resendChannels", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "Ljava/util/List;", "a", "()Ljava/util/List;", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class ResendSettings {

            @SerializedName("resendChannels")
            @Nullable
            private final List<VerificationChannel> resendChannels;

            @SerializedName("resendIntervalSec")
            @Nullable
            private final Integer resendIntervalSec;

            /* JADX WARN: Multi-variable type inference failed */
            public ResendSettings(@Nullable Integer num, @Nullable List<? extends VerificationChannel> list) {
                this.resendIntervalSec = num;
                this.resendChannels = list;
            }

            /* renamed from: a, reason: from getter */
            public final List getResendChannels() {
                return this.resendChannels;
            }

            /* renamed from: b, reason: from getter */
            public final Integer getResendIntervalSec() {
                return this.resendIntervalSec;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResendSettings)) {
                    return false;
                }
                ResendSettings resendSettings = (ResendSettings) other;
                return Intrinsics.areEqual(this.resendIntervalSec, resendSettings.resendIntervalSec) && Intrinsics.areEqual(this.resendChannels, resendSettings.resendChannels);
            }

            public int hashCode() {
                Integer num = this.resendIntervalSec;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                List<VerificationChannel> list = this.resendChannels;
                return iHashCode + (list != null ? list.hashCode() : 0);
            }

            public String toString() {
                return "ResendSettings(resendIntervalSec=" + this.resendIntervalSec + ", resendChannels=" + this.resendChannels + ")";
            }
        }

        public Result(@Nullable VerificationChannel verificationChannel, @Nullable String str, @Nullable ResendSettings resendSettings, @Nullable Integer num) {
            this.channel = verificationChannel;
            this.flowSessionId = str;
            this.resendSettings = resendSettings;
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
        public final ResendSettings getResendSettings() {
            return this.resendSettings;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.channel == result.channel && Intrinsics.areEqual(this.flowSessionId, result.flowSessionId) && Intrinsics.areEqual(this.resendSettings, result.resendSettings) && Intrinsics.areEqual(this.codeLength, result.codeLength);
        }

        public int hashCode() {
            VerificationChannel verificationChannel = this.channel;
            int iHashCode = (verificationChannel == null ? 0 : verificationChannel.hashCode()) * 31;
            String str = this.flowSessionId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            ResendSettings resendSettings = this.resendSettings;
            int iHashCode3 = (iHashCode2 + (resendSettings == null ? 0 : resendSettings.hashCode())) * 31;
            Integer num = this.codeLength;
            return iHashCode3 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "Result(channel=" + this.channel + ", flowSessionId=" + this.flowSessionId + ", resendSettings=" + this.resendSettings + ", codeLength=" + this.codeLength + ")";
        }
    }

    public ChangePhonePrepareChangeResponse(@Nullable String str, @Nullable String str2, @Nullable Result result) {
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
        if (!(other instanceof ChangePhonePrepareChangeResponse)) {
            return false;
        }
        ChangePhonePrepareChangeResponse changePhonePrepareChangeResponse = (ChangePhonePrepareChangeResponse) other;
        return Intrinsics.areEqual(this.code, changePhonePrepareChangeResponse.code) && Intrinsics.areEqual(this.message, changePhonePrepareChangeResponse.message) && Intrinsics.areEqual(this.result, changePhonePrepareChangeResponse.result);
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
        return "ChangePhonePrepareChangeResponse(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }
}
