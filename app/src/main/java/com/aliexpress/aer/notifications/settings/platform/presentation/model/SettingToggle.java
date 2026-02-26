package com.aliexpress.aer.notifications.settings.platform.presentation.model;

import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/settings/platform/presentation/model/SettingToggle;", "Lcom/aliexpress/aer/notifications/settings/platform/presentation/model/NotificationSettingsItem;", ShareConstants.SHARE_TITLE, "", "description", "isChecked", "", "notificationType", "subscriptionCode", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)V", "getTitle", "()Ljava/lang/String;", "getDescription", "()Z", "setChecked", "(Z)V", "getNotificationType", "getSubscriptionCode", "()I", "settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class SettingToggle implements NotificationSettingsItem {

    @NotNull
    private final String description;
    private boolean isChecked;

    @NotNull
    private final String notificationType;
    private final int subscriptionCode;

    @NotNull
    private final String title;

    public SettingToggle(@NotNull String title, @NotNull String description, boolean z11, @NotNull String notificationType, int i11) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(notificationType, "notificationType");
        this.title = title;
        this.description = description;
        this.isChecked = z11;
        this.notificationType = notificationType;
        this.subscriptionCode = i11;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getNotificationType() {
        return this.notificationType;
    }

    public final int getSubscriptionCode() {
        return this.subscriptionCode;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: isChecked, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public final void setChecked(boolean z11) {
        this.isChecked = z11;
    }
}
