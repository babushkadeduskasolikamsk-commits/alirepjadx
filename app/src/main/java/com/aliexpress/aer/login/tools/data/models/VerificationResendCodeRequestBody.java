package com.aliexpress.aer.login.tools.data.models;

import androidx.annotation.Keep;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/VerificationResendCodeRequestBody;", "", "flowSessionId", "", "channel", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;)V", "getFlowSessionId", "()Ljava/lang/String;", "getChannel", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class VerificationResendCodeRequestBody {

    @NotNull
    private final VerificationChannel channel;

    @NotNull
    private final String flowSessionId;

    public VerificationResendCodeRequestBody(@NotNull String flowSessionId, @NotNull VerificationChannel channel) {
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.flowSessionId = flowSessionId;
        this.channel = channel;
    }

    public static /* synthetic */ VerificationResendCodeRequestBody copy$default(VerificationResendCodeRequestBody verificationResendCodeRequestBody, String str, VerificationChannel verificationChannel, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = verificationResendCodeRequestBody.flowSessionId;
        }
        if ((i11 & 2) != 0) {
            verificationChannel = verificationResendCodeRequestBody.channel;
        }
        return verificationResendCodeRequestBody.copy(str, verificationChannel);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getFlowSessionId() {
        return this.flowSessionId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final VerificationChannel getChannel() {
        return this.channel;
    }

    @NotNull
    public final VerificationResendCodeRequestBody copy(@NotNull String flowSessionId, @NotNull VerificationChannel channel) {
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Intrinsics.checkNotNullParameter(channel, "channel");
        return new VerificationResendCodeRequestBody(flowSessionId, channel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerificationResendCodeRequestBody)) {
            return false;
        }
        VerificationResendCodeRequestBody verificationResendCodeRequestBody = (VerificationResendCodeRequestBody) other;
        return Intrinsics.areEqual(this.flowSessionId, verificationResendCodeRequestBody.flowSessionId) && this.channel == verificationResendCodeRequestBody.channel;
    }

    @NotNull
    public final VerificationChannel getChannel() {
        return this.channel;
    }

    @NotNull
    public final String getFlowSessionId() {
        return this.flowSessionId;
    }

    public int hashCode() {
        return (this.flowSessionId.hashCode() * 31) + this.channel.hashCode();
    }

    @NotNull
    public String toString() {
        return "VerificationResendCodeRequestBody(flowSessionId=" + this.flowSessionId + ", channel=" + this.channel + ")";
    }
}
