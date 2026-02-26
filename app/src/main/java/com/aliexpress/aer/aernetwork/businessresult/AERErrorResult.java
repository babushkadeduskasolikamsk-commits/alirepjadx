package com.aliexpress.aer.aernetwork.businessresult;

import com.aliexpress.common.apibase.exception.AeResultException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u0003H\u0016J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/aernetwork/businessresult/AERErrorResult;", "Lcom/aliexpress/common/apibase/exception/AeResultException;", "code", "", "msg", "url", AgooConstants.MESSAGE_BODY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getMsg", "getUrl", "getBody", "getLocalizedMessage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aernetwork_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final /* data */ class AERErrorResult extends AeResultException {

    @Nullable
    private final String body;

    @NotNull
    private final String code;

    @NotNull
    private final String msg;

    @NotNull
    private final String url;

    public /* synthetic */ AERErrorResult(String str, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i11 & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ AERErrorResult copy$default(AERErrorResult aERErrorResult, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = aERErrorResult.code;
        }
        if ((i11 & 2) != 0) {
            str2 = aERErrorResult.msg;
        }
        if ((i11 & 4) != 0) {
            str3 = aERErrorResult.url;
        }
        if ((i11 & 8) != 0) {
            str4 = aERErrorResult.body;
        }
        return aERErrorResult.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    public final AERErrorResult copy(@NotNull String code, @NotNull String msg, @NotNull String url, @Nullable String body) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(url, "url");
        return new AERErrorResult(code, msg, url, body);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AERErrorResult)) {
            return false;
        }
        AERErrorResult aERErrorResult = (AERErrorResult) other;
        return Intrinsics.areEqual(this.code, aERErrorResult.code) && Intrinsics.areEqual(this.msg, aERErrorResult.msg) && Intrinsics.areEqual(this.url, aERErrorResult.url) && Intrinsics.areEqual(this.body, aERErrorResult.body);
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @Override // com.aliexpress.common.apibase.exception.AeResultException, java.lang.Throwable
    @NotNull
    public String getLocalizedMessage() {
        return super.getLocalizedMessage() + ", body: " + this.body;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((this.code.hashCode() * 31) + this.msg.hashCode()) * 31) + this.url.hashCode()) * 31;
        String str = this.body;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "AERErrorResult(code=" + this.code + ", msg=" + this.msg + ", url=" + this.url + ", body=" + this.body + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AERErrorResult(@NotNull String code, @NotNull String msg, @NotNull String url, @Nullable String str) {
        super(code, msg, url);
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(url, "url");
        this.code = code;
        this.msg = msg;
        this.url = url;
        this.body = str;
    }
}
