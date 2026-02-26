package com.p130vk.sdk.api.messages.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.groups.dto.GroupsGroupFull;
import com.p130vk.sdk.api.users.dto.UsersUserFull;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003JS\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006\""}, m57991d2 = {"Lcom/vk/sdk/api/messages/dto/MessagesGetConversationMembers;", "", "items", "", "Lcom/vk/sdk/api/messages/dto/MessagesConversationMember;", "count", "", "chatRestrictions", "Lcom/vk/sdk/api/messages/dto/MessagesChatRestrictions;", "profiles", "Lcom/vk/sdk/api/users/dto/UsersUserFull;", "groups", "Lcom/vk/sdk/api/groups/dto/GroupsGroupFull;", "(Ljava/util/List;ILcom/vk/sdk/api/messages/dto/MessagesChatRestrictions;Ljava/util/List;Ljava/util/List;)V", "getChatRestrictions", "()Lcom/vk/sdk/api/messages/dto/MessagesChatRestrictions;", "getCount", "()I", "getGroups", "()Ljava/util/List;", "getItems", "getProfiles", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MessagesGetConversationMembers {

    @SerializedName("chat_restrictions")
    @Nullable
    private final MessagesChatRestrictions chatRestrictions;

    @SerializedName("count")
    private final int count;

    @SerializedName("groups")
    @Nullable
    private final List<GroupsGroupFull> groups;

    @SerializedName("items")
    @NotNull
    private final List<MessagesConversationMember> items;

    @SerializedName("profiles")
    @Nullable
    private final List<UsersUserFull> profiles;

    public MessagesGetConversationMembers(@NotNull List<MessagesConversationMember> items, int i11, @Nullable MessagesChatRestrictions messagesChatRestrictions, @Nullable List<UsersUserFull> list, @Nullable List<GroupsGroupFull> list2) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.count = i11;
        this.chatRestrictions = messagesChatRestrictions;
        this.profiles = list;
        this.groups = list2;
    }

    public static /* synthetic */ MessagesGetConversationMembers copy$default(MessagesGetConversationMembers messagesGetConversationMembers, List list, int i11, MessagesChatRestrictions messagesChatRestrictions, List list2, List list3, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            list = messagesGetConversationMembers.items;
        }
        if ((i12 & 2) != 0) {
            i11 = messagesGetConversationMembers.count;
        }
        if ((i12 & 4) != 0) {
            messagesChatRestrictions = messagesGetConversationMembers.chatRestrictions;
        }
        if ((i12 & 8) != 0) {
            list2 = messagesGetConversationMembers.profiles;
        }
        if ((i12 & 16) != 0) {
            list3 = messagesGetConversationMembers.groups;
        }
        List list4 = list3;
        MessagesChatRestrictions messagesChatRestrictions2 = messagesChatRestrictions;
        return messagesGetConversationMembers.copy(list, i11, messagesChatRestrictions2, list2, list4);
    }

    @NotNull
    public final List<MessagesConversationMember> component1() {
        return this.items;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final MessagesChatRestrictions getChatRestrictions() {
        return this.chatRestrictions;
    }

    @Nullable
    public final List<UsersUserFull> component4() {
        return this.profiles;
    }

    @Nullable
    public final List<GroupsGroupFull> component5() {
        return this.groups;
    }

    @NotNull
    public final MessagesGetConversationMembers copy(@NotNull List<MessagesConversationMember> items, int count, @Nullable MessagesChatRestrictions chatRestrictions, @Nullable List<UsersUserFull> profiles, @Nullable List<GroupsGroupFull> groups) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new MessagesGetConversationMembers(items, count, chatRestrictions, profiles, groups);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesGetConversationMembers)) {
            return false;
        }
        MessagesGetConversationMembers messagesGetConversationMembers = (MessagesGetConversationMembers) other;
        return Intrinsics.areEqual(this.items, messagesGetConversationMembers.items) && this.count == messagesGetConversationMembers.count && Intrinsics.areEqual(this.chatRestrictions, messagesGetConversationMembers.chatRestrictions) && Intrinsics.areEqual(this.profiles, messagesGetConversationMembers.profiles) && Intrinsics.areEqual(this.groups, messagesGetConversationMembers.groups);
    }

    @Nullable
    public final MessagesChatRestrictions getChatRestrictions() {
        return this.chatRestrictions;
    }

    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final List<GroupsGroupFull> getGroups() {
        return this.groups;
    }

    @NotNull
    public final List<MessagesConversationMember> getItems() {
        return this.items;
    }

    @Nullable
    public final List<UsersUserFull> getProfiles() {
        return this.profiles;
    }

    public int hashCode() {
        int iHashCode = ((this.items.hashCode() * 31) + this.count) * 31;
        MessagesChatRestrictions messagesChatRestrictions = this.chatRestrictions;
        int iHashCode2 = (iHashCode + (messagesChatRestrictions == null ? 0 : messagesChatRestrictions.hashCode())) * 31;
        List<UsersUserFull> list = this.profiles;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<GroupsGroupFull> list2 = this.groups;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessagesGetConversationMembers(items=" + this.items + ", count=" + this.count + ", chatRestrictions=" + this.chatRestrictions + ", profiles=" + this.profiles + ", groups=" + this.groups + ")";
    }

    public /* synthetic */ MessagesGetConversationMembers(List list, int i11, MessagesChatRestrictions messagesChatRestrictions, List list2, List list3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i11, (i12 & 4) != 0 ? null : messagesChatRestrictions, (i12 & 8) != 0 ? null : list2, (i12 & 16) != 0 ? null : list3);
    }
}
