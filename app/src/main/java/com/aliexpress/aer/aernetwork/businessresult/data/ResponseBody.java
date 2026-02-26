package com.aliexpress.aer.aernetwork.businessresult.data;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/aer/aernetwork/businessresult/data/ResponseBody;", "T", "", "", "code", "statusCode", "head", AgooConstants.MESSAGE_BODY, "<init>", "(IILjava/lang/Object;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getCode", "getStatusCode", "Ljava/lang/Object;", "getHead", "()Ljava/lang/Object;", "a", "aernetwork_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ResponseBody<T> {

    @SerializedName(AgooConstants.MESSAGE_BODY)
    private final T body;

    @SerializedName("code")
    private final int code;

    @SerializedName("head")
    @NotNull
    private final Object head;

    @SerializedName("statusCode")
    private final int statusCode;

    public ResponseBody(int i11, int i12, @NotNull Object head, T t11) {
        Intrinsics.checkNotNullParameter(head, "head");
        this.code = i11;
        this.statusCode = i12;
        this.head = head;
        this.body = t11;
    }

    /* renamed from: a, reason: from getter */
    public final Object getBody() {
        return this.body;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponseBody)) {
            return false;
        }
        ResponseBody responseBody = (ResponseBody) other;
        return this.code == responseBody.code && this.statusCode == responseBody.statusCode && Intrinsics.areEqual(this.head, responseBody.head) && Intrinsics.areEqual(this.body, responseBody.body);
    }

    public int hashCode() {
        int iHashCode = ((((this.code * 31) + this.statusCode) * 31) + this.head.hashCode()) * 31;
        T t11 = this.body;
        return iHashCode + (t11 == null ? 0 : t11.hashCode());
    }

    public String toString() {
        return "ResponseBody(code=" + this.code + ", statusCode=" + this.statusCode + ", head=" + this.head + ", body=" + this.body + ")";
    }
}
