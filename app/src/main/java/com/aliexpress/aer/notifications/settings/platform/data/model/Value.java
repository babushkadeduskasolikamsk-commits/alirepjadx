package com.aliexpress.aer.notifications.settings.platform.data.model;

import androidx.annotation.Keep;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JR\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\bHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u0005\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000e¨\u0006%"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/settings/platform/data/model/Value;", "", "actionTitle", "", "description", "isChecked", "", "subscriptionCode", "", "notificationType", ShareConstants.SHARE_TITLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getActionTitle", "()Ljava/lang/String;", "getDescription", "()Ljava/lang/Boolean;", "setChecked", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSubscriptionCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNotificationType", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/aliexpress/aer/notifications/settings/platform/data/model/Value;", "equals", "other", "hashCode", "toString", "settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Value {

    @Nullable
    private final String actionTitle;

    @NotNull
    private final String description;

    @Nullable
    private Boolean isChecked;

    @Nullable
    private final String notificationType;

    @Nullable
    private final Integer subscriptionCode;

    @NotNull
    private final String title;

    public Value(@Nullable String str, @NotNull String description, @Nullable Boolean bool, @Nullable Integer num, @Nullable String str2, @NotNull String title) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(title, "title");
        this.actionTitle = str;
        this.description = description;
        this.isChecked = bool;
        this.subscriptionCode = num;
        this.notificationType = str2;
        this.title = title;
    }

    public static /* synthetic */ Value copy$default(Value value, String str, String str2, Boolean bool, Integer num, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = value.actionTitle;
        }
        if ((i11 & 2) != 0) {
            str2 = value.description;
        }
        if ((i11 & 4) != 0) {
            bool = value.isChecked;
        }
        if ((i11 & 8) != 0) {
            num = value.subscriptionCode;
        }
        if ((i11 & 16) != 0) {
            str3 = value.notificationType;
        }
        if ((i11 & 32) != 0) {
            str4 = value.title;
        }
        String str5 = str3;
        String str6 = str4;
        return value.copy(str, str2, bool, num, str5, str6);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getActionTitle() {
        return this.actionTitle;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Boolean getIsChecked() {
        return this.isChecked;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getSubscriptionCode() {
        return this.subscriptionCode;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getNotificationType() {
        return this.notificationType;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final Value copy(@Nullable String actionTitle, @NotNull String description, @Nullable Boolean isChecked, @Nullable Integer subscriptionCode, @Nullable String notificationType, @NotNull String title) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(title, "title");
        return new Value(actionTitle, description, isChecked, subscriptionCode, notificationType, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Value)) {
            return false;
        }
        Value value = (Value) other;
        return Intrinsics.areEqual(this.actionTitle, value.actionTitle) && Intrinsics.areEqual(this.description, value.description) && Intrinsics.areEqual(this.isChecked, value.isChecked) && Intrinsics.areEqual(this.subscriptionCode, value.subscriptionCode) && Intrinsics.areEqual(this.notificationType, value.notificationType) && Intrinsics.areEqual(this.title, value.title);
    }

    @Nullable
    public final String getActionTitle() {
        return this.actionTitle;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getNotificationType() {
        return this.notificationType;
    }

    @Nullable
    public final Integer getSubscriptionCode() {
        return this.subscriptionCode;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.actionTitle;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.description.hashCode()) * 31;
        Boolean bool = this.isChecked;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.subscriptionCode;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.notificationType;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.title.hashCode();
    }

    @Nullable
    public final Boolean isChecked() {
        return this.isChecked;
    }

    public final void setChecked(@Nullable Boolean bool) {
        this.isChecked = bool;
    }

    @NotNull
    public String toString() {
        return "Value(actionTitle=" + this.actionTitle + ", description=" + this.description + ", isChecked=" + this.isChecked + ", subscriptionCode=" + this.subscriptionCode + ", notificationType=" + this.notificationType + ", title=" + this.title + ")";
    }
}
