package com.aliexpress.aer.notifications.settings.platform.data.mixer;

import androidx.annotation.Keep;
import androidx.paging.AbstractC2394o;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/settings/platform/data/mixer/MixerUpdateSettingBody;", "", "subscriptionCode", "", "isChecked", "", "<init>", "(IZ)V", "getSubscriptionCode", "()I", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MixerUpdateSettingBody {
    private final boolean isChecked;
    private final int subscriptionCode;

    public MixerUpdateSettingBody(int i11, boolean z11) {
        this.subscriptionCode = i11;
        this.isChecked = z11;
    }

    public static /* synthetic */ MixerUpdateSettingBody copy$default(MixerUpdateSettingBody mixerUpdateSettingBody, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = mixerUpdateSettingBody.subscriptionCode;
        }
        if ((i12 & 2) != 0) {
            z11 = mixerUpdateSettingBody.isChecked;
        }
        return mixerUpdateSettingBody.copy(i11, z11);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSubscriptionCode() {
        return this.subscriptionCode;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    @NotNull
    public final MixerUpdateSettingBody copy(int subscriptionCode, boolean isChecked) {
        return new MixerUpdateSettingBody(subscriptionCode, isChecked);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MixerUpdateSettingBody)) {
            return false;
        }
        MixerUpdateSettingBody mixerUpdateSettingBody = (MixerUpdateSettingBody) other;
        return this.subscriptionCode == mixerUpdateSettingBody.subscriptionCode && this.isChecked == mixerUpdateSettingBody.isChecked;
    }

    public final int getSubscriptionCode() {
        return this.subscriptionCode;
    }

    public int hashCode() {
        return (this.subscriptionCode * 31) + AbstractC2394o.m11299a(this.isChecked);
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    @NotNull
    public String toString() {
        return "MixerUpdateSettingBody(subscriptionCode=" + this.subscriptionCode + ", isChecked=" + this.isChecked + ")";
    }
}
