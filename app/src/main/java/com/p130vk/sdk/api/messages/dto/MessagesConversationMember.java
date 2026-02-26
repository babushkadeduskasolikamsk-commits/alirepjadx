package com.p130vk.sdk.api.messages.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.dto.common.p132id.UserId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0014Jl\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u000bHÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0007\u0010\u000fR\u001a\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\t\u0010\u000fR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\b\u0010\u000fR\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014¨\u0006'"}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesConversationMember;", "", "memberId", "Lcom/vk/dto/common/id/UserId;", "canKick", "", "invitedBy", "isAdmin", "isOwner", "isMessageRequest", "joinDate", "", "requestDate", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/Boolean;Lcom/vk/dto/common/id/UserId;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCanKick", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getInvitedBy", "()Lcom/vk/dto/common/id/UserId;", "getJoinDate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMemberId", "getRequestDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/Boolean;Lcom/vk/dto/common/id/UserId;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/vk/sdk/api/messages/dto/MessagesConversationMember;", "equals", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesConversationMember {

    @SerializedName("can_kick")
    @Nullable
    private final Boolean canKick;

    @SerializedName("invited_by")
    @Nullable
    private final UserId invitedBy;

    @SerializedName("is_admin")
    @Nullable
    private final Boolean isAdmin;

    @SerializedName("is_message_request")
    @Nullable
    private final Boolean isMessageRequest;

    @SerializedName("is_owner")
    @Nullable
    private final Boolean isOwner;

    @SerializedName("join_date")
    @Nullable
    private final Integer joinDate;

    @SerializedName("member_id")
    @NotNull
    private final UserId memberId;

    @SerializedName("request_date")
    @Nullable
    private final Integer requestDate;

    public MessagesConversationMember(@NotNull UserId memberId, @Nullable Boolean bool, @Nullable UserId userId, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Integer num, @Nullable Integer num2) {
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        this.memberId = memberId;
        this.canKick = bool;
        this.invitedBy = userId;
        this.isAdmin = bool2;
        this.isOwner = bool3;
        this.isMessageRequest = bool4;
        this.joinDate = num;
        this.requestDate = num2;
    }

    public static /* synthetic */ MessagesConversationMember copy$default(MessagesConversationMember messagesConversationMember, UserId userId, Boolean bool, UserId userId2, Boolean bool2, Boolean bool3, Boolean bool4, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            userId = messagesConversationMember.memberId;
        }
        if ((i11 & 2) != 0) {
            bool = messagesConversationMember.canKick;
        }
        if ((i11 & 4) != 0) {
            userId2 = messagesConversationMember.invitedBy;
        }
        if ((i11 & 8) != 0) {
            bool2 = messagesConversationMember.isAdmin;
        }
        if ((i11 & 16) != 0) {
            bool3 = messagesConversationMember.isOwner;
        }
        if ((i11 & 32) != 0) {
            bool4 = messagesConversationMember.isMessageRequest;
        }
        if ((i11 & 64) != 0) {
            num = messagesConversationMember.joinDate;
        }
        if ((i11 & 128) != 0) {
            num2 = messagesConversationMember.requestDate;
        }
        Integer num3 = num;
        Integer num4 = num2;
        Boolean bool5 = bool3;
        Boolean bool6 = bool4;
        return messagesConversationMember.copy(userId, bool, userId2, bool2, bool5, bool6, num3, num4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UserId getMemberId() {
        return this.memberId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Boolean getCanKick() {
        return this.canKick;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final UserId getInvitedBy() {
        return this.invitedBy;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Boolean getIsAdmin() {
        return this.isAdmin;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Boolean getIsOwner() {
        return this.isOwner;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Boolean getIsMessageRequest() {
        return this.isMessageRequest;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getJoinDate() {
        return this.joinDate;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getRequestDate() {
        return this.requestDate;
    }

    @NotNull
    public final MessagesConversationMember copy(@NotNull UserId memberId, @Nullable Boolean canKick, @Nullable UserId invitedBy, @Nullable Boolean isAdmin, @Nullable Boolean isOwner, @Nullable Boolean isMessageRequest, @Nullable Integer joinDate, @Nullable Integer requestDate) {
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        return new MessagesConversationMember(memberId, canKick, invitedBy, isAdmin, isOwner, isMessageRequest, joinDate, requestDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesConversationMember)) {
            return false;
        }
        MessagesConversationMember messagesConversationMember = (MessagesConversationMember) other;
        return Intrinsics.areEqual(this.memberId, messagesConversationMember.memberId) && Intrinsics.areEqual(this.canKick, messagesConversationMember.canKick) && Intrinsics.areEqual(this.invitedBy, messagesConversationMember.invitedBy) && Intrinsics.areEqual(this.isAdmin, messagesConversationMember.isAdmin) && Intrinsics.areEqual(this.isOwner, messagesConversationMember.isOwner) && Intrinsics.areEqual(this.isMessageRequest, messagesConversationMember.isMessageRequest) && Intrinsics.areEqual(this.joinDate, messagesConversationMember.joinDate) && Intrinsics.areEqual(this.requestDate, messagesConversationMember.requestDate);
    }

    @Nullable
    public final Boolean getCanKick() {
        return this.canKick;
    }

    @Nullable
    public final UserId getInvitedBy() {
        return this.invitedBy;
    }

    @Nullable
    public final Integer getJoinDate() {
        return this.joinDate;
    }

    @NotNull
    public final UserId getMemberId() {
        return this.memberId;
    }

    @Nullable
    public final Integer getRequestDate() {
        return this.requestDate;
    }

    public int hashCode() {
        int iHashCode = this.memberId.hashCode() * 31;
        Boolean bool = this.canKick;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        UserId userId = this.invitedBy;
        int iHashCode3 = (iHashCode2 + (userId == null ? 0 : userId.hashCode())) * 31;
        Boolean bool2 = this.isAdmin;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isOwner;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isMessageRequest;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num = this.joinDate;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.requestDate;
        return iHashCode7 + (num2 != null ? num2.hashCode() : 0);
    }

    @Nullable
    public final Boolean isAdmin() {
        return this.isAdmin;
    }

    @Nullable
    public final Boolean isMessageRequest() {
        return this.isMessageRequest;
    }

    @Nullable
    public final Boolean isOwner() {
        return this.isOwner;
    }

    @NotNull
    public String toString() {
        return "MessagesConversationMember(memberId=" + this.memberId + ", canKick=" + this.canKick + ", invitedBy=" + this.invitedBy + ", isAdmin=" + this.isAdmin + ", isOwner=" + this.isOwner + ", isMessageRequest=" + this.isMessageRequest + ", joinDate=" + this.joinDate + ", requestDate=" + this.requestDate + ")";
    }

    public /* synthetic */ MessagesConversationMember(UserId userId, Boolean bool, UserId userId2, Boolean bool2, Boolean bool3, Boolean bool4, Integer num, Integer num2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(userId, (i11 & 2) != 0 ? null : bool, (i11 & 4) != 0 ? null : userId2, (i11 & 8) != 0 ? null : bool2, (i11 & 16) != 0 ? null : bool3, (i11 & 32) != 0 ? null : bool4, (i11 & 64) != 0 ? null : num, (i11 & 128) != 0 ? null : num2);
    }
}
