package com.p130vk.sdk.api.notifications.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0000HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JJ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\nHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00008\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, m57991d2 = {"Lcom/vk/sdk/api/notifications/dto/NotificationsNotification;", "", "date", "", "feedback", "Lcom/vk/sdk/api/notifications/dto/NotificationsFeedback;", "parent", "reply", "Lcom/vk/sdk/api/notifications/dto/NotificationsReply;", "type", "", "(Ljava/lang/Integer;Lcom/vk/sdk/api/notifications/dto/NotificationsFeedback;Lcom/vk/sdk/api/notifications/dto/NotificationsNotification;Lcom/vk/sdk/api/notifications/dto/NotificationsReply;Ljava/lang/String;)V", "getDate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFeedback", "()Lcom/vk/sdk/api/notifications/dto/NotificationsFeedback;", "getParent", "()Lcom/vk/sdk/api/notifications/dto/NotificationsNotification;", "getReply", "()Lcom/vk/sdk/api/notifications/dto/NotificationsReply;", "getType", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Lcom/vk/sdk/api/notifications/dto/NotificationsFeedback;Lcom/vk/sdk/api/notifications/dto/NotificationsNotification;Lcom/vk/sdk/api/notifications/dto/NotificationsReply;Ljava/lang/String;)Lcom/vk/sdk/api/notifications/dto/NotificationsNotification;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NotificationsNotification {

    @SerializedName("date")
    @Nullable
    private final Integer date;

    @SerializedName("feedback")
    @Nullable
    private final NotificationsFeedback feedback;

    @SerializedName("parent")
    @Nullable
    private final NotificationsNotification parent;

    @SerializedName("reply")
    @Nullable
    private final NotificationsReply reply;

    @SerializedName("type")
    @Nullable
    private final String type;

    public NotificationsNotification() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ NotificationsNotification copy$default(NotificationsNotification notificationsNotification, Integer num, NotificationsFeedback notificationsFeedback, NotificationsNotification notificationsNotification2, NotificationsReply notificationsReply, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = notificationsNotification.date;
        }
        if ((i11 & 2) != 0) {
            notificationsFeedback = notificationsNotification.feedback;
        }
        if ((i11 & 4) != 0) {
            notificationsNotification2 = notificationsNotification.parent;
        }
        if ((i11 & 8) != 0) {
            notificationsReply = notificationsNotification.reply;
        }
        if ((i11 & 16) != 0) {
            str = notificationsNotification.type;
        }
        String str2 = str;
        NotificationsNotification notificationsNotification3 = notificationsNotification2;
        return notificationsNotification.copy(num, notificationsFeedback, notificationsNotification3, notificationsReply, str2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final NotificationsFeedback getFeedback() {
        return this.feedback;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final NotificationsNotification getParent() {
        return this.parent;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final NotificationsReply getReply() {
        return this.reply;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final NotificationsNotification copy(@Nullable Integer date, @Nullable NotificationsFeedback feedback, @Nullable NotificationsNotification parent, @Nullable NotificationsReply reply, @Nullable String type) {
        return new NotificationsNotification(date, feedback, parent, reply, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationsNotification)) {
            return false;
        }
        NotificationsNotification notificationsNotification = (NotificationsNotification) other;
        return Intrinsics.areEqual(this.date, notificationsNotification.date) && Intrinsics.areEqual(this.feedback, notificationsNotification.feedback) && Intrinsics.areEqual(this.parent, notificationsNotification.parent) && Intrinsics.areEqual(this.reply, notificationsNotification.reply) && Intrinsics.areEqual(this.type, notificationsNotification.type);
    }

    @Nullable
    public final Integer getDate() {
        return this.date;
    }

    @Nullable
    public final NotificationsFeedback getFeedback() {
        return this.feedback;
    }

    @Nullable
    public final NotificationsNotification getParent() {
        return this.parent;
    }

    @Nullable
    public final NotificationsReply getReply() {
        return this.reply;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.date;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        NotificationsFeedback notificationsFeedback = this.feedback;
        int iHashCode2 = (iHashCode + (notificationsFeedback == null ? 0 : notificationsFeedback.hashCode())) * 31;
        NotificationsNotification notificationsNotification = this.parent;
        int iHashCode3 = (iHashCode2 + (notificationsNotification == null ? 0 : notificationsNotification.hashCode())) * 31;
        NotificationsReply notificationsReply = this.reply;
        int iHashCode4 = (iHashCode3 + (notificationsReply == null ? 0 : notificationsReply.hashCode())) * 31;
        String str = this.type;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NotificationsNotification(date=" + this.date + ", feedback=" + this.feedback + ", parent=" + this.parent + ", reply=" + this.reply + ", type=" + this.type + ")";
    }

    public NotificationsNotification(@Nullable Integer num, @Nullable NotificationsFeedback notificationsFeedback, @Nullable NotificationsNotification notificationsNotification, @Nullable NotificationsReply notificationsReply, @Nullable String str) {
        this.date = num;
        this.feedback = notificationsFeedback;
        this.parent = notificationsNotification;
        this.reply = notificationsReply;
        this.type = str;
    }

    public /* synthetic */ NotificationsNotification(Integer num, NotificationsFeedback notificationsFeedback, NotificationsNotification notificationsNotification, NotificationsReply notificationsReply, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : notificationsFeedback, (i11 & 4) != 0 ? null : notificationsNotification, (i11 & 8) != 0 ? null : notificationsReply, (i11 & 16) != 0 ? null : str);
    }
}
