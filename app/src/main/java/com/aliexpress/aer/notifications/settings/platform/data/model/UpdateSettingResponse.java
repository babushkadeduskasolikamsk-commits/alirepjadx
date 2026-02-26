package com.aliexpress.aer.notifications.settings.platform.data.model;

import androidx.paging.AbstractC2394o;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/settings/platform/data/model/UpdateSettingResponse;", "", "success", "", "<init>", "(Z)V", "getSuccess", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UpdateSettingResponse {
    private final boolean success;

    public UpdateSettingResponse(boolean z11) {
        this.success = z11;
    }

    public static /* synthetic */ UpdateSettingResponse copy$default(UpdateSettingResponse updateSettingResponse, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = updateSettingResponse.success;
        }
        return updateSettingResponse.copy(z11);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    @NotNull
    public final UpdateSettingResponse copy(boolean success) {
        return new UpdateSettingResponse(success);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UpdateSettingResponse) && this.success == ((UpdateSettingResponse) other).success;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return AbstractC2394o.m11299a(this.success);
    }

    @NotNull
    public String toString() {
        return "UpdateSettingResponse(success=" + this.success + ")";
    }
}
