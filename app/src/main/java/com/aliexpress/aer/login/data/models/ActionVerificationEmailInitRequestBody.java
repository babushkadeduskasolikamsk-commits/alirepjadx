package com.aliexpress.aer.login.data.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/ActionVerificationEmailInitRequestBody;", "", "actionId", "", "email", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getActionId", "()Ljava/lang/String;", "getEmail", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ActionVerificationEmailInitRequestBody {

    @Nullable
    private final String actionId;

    @Nullable
    private final String email;

    public ActionVerificationEmailInitRequestBody(@Nullable String str, @Nullable String str2) {
        this.actionId = str;
        this.email = str2;
    }

    public static /* synthetic */ ActionVerificationEmailInitRequestBody copy$default(ActionVerificationEmailInitRequestBody actionVerificationEmailInitRequestBody, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = actionVerificationEmailInitRequestBody.actionId;
        }
        if ((i11 & 2) != 0) {
            str2 = actionVerificationEmailInitRequestBody.email;
        }
        return actionVerificationEmailInitRequestBody.copy(str, str2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final ActionVerificationEmailInitRequestBody copy(@Nullable String actionId, @Nullable String email) {
        return new ActionVerificationEmailInitRequestBody(actionId, email);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionVerificationEmailInitRequestBody)) {
            return false;
        }
        ActionVerificationEmailInitRequestBody actionVerificationEmailInitRequestBody = (ActionVerificationEmailInitRequestBody) other;
        return Intrinsics.areEqual(this.actionId, actionVerificationEmailInitRequestBody.actionId) && Intrinsics.areEqual(this.email, actionVerificationEmailInitRequestBody.email);
    }

    @Nullable
    public final String getActionId() {
        return this.actionId;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    public int hashCode() {
        String str = this.actionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.email;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActionVerificationEmailInitRequestBody(actionId=" + this.actionId + ", email=" + this.email + ")";
    }
}
