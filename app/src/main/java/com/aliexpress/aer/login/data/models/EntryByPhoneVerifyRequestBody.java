package com.aliexpress.aer.login.data.models;

import androidx.annotation.Keep;
import com.aliexpress.aer.login.tools.EntrySource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/EntryByPhoneVerifyRequestBody;", "", "flowSessionId", "", "code", "entrySource", "Lcom/aliexpress/aer/login/tools/EntrySource;", "sessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/tools/EntrySource;Ljava/lang/String;)V", "getFlowSessionId", "()Ljava/lang/String;", "getCode", "getEntrySource", "()Lcom/aliexpress/aer/login/tools/EntrySource;", "getSessionId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EntryByPhoneVerifyRequestBody {

    @NotNull
    private final String code;

    @NotNull
    private final EntrySource entrySource;

    @NotNull
    private final String flowSessionId;

    @Nullable
    private final String sessionId;

    public EntryByPhoneVerifyRequestBody(@NotNull String flowSessionId, @NotNull String code, @NotNull EntrySource entrySource, @Nullable String str) {
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(entrySource, "entrySource");
        this.flowSessionId = flowSessionId;
        this.code = code;
        this.entrySource = entrySource;
        this.sessionId = str;
    }

    public static /* synthetic */ EntryByPhoneVerifyRequestBody copy$default(EntryByPhoneVerifyRequestBody entryByPhoneVerifyRequestBody, String str, String str2, EntrySource entrySource, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = entryByPhoneVerifyRequestBody.flowSessionId;
        }
        if ((i11 & 2) != 0) {
            str2 = entryByPhoneVerifyRequestBody.code;
        }
        if ((i11 & 4) != 0) {
            entrySource = entryByPhoneVerifyRequestBody.entrySource;
        }
        if ((i11 & 8) != 0) {
            str3 = entryByPhoneVerifyRequestBody.sessionId;
        }
        return entryByPhoneVerifyRequestBody.copy(str, str2, entrySource, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getFlowSessionId() {
        return this.flowSessionId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final EntrySource getEntrySource() {
        return this.entrySource;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final EntryByPhoneVerifyRequestBody copy(@NotNull String flowSessionId, @NotNull String code, @NotNull EntrySource entrySource, @Nullable String sessionId) {
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(entrySource, "entrySource");
        return new EntryByPhoneVerifyRequestBody(flowSessionId, code, entrySource, sessionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryByPhoneVerifyRequestBody)) {
            return false;
        }
        EntryByPhoneVerifyRequestBody entryByPhoneVerifyRequestBody = (EntryByPhoneVerifyRequestBody) other;
        return Intrinsics.areEqual(this.flowSessionId, entryByPhoneVerifyRequestBody.flowSessionId) && Intrinsics.areEqual(this.code, entryByPhoneVerifyRequestBody.code) && this.entrySource == entryByPhoneVerifyRequestBody.entrySource && Intrinsics.areEqual(this.sessionId, entryByPhoneVerifyRequestBody.sessionId);
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final EntrySource getEntrySource() {
        return this.entrySource;
    }

    @NotNull
    public final String getFlowSessionId() {
        return this.flowSessionId;
    }

    @Nullable
    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        int iHashCode = ((((this.flowSessionId.hashCode() * 31) + this.code.hashCode()) * 31) + this.entrySource.hashCode()) * 31;
        String str = this.sessionId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "EntryByPhoneVerifyRequestBody(flowSessionId=" + this.flowSessionId + ", code=" + this.code + ", entrySource=" + this.entrySource + ", sessionId=" + this.sessionId + ")";
    }
}
