package com.aliexpress.aer.login.data.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/ActionRegisterBody;", "", "actionId", "", "environment", "Lcom/aliexpress/aer/login/data/models/Environment;", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/login/data/models/Environment;)V", "getActionId", "()Ljava/lang/String;", "getEnvironment", "()Lcom/aliexpress/aer/login/data/models/Environment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ActionRegisterBody {

    @Nullable
    private final String actionId;

    @Nullable
    private final Environment environment;

    public ActionRegisterBody(@Nullable String str, @Nullable Environment environment) {
        this.actionId = str;
        this.environment = environment;
    }

    public static /* synthetic */ ActionRegisterBody copy$default(ActionRegisterBody actionRegisterBody, String str, Environment environment, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = actionRegisterBody.actionId;
        }
        if ((i11 & 2) != 0) {
            environment = actionRegisterBody.environment;
        }
        return actionRegisterBody.copy(str, environment);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    @NotNull
    public final ActionRegisterBody copy(@Nullable String actionId, @Nullable Environment environment) {
        return new ActionRegisterBody(actionId, environment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionRegisterBody)) {
            return false;
        }
        ActionRegisterBody actionRegisterBody = (ActionRegisterBody) other;
        return Intrinsics.areEqual(this.actionId, actionRegisterBody.actionId) && Intrinsics.areEqual(this.environment, actionRegisterBody.environment);
    }

    @Nullable
    public final String getActionId() {
        return this.actionId;
    }

    @Nullable
    public final Environment getEnvironment() {
        return this.environment;
    }

    public int hashCode() {
        String str = this.actionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Environment environment = this.environment;
        return iHashCode + (environment != null ? environment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActionRegisterBody(actionId=" + this.actionId + ", environment=" + this.environment + ")";
    }
}
