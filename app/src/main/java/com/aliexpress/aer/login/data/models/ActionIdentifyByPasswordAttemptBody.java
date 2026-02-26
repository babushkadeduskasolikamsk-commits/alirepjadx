package com.aliexpress.aer.login.data.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/ActionIdentifyByPasswordAttemptBody;", "", "actionId", "", "password", "environment", "Lcom/aliexpress/aer/login/data/models/Environment;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/data/models/Environment;)V", "getActionId", "()Ljava/lang/String;", "getPassword", "getEnvironment", "()Lcom/aliexpress/aer/login/data/models/Environment;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ActionIdentifyByPasswordAttemptBody {

    @Nullable
    private final String actionId;

    @Nullable
    private final Environment environment;

    @Nullable
    private final String password;

    public ActionIdentifyByPasswordAttemptBody(@Nullable String str, @Nullable String str2, @Nullable Environment environment) {
        this.actionId = str;
        this.password = str2;
        this.environment = environment;
    }

    public static /* synthetic */ ActionIdentifyByPasswordAttemptBody copy$default(ActionIdentifyByPasswordAttemptBody actionIdentifyByPasswordAttemptBody, String str, String str2, Environment environment, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = actionIdentifyByPasswordAttemptBody.actionId;
        }
        if ((i11 & 2) != 0) {
            str2 = actionIdentifyByPasswordAttemptBody.password;
        }
        if ((i11 & 4) != 0) {
            environment = actionIdentifyByPasswordAttemptBody.environment;
        }
        return actionIdentifyByPasswordAttemptBody.copy(str, str2, environment);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    @NotNull
    public final ActionIdentifyByPasswordAttemptBody copy(@Nullable String actionId, @Nullable String password, @Nullable Environment environment) {
        return new ActionIdentifyByPasswordAttemptBody(actionId, password, environment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionIdentifyByPasswordAttemptBody)) {
            return false;
        }
        ActionIdentifyByPasswordAttemptBody actionIdentifyByPasswordAttemptBody = (ActionIdentifyByPasswordAttemptBody) other;
        return Intrinsics.areEqual(this.actionId, actionIdentifyByPasswordAttemptBody.actionId) && Intrinsics.areEqual(this.password, actionIdentifyByPasswordAttemptBody.password) && Intrinsics.areEqual(this.environment, actionIdentifyByPasswordAttemptBody.environment);
    }

    @Nullable
    public final String getActionId() {
        return this.actionId;
    }

    @Nullable
    public final Environment getEnvironment() {
        return this.environment;
    }

    @Nullable
    public final String getPassword() {
        return this.password;
    }

    public int hashCode() {
        String str = this.actionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.password;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Environment environment = this.environment;
        return iHashCode2 + (environment != null ? environment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActionIdentifyByPasswordAttemptBody(actionId=" + this.actionId + ", password=" + this.password + ", environment=" + this.environment + ")";
    }
}
