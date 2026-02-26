package com.aliexpress.aer.login.data.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/ActionVerifyBySnsVerifyBody;", "", "actionId", "", "token", "partnerUserId", "email", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActionId", "()Ljava/lang/String;", "getToken", "getPartnerUserId", "getEmail", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ActionVerifyBySnsVerifyBody {

    @Nullable
    private final String actionId;

    @Nullable
    private final String email;

    @Nullable
    private final String partnerUserId;

    @Nullable
    private final String token;

    public ActionVerifyBySnsVerifyBody(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.actionId = str;
        this.token = str2;
        this.partnerUserId = str3;
        this.email = str4;
    }

    public static /* synthetic */ ActionVerifyBySnsVerifyBody copy$default(ActionVerifyBySnsVerifyBody actionVerifyBySnsVerifyBody, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = actionVerifyBySnsVerifyBody.actionId;
        }
        if ((i11 & 2) != 0) {
            str2 = actionVerifyBySnsVerifyBody.token;
        }
        if ((i11 & 4) != 0) {
            str3 = actionVerifyBySnsVerifyBody.partnerUserId;
        }
        if ((i11 & 8) != 0) {
            str4 = actionVerifyBySnsVerifyBody.email;
        }
        return actionVerifyBySnsVerifyBody.copy(str, str2, str3, str4);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getPartnerUserId() {
        return this.partnerUserId;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final ActionVerifyBySnsVerifyBody copy(@Nullable String actionId, @Nullable String token, @Nullable String partnerUserId, @Nullable String email) {
        return new ActionVerifyBySnsVerifyBody(actionId, token, partnerUserId, email);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionVerifyBySnsVerifyBody)) {
            return false;
        }
        ActionVerifyBySnsVerifyBody actionVerifyBySnsVerifyBody = (ActionVerifyBySnsVerifyBody) other;
        return Intrinsics.areEqual(this.actionId, actionVerifyBySnsVerifyBody.actionId) && Intrinsics.areEqual(this.token, actionVerifyBySnsVerifyBody.token) && Intrinsics.areEqual(this.partnerUserId, actionVerifyBySnsVerifyBody.partnerUserId) && Intrinsics.areEqual(this.email, actionVerifyBySnsVerifyBody.email);
    }

    @Nullable
    public final String getActionId() {
        return this.actionId;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getPartnerUserId() {
        return this.partnerUserId;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.actionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.token;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.partnerUserId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.email;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActionVerifyBySnsVerifyBody(actionId=" + this.actionId + ", token=" + this.token + ", partnerUserId=" + this.partnerUserId + ", email=" + this.email + ")";
    }
}
