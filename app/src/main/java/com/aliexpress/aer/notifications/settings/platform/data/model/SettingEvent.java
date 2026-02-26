package com.aliexpress.aer.notifications.settings.platform.data.model;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/settings/platform/data/model/SettingEvent;", "", "subscriptionCode", "", "isChecked", "", "notificationType", "", "<init>", "(IZLjava/lang/String;)V", "getSubscriptionCode", "()I", "()Z", "getNotificationType", "()Ljava/lang/String;", "settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class SettingEvent {
    private final boolean isChecked;

    @NotNull
    private final String notificationType;
    private final int subscriptionCode;

    public SettingEvent(int i11, boolean z11, @NotNull String notificationType) {
        Intrinsics.checkNotNullParameter(notificationType, "notificationType");
        this.subscriptionCode = i11;
        this.isChecked = z11;
        this.notificationType = notificationType;
    }

    @NotNull
    public final String getNotificationType() {
        return this.notificationType;
    }

    public final int getSubscriptionCode() {
        return this.subscriptionCode;
    }

    /* renamed from: isChecked, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }
}
