package com.p130vk.sdk.api.messages.dto;

import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016JD\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesHistoryAttachment;", "", "attachment", "Lcom/vk/sdk/api/messages/dto/MessagesHistoryMessageAttachment;", "messageId", "", "fromId", "Lcom/vk/dto/common/id/UserId;", "forwardLevel", "wasListened", "", "(Lcom/vk/sdk/api/messages/dto/MessagesHistoryMessageAttachment;ILcom/vk/dto/common/id/UserId;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getAttachment", "()Lcom/vk/sdk/api/messages/dto/MessagesHistoryMessageAttachment;", "getForwardLevel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFromId", "()Lcom/vk/dto/common/id/UserId;", "getMessageId", "()I", "getWasListened", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/vk/sdk/api/messages/dto/MessagesHistoryMessageAttachment;ILcom/vk/dto/common/id/UserId;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/vk/sdk/api/messages/dto/MessagesHistoryAttachment;", "equals", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesHistoryAttachment {

    @SerializedName("attachment")
    @NotNull
    private final MessagesHistoryMessageAttachment attachment;

    @SerializedName("forward_level")
    @Nullable
    private final Integer forwardLevel;

    @SerializedName("from_id")
    @NotNull
    private final UserId fromId;

    @SerializedName(Constants.MessagePayloadKeys.MSGID_SERVER)
    private final int messageId;

    @SerializedName("was_listened")
    @Nullable
    private final Boolean wasListened;

    public MessagesHistoryAttachment(@NotNull MessagesHistoryMessageAttachment attachment, int i11, @NotNull UserId fromId, @Nullable Integer num, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        Intrinsics.checkNotNullParameter(fromId, "fromId");
        this.attachment = attachment;
        this.messageId = i11;
        this.fromId = fromId;
        this.forwardLevel = num;
        this.wasListened = bool;
    }

    public static /* synthetic */ MessagesHistoryAttachment copy$default(MessagesHistoryAttachment messagesHistoryAttachment, MessagesHistoryMessageAttachment messagesHistoryMessageAttachment, int i11, UserId userId, Integer num, Boolean bool, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            messagesHistoryMessageAttachment = messagesHistoryAttachment.attachment;
        }
        if ((i12 & 2) != 0) {
            i11 = messagesHistoryAttachment.messageId;
        }
        if ((i12 & 4) != 0) {
            userId = messagesHistoryAttachment.fromId;
        }
        if ((i12 & 8) != 0) {
            num = messagesHistoryAttachment.forwardLevel;
        }
        if ((i12 & 16) != 0) {
            bool = messagesHistoryAttachment.wasListened;
        }
        Boolean bool2 = bool;
        UserId userId2 = userId;
        return messagesHistoryAttachment.copy(messagesHistoryMessageAttachment, i11, userId2, num, bool2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final MessagesHistoryMessageAttachment getAttachment() {
        return this.attachment;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMessageId() {
        return this.messageId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final UserId getFromId() {
        return this.fromId;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getForwardLevel() {
        return this.forwardLevel;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Boolean getWasListened() {
        return this.wasListened;
    }

    @NotNull
    public final MessagesHistoryAttachment copy(@NotNull MessagesHistoryMessageAttachment attachment, int messageId, @NotNull UserId fromId, @Nullable Integer forwardLevel, @Nullable Boolean wasListened) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        Intrinsics.checkNotNullParameter(fromId, "fromId");
        return new MessagesHistoryAttachment(attachment, messageId, fromId, forwardLevel, wasListened);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesHistoryAttachment)) {
            return false;
        }
        MessagesHistoryAttachment messagesHistoryAttachment = (MessagesHistoryAttachment) other;
        return Intrinsics.areEqual(this.attachment, messagesHistoryAttachment.attachment) && this.messageId == messagesHistoryAttachment.messageId && Intrinsics.areEqual(this.fromId, messagesHistoryAttachment.fromId) && Intrinsics.areEqual(this.forwardLevel, messagesHistoryAttachment.forwardLevel) && Intrinsics.areEqual(this.wasListened, messagesHistoryAttachment.wasListened);
    }

    @NotNull
    public final MessagesHistoryMessageAttachment getAttachment() {
        return this.attachment;
    }

    @Nullable
    public final Integer getForwardLevel() {
        return this.forwardLevel;
    }

    @NotNull
    public final UserId getFromId() {
        return this.fromId;
    }

    public final int getMessageId() {
        return this.messageId;
    }

    @Nullable
    public final Boolean getWasListened() {
        return this.wasListened;
    }

    public int hashCode() {
        int iHashCode = ((((this.attachment.hashCode() * 31) + this.messageId) * 31) + this.fromId.hashCode()) * 31;
        Integer num = this.forwardLevel;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.wasListened;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessagesHistoryAttachment(attachment=" + this.attachment + ", messageId=" + this.messageId + ", fromId=" + this.fromId + ", forwardLevel=" + this.forwardLevel + ", wasListened=" + this.wasListened + ")";
    }

    public /* synthetic */ MessagesHistoryAttachment(MessagesHistoryMessageAttachment messagesHistoryMessageAttachment, int i11, UserId userId, Integer num, Boolean bool, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(messagesHistoryMessageAttachment, i11, userId, (i12 & 8) != 0 ? null : num, (i12 & 16) != 0 ? null : bool);
    }
}
