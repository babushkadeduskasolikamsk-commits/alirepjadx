package com.aliexpress.aer.login.p077ui.tools.data.models;

import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\"\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/data/models/RequestCodeResult;", "", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "channel", "", "flowSessionId", "", "resendIntervalSec", "", "verifyChannels", "codeLength", "<init>", "(Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "a", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "Ljava/lang/String;", "c", "I", "d", "Ljava/util/List;", "e", "()Ljava/util/List;", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class RequestCodeResult {

    @SerializedName("channel")
    @Nullable
    private final VerificationChannel channel;

    @SerializedName("codeLength")
    @Nullable
    private final Integer codeLength;

    @SerializedName("flowSessionId")
    @NotNull
    private final String flowSessionId;

    @SerializedName("resendIntervalSec")
    private final int resendIntervalSec;

    @SerializedName("verifyChannels")
    @NotNull
    private final List<VerificationChannel> verifyChannels;

    /* JADX WARN: Multi-variable type inference failed */
    public RequestCodeResult(@Nullable VerificationChannel verificationChannel, @NotNull String flowSessionId, int i11, @NotNull List<? extends VerificationChannel> verifyChannels, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Intrinsics.checkNotNullParameter(verifyChannels, "verifyChannels");
        this.channel = verificationChannel;
        this.flowSessionId = flowSessionId;
        this.resendIntervalSec = i11;
        this.verifyChannels = verifyChannels;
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
    public final int getResendIntervalSec() {
        return this.resendIntervalSec;
    }

    /* renamed from: e, reason: from getter */
    public final List getVerifyChannels() {
        return this.verifyChannels;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestCodeResult)) {
            return false;
        }
        RequestCodeResult requestCodeResult = (RequestCodeResult) other;
        return this.channel == requestCodeResult.channel && Intrinsics.areEqual(this.flowSessionId, requestCodeResult.flowSessionId) && this.resendIntervalSec == requestCodeResult.resendIntervalSec && Intrinsics.areEqual(this.verifyChannels, requestCodeResult.verifyChannels) && Intrinsics.areEqual(this.codeLength, requestCodeResult.codeLength);
    }

    public int hashCode() {
        VerificationChannel verificationChannel = this.channel;
        int iHashCode = (((((((verificationChannel == null ? 0 : verificationChannel.hashCode()) * 31) + this.flowSessionId.hashCode()) * 31) + this.resendIntervalSec) * 31) + this.verifyChannels.hashCode()) * 31;
        Integer num = this.codeLength;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "RequestCodeResult(channel=" + this.channel + ", flowSessionId=" + this.flowSessionId + ", resendIntervalSec=" + this.resendIntervalSec + ", verifyChannels=" + this.verifyChannels + ", codeLength=" + this.codeLength + ")";
    }
}
