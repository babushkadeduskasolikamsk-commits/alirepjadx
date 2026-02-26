package com.aliexpress.aer.login.tools.data.models;

import androidx.annotation.Keep;
import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013J>\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\tHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/VerificationResendCodeData;", "", "flowSessionId", "", "resendCodeData", "Lcom/aliexpress/aer/login/tools/dto/ResendCodeData;", "channel", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "codeLength", "", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/ResendCodeData;Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;Ljava/lang/Integer;)V", "getFlowSessionId", "()Ljava/lang/String;", "getResendCodeData", "()Lcom/aliexpress/aer/login/tools/dto/ResendCodeData;", "getChannel", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "getCodeLength", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/ResendCodeData;Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;Ljava/lang/Integer;)Lcom/aliexpress/aer/login/tools/data/models/VerificationResendCodeData;", "equals", "", "other", "hashCode", "toString", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class VerificationResendCodeData {

    @Nullable
    private final VerificationChannel channel;

    @Nullable
    private final Integer codeLength;

    @Nullable
    private final String flowSessionId;

    @Nullable
    private final ResendCodeData resendCodeData;

    public VerificationResendCodeData(@Nullable String str, @Nullable ResendCodeData resendCodeData, @Nullable VerificationChannel verificationChannel, @Nullable Integer num) {
        this.flowSessionId = str;
        this.resendCodeData = resendCodeData;
        this.channel = verificationChannel;
        this.codeLength = num;
    }

    public static /* synthetic */ VerificationResendCodeData copy$default(VerificationResendCodeData verificationResendCodeData, String str, ResendCodeData resendCodeData, VerificationChannel verificationChannel, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = verificationResendCodeData.flowSessionId;
        }
        if ((i11 & 2) != 0) {
            resendCodeData = verificationResendCodeData.resendCodeData;
        }
        if ((i11 & 4) != 0) {
            verificationChannel = verificationResendCodeData.channel;
        }
        if ((i11 & 8) != 0) {
            num = verificationResendCodeData.codeLength;
        }
        return verificationResendCodeData.copy(str, resendCodeData, verificationChannel, num);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getFlowSessionId() {
        return this.flowSessionId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final ResendCodeData getResendCodeData() {
        return this.resendCodeData;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final VerificationChannel getChannel() {
        return this.channel;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getCodeLength() {
        return this.codeLength;
    }

    @NotNull
    public final VerificationResendCodeData copy(@Nullable String flowSessionId, @Nullable ResendCodeData resendCodeData, @Nullable VerificationChannel channel, @Nullable Integer codeLength) {
        return new VerificationResendCodeData(flowSessionId, resendCodeData, channel, codeLength);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerificationResendCodeData)) {
            return false;
        }
        VerificationResendCodeData verificationResendCodeData = (VerificationResendCodeData) other;
        return Intrinsics.areEqual(this.flowSessionId, verificationResendCodeData.flowSessionId) && Intrinsics.areEqual(this.resendCodeData, verificationResendCodeData.resendCodeData) && this.channel == verificationResendCodeData.channel && Intrinsics.areEqual(this.codeLength, verificationResendCodeData.codeLength);
    }

    @Nullable
    public final VerificationChannel getChannel() {
        return this.channel;
    }

    @Nullable
    public final Integer getCodeLength() {
        return this.codeLength;
    }

    @Nullable
    public final String getFlowSessionId() {
        return this.flowSessionId;
    }

    @Nullable
    public final ResendCodeData getResendCodeData() {
        return this.resendCodeData;
    }

    public int hashCode() {
        String str = this.flowSessionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ResendCodeData resendCodeData = this.resendCodeData;
        int iHashCode2 = (iHashCode + (resendCodeData == null ? 0 : resendCodeData.hashCode())) * 31;
        VerificationChannel verificationChannel = this.channel;
        int iHashCode3 = (iHashCode2 + (verificationChannel == null ? 0 : verificationChannel.hashCode())) * 31;
        Integer num = this.codeLength;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VerificationResendCodeData(flowSessionId=" + this.flowSessionId + ", resendCodeData=" + this.resendCodeData + ", channel=" + this.channel + ", codeLength=" + this.codeLength + ")";
    }
}
