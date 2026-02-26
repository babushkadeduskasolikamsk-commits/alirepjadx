package com.aliexpress.aer.login.tools.data.models;

import androidx.annotation.Keep;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/data/models/ActionVerificationResendRequestBody;", "", "actionId", "", "channel", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;)V", "getActionId", "()Ljava/lang/String;", "getChannel", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ActionVerificationResendRequestBody {

    @Nullable
    private final String actionId;

    @Nullable
    private final VerificationChannel channel;

    public ActionVerificationResendRequestBody(@Nullable String str, @Nullable VerificationChannel verificationChannel) {
        this.actionId = str;
        this.channel = verificationChannel;
    }

    public static /* synthetic */ ActionVerificationResendRequestBody copy$default(ActionVerificationResendRequestBody actionVerificationResendRequestBody, String str, VerificationChannel verificationChannel, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = actionVerificationResendRequestBody.actionId;
        }
        if ((i11 & 2) != 0) {
            verificationChannel = actionVerificationResendRequestBody.channel;
        }
        return actionVerificationResendRequestBody.copy(str, verificationChannel);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final VerificationChannel getChannel() {
        return this.channel;
    }

    @NotNull
    public final ActionVerificationResendRequestBody copy(@Nullable String actionId, @Nullable VerificationChannel channel) {
        return new ActionVerificationResendRequestBody(actionId, channel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionVerificationResendRequestBody)) {
            return false;
        }
        ActionVerificationResendRequestBody actionVerificationResendRequestBody = (ActionVerificationResendRequestBody) other;
        return Intrinsics.areEqual(this.actionId, actionVerificationResendRequestBody.actionId) && this.channel == actionVerificationResendRequestBody.channel;
    }

    @Nullable
    public final String getActionId() {
        return this.actionId;
    }

    @Nullable
    public final VerificationChannel getChannel() {
        return this.channel;
    }

    public int hashCode() {
        String str = this.actionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        VerificationChannel verificationChannel = this.channel;
        return iHashCode + (verificationChannel != null ? verificationChannel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActionVerificationResendRequestBody(actionId=" + this.actionId + ", channel=" + this.channel + ")";
    }
}
