package com.p130vk.sdk.api.messages.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J`\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0005HÖ\u0001J\t\u0010)\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesMessageAction;", "", "type", "Lcom/vk/sdk/api/messages/dto/MessagesMessageActionStatus;", "conversationMessageId", "", "email", "", "memberId", "Lcom/vk/dto/common/id/UserId;", "message", "photo", "Lcom/vk/sdk/api/messages/dto/MessagesMessageActionPhoto;", "text", "(Lcom/vk/sdk/api/messages/dto/MessagesMessageActionStatus;Ljava/lang/Integer;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Lcom/vk/sdk/api/messages/dto/MessagesMessageActionPhoto;Ljava/lang/String;)V", "getConversationMessageId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEmail", "()Ljava/lang/String;", "getMemberId", "()Lcom/vk/dto/common/id/UserId;", "getMessage", "getPhoto", "()Lcom/vk/sdk/api/messages/dto/MessagesMessageActionPhoto;", "getText", "getType", "()Lcom/vk/sdk/api/messages/dto/MessagesMessageActionStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/vk/sdk/api/messages/dto/MessagesMessageActionStatus;Ljava/lang/Integer;Ljava/lang/String;Lcom/vk/dto/common/id/UserId;Ljava/lang/String;Lcom/vk/sdk/api/messages/dto/MessagesMessageActionPhoto;Ljava/lang/String;)Lcom/vk/sdk/api/messages/dto/MessagesMessageAction;", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesMessageAction {

    @SerializedName("conversation_message_id")
    @Nullable
    private final Integer conversationMessageId;

    @SerializedName("email")
    @Nullable
    private final String email;

    @SerializedName("member_id")
    @Nullable
    private final UserId memberId;

    @SerializedName("message")
    @Nullable
    private final String message;

    @SerializedName("photo")
    @Nullable
    private final MessagesMessageActionPhoto photo;

    @SerializedName("text")
    @Nullable
    private final String text;

    @SerializedName("type")
    @NotNull
    private final MessagesMessageActionStatus type;

    public MessagesMessageAction(@NotNull MessagesMessageActionStatus type, @Nullable Integer num, @Nullable String str, @Nullable UserId userId, @Nullable String str2, @Nullable MessagesMessageActionPhoto messagesMessageActionPhoto, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.conversationMessageId = num;
        this.email = str;
        this.memberId = userId;
        this.message = str2;
        this.photo = messagesMessageActionPhoto;
        this.text = str3;
    }

    public static /* synthetic */ MessagesMessageAction copy$default(MessagesMessageAction messagesMessageAction, MessagesMessageActionStatus messagesMessageActionStatus, Integer num, String str, UserId userId, String str2, MessagesMessageActionPhoto messagesMessageActionPhoto, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            messagesMessageActionStatus = messagesMessageAction.type;
        }
        if ((i11 & 2) != 0) {
            num = messagesMessageAction.conversationMessageId;
        }
        if ((i11 & 4) != 0) {
            str = messagesMessageAction.email;
        }
        if ((i11 & 8) != 0) {
            userId = messagesMessageAction.memberId;
        }
        if ((i11 & 16) != 0) {
            str2 = messagesMessageAction.message;
        }
        if ((i11 & 32) != 0) {
            messagesMessageActionPhoto = messagesMessageAction.photo;
        }
        if ((i11 & 64) != 0) {
            str3 = messagesMessageAction.text;
        }
        MessagesMessageActionPhoto messagesMessageActionPhoto2 = messagesMessageActionPhoto;
        String str4 = str3;
        String str5 = str2;
        String str6 = str;
        return messagesMessageAction.copy(messagesMessageActionStatus, num, str6, userId, str5, messagesMessageActionPhoto2, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final MessagesMessageActionStatus getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Integer getConversationMessageId() {
        return this.conversationMessageId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final UserId getMemberId() {
        return this.memberId;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final MessagesMessageActionPhoto getPhoto() {
        return this.photo;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final MessagesMessageAction copy(@NotNull MessagesMessageActionStatus type, @Nullable Integer conversationMessageId, @Nullable String email, @Nullable UserId memberId, @Nullable String message, @Nullable MessagesMessageActionPhoto photo, @Nullable String text) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new MessagesMessageAction(type, conversationMessageId, email, memberId, message, photo, text);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesMessageAction)) {
            return false;
        }
        MessagesMessageAction messagesMessageAction = (MessagesMessageAction) other;
        return this.type == messagesMessageAction.type && Intrinsics.areEqual(this.conversationMessageId, messagesMessageAction.conversationMessageId) && Intrinsics.areEqual(this.email, messagesMessageAction.email) && Intrinsics.areEqual(this.memberId, messagesMessageAction.memberId) && Intrinsics.areEqual(this.message, messagesMessageAction.message) && Intrinsics.areEqual(this.photo, messagesMessageAction.photo) && Intrinsics.areEqual(this.text, messagesMessageAction.text);
    }

    @Nullable
    public final Integer getConversationMessageId() {
        return this.conversationMessageId;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final UserId getMemberId() {
        return this.memberId;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final MessagesMessageActionPhoto getPhoto() {
        return this.photo;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final MessagesMessageActionStatus getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Integer num = this.conversationMessageId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.email;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        UserId userId = this.memberId;
        int iHashCode4 = (iHashCode3 + (userId == null ? 0 : userId.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MessagesMessageActionPhoto messagesMessageActionPhoto = this.photo;
        int iHashCode6 = (iHashCode5 + (messagesMessageActionPhoto == null ? 0 : messagesMessageActionPhoto.hashCode())) * 31;
        String str3 = this.text;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessagesMessageAction(type=" + this.type + ", conversationMessageId=" + this.conversationMessageId + ", email=" + this.email + ", memberId=" + this.memberId + ", message=" + this.message + ", photo=" + this.photo + ", text=" + this.text + ")";
    }

    public /* synthetic */ MessagesMessageAction(MessagesMessageActionStatus messagesMessageActionStatus, Integer num, String str, UserId userId, String str2, MessagesMessageActionPhoto messagesMessageActionPhoto, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(messagesMessageActionStatus, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : userId, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : messagesMessageActionPhoto, (i11 & 64) != 0 ? null : str3);
    }
}
