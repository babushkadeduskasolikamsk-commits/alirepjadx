package com.aliexpress.aer.login.data.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Keep
@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/ActionSuggestBindSuggestBody;", "", "actionId", "", "accountId", "", "<init>", "(Ljava/lang/String;J)V", "getActionId", "()Ljava/lang/String;", "getAccountId", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ActionSuggestBindSuggestBody {
    private final long accountId;

    @Nullable
    private final String actionId;

    public ActionSuggestBindSuggestBody(@Nullable String str, long j11) {
        this.actionId = str;
        this.accountId = j11;
    }

    public static /* synthetic */ ActionSuggestBindSuggestBody copy$default(ActionSuggestBindSuggestBody actionSuggestBindSuggestBody, String str, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = actionSuggestBindSuggestBody.actionId;
        }
        if ((i11 & 2) != 0) {
            j11 = actionSuggestBindSuggestBody.accountId;
        }
        return actionSuggestBindSuggestBody.copy(str, j11);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAccountId() {
        return this.accountId;
    }

    @NotNull
    public final ActionSuggestBindSuggestBody copy(@Nullable String actionId, long accountId) {
        return new ActionSuggestBindSuggestBody(actionId, accountId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionSuggestBindSuggestBody)) {
            return false;
        }
        ActionSuggestBindSuggestBody actionSuggestBindSuggestBody = (ActionSuggestBindSuggestBody) other;
        return Intrinsics.areEqual(this.actionId, actionSuggestBindSuggestBody.actionId) && this.accountId == actionSuggestBindSuggestBody.accountId;
    }

    public final long getAccountId() {
        return this.accountId;
    }

    @Nullable
    public final String getActionId() {
        return this.actionId;
    }

    public int hashCode() {
        String str = this.actionId;
        return ((str == null ? 0 : str.hashCode()) * 31) + AbstractC0051k.m126a(this.accountId);
    }

    @NotNull
    public String toString() {
        return "ActionSuggestBindSuggestBody(actionId=" + this.actionId + ", accountId=" + this.accountId + ")";
    }
}
