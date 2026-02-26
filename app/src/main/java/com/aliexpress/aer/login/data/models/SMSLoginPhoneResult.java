package com.aliexpress.aer.login.data.models;

import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/SMSLoginPhoneResult;", "", "", "flowSessionId", "Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", "channel", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFlowSessionId", "Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", "a", "()Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SMSLoginPhoneResult {

    @SerializedName("verifyChannel")
    @Nullable
    private final LoginVerificationChannel channel;

    @SerializedName("flowSessionId")
    @NotNull
    private final String flowSessionId;

    public SMSLoginPhoneResult(@NotNull String flowSessionId, @Nullable LoginVerificationChannel loginVerificationChannel) {
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        this.flowSessionId = flowSessionId;
        this.channel = loginVerificationChannel;
    }

    /* renamed from: a, reason: from getter */
    public final LoginVerificationChannel getChannel() {
        return this.channel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SMSLoginPhoneResult)) {
            return false;
        }
        SMSLoginPhoneResult sMSLoginPhoneResult = (SMSLoginPhoneResult) other;
        return Intrinsics.areEqual(this.flowSessionId, sMSLoginPhoneResult.flowSessionId) && this.channel == sMSLoginPhoneResult.channel;
    }

    public int hashCode() {
        int iHashCode = this.flowSessionId.hashCode() * 31;
        LoginVerificationChannel loginVerificationChannel = this.channel;
        return iHashCode + (loginVerificationChannel == null ? 0 : loginVerificationChannel.hashCode());
    }

    public String toString() {
        return "SMSLoginPhoneResult(flowSessionId=" + this.flowSessionId + ", channel=" + this.channel + ")";
    }
}
