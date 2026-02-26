package com.aliexpress.aer.delivery.address.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/presentation/model/Notification;", "", "style", "Lcom/aliexpress/aer/delivery/address/presentation/model/NotificationStyle;", "type", "Lcom/aliexpress/aer/delivery/address/presentation/model/NotificationType;", "<init>", "(Lcom/aliexpress/aer/delivery/address/presentation/model/NotificationStyle;Lcom/aliexpress/aer/delivery/address/presentation/model/NotificationType;)V", "getStyle", "()Lcom/aliexpress/aer/delivery/address/presentation/model/NotificationStyle;", "getType", "()Lcom/aliexpress/aer/delivery/address/presentation/model/NotificationType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Notification {

    @NotNull
    private final NotificationStyle style;

    @NotNull
    private final NotificationType type;

    public Notification(@NotNull NotificationStyle style, @NotNull NotificationType type) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(type, "type");
        this.style = style;
        this.type = type;
    }

    public static /* synthetic */ Notification copy$default(Notification notification, NotificationStyle notificationStyle, NotificationType notificationType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            notificationStyle = notification.style;
        }
        if ((i11 & 2) != 0) {
            notificationType = notification.type;
        }
        return notification.copy(notificationStyle, notificationType);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final NotificationStyle getStyle() {
        return this.style;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final NotificationType getType() {
        return this.type;
    }

    @NotNull
    public final Notification copy(@NotNull NotificationStyle style, @NotNull NotificationType type) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(type, "type");
        return new Notification(style, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Notification)) {
            return false;
        }
        Notification notification = (Notification) other;
        return this.style == notification.style && Intrinsics.areEqual(this.type, notification.type);
    }

    @NotNull
    public final NotificationStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final NotificationType getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.style.hashCode() * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "Notification(style=" + this.style + ", type=" + this.type + ")";
    }
}
