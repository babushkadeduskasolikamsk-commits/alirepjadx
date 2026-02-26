package com.aliexpress.aer.login.data.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/ActionVerificationByPhoneAttemptRequestBody;", "", "code", "", "sessionId", "actionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getSessionId", "getActionId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ActionVerificationByPhoneAttemptRequestBody {

    @Nullable
    private final String actionId;

    @Nullable
    private final String code;

    @Nullable
    private final String sessionId;

    public ActionVerificationByPhoneAttemptRequestBody(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.code = str;
        this.sessionId = str2;
        this.actionId = str3;
    }

    public static /* synthetic */ ActionVerificationByPhoneAttemptRequestBody copy$default(ActionVerificationByPhoneAttemptRequestBody actionVerificationByPhoneAttemptRequestBody, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = actionVerificationByPhoneAttemptRequestBody.code;
        }
        if ((i11 & 2) != 0) {
            str2 = actionVerificationByPhoneAttemptRequestBody.sessionId;
        }
        if ((i11 & 4) != 0) {
            str3 = actionVerificationByPhoneAttemptRequestBody.actionId;
        }
        return actionVerificationByPhoneAttemptRequestBody.copy(str, str2, str3);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    @NotNull
    public final ActionVerificationByPhoneAttemptRequestBody copy(@Nullable String code, @Nullable String sessionId, @Nullable String actionId) {
        return new ActionVerificationByPhoneAttemptRequestBody(code, sessionId, actionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionVerificationByPhoneAttemptRequestBody)) {
            return false;
        }
        ActionVerificationByPhoneAttemptRequestBody actionVerificationByPhoneAttemptRequestBody = (ActionVerificationByPhoneAttemptRequestBody) other;
        return Intrinsics.areEqual(this.code, actionVerificationByPhoneAttemptRequestBody.code) && Intrinsics.areEqual(this.sessionId, actionVerificationByPhoneAttemptRequestBody.sessionId) && Intrinsics.areEqual(this.actionId, actionVerificationByPhoneAttemptRequestBody.actionId);
    }

    @Nullable
    public final String getActionId() {
        return this.actionId;
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sessionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.actionId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActionVerificationByPhoneAttemptRequestBody(code=" + this.code + ", sessionId=" + this.sessionId + ", actionId=" + this.actionId + ")";
    }
}
