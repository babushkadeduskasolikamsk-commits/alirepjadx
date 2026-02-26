package com.aliexpress.aer.change.data.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/change/data/models/ChangePhonePrepareChangeRequestBody;", "", "mobilePhone", "", "flowSessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMobilePhone", "()Ljava/lang/String;", "getFlowSessionId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ChangePhonePrepareChangeRequestBody {

    @NotNull
    private final String flowSessionId;

    @NotNull
    private final String mobilePhone;

    public ChangePhonePrepareChangeRequestBody(@NotNull String mobilePhone, @NotNull String flowSessionId) {
        Intrinsics.checkNotNullParameter(mobilePhone, "mobilePhone");
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        this.mobilePhone = mobilePhone;
        this.flowSessionId = flowSessionId;
    }

    public static /* synthetic */ ChangePhonePrepareChangeRequestBody copy$default(ChangePhonePrepareChangeRequestBody changePhonePrepareChangeRequestBody, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = changePhonePrepareChangeRequestBody.mobilePhone;
        }
        if ((i11 & 2) != 0) {
            str2 = changePhonePrepareChangeRequestBody.flowSessionId;
        }
        return changePhonePrepareChangeRequestBody.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getMobilePhone() {
        return this.mobilePhone;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFlowSessionId() {
        return this.flowSessionId;
    }

    @NotNull
    public final ChangePhonePrepareChangeRequestBody copy(@NotNull String mobilePhone, @NotNull String flowSessionId) {
        Intrinsics.checkNotNullParameter(mobilePhone, "mobilePhone");
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        return new ChangePhonePrepareChangeRequestBody(mobilePhone, flowSessionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChangePhonePrepareChangeRequestBody)) {
            return false;
        }
        ChangePhonePrepareChangeRequestBody changePhonePrepareChangeRequestBody = (ChangePhonePrepareChangeRequestBody) other;
        return Intrinsics.areEqual(this.mobilePhone, changePhonePrepareChangeRequestBody.mobilePhone) && Intrinsics.areEqual(this.flowSessionId, changePhonePrepareChangeRequestBody.flowSessionId);
    }

    @NotNull
    public final String getFlowSessionId() {
        return this.flowSessionId;
    }

    @NotNull
    public final String getMobilePhone() {
        return this.mobilePhone;
    }

    public int hashCode() {
        return (this.mobilePhone.hashCode() * 31) + this.flowSessionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChangePhonePrepareChangeRequestBody(mobilePhone=" + this.mobilePhone + ", flowSessionId=" + this.flowSessionId + ")";
    }
}
