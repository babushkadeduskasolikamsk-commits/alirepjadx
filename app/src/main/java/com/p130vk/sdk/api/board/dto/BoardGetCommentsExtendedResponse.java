package com.p130vk.sdk.api.board.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.groups.dto.GroupsGroup;
import com.p130vk.sdk.api.users.dto.UsersUser;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\fHÆ\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006\""}, m57991d2 = {"Lcom/vk/sdk/api/board/dto/BoardGetCommentsExtendedResponse;", "", "count", "", "items", "", "Lcom/vk/sdk/api/board/dto/BoardTopicComment;", "profiles", "Lcom/vk/sdk/api/users/dto/UsersUser;", "groups", "Lcom/vk/sdk/api/groups/dto/GroupsGroup;", "poll", "Lcom/vk/sdk/api/board/dto/BoardTopicPoll;", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/vk/sdk/api/board/dto/BoardTopicPoll;)V", "getCount", "()I", "getGroups", "()Ljava/util/List;", "getItems", "getPoll", "()Lcom/vk/sdk/api/board/dto/BoardTopicPoll;", "getProfiles", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BoardGetCommentsExtendedResponse {

    @SerializedName("count")
    private final int count;

    @SerializedName("groups")
    @NotNull
    private final List<GroupsGroup> groups;

    @SerializedName("items")
    @NotNull
    private final List<BoardTopicComment> items;

    @SerializedName("poll")
    @Nullable
    private final BoardTopicPoll poll;

    @SerializedName("profiles")
    @NotNull
    private final List<UsersUser> profiles;

    public BoardGetCommentsExtendedResponse(int i11, @NotNull List<BoardTopicComment> items, @NotNull List<UsersUser> profiles, @NotNull List<GroupsGroup> groups, @Nullable BoardTopicPoll boardTopicPoll) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        Intrinsics.checkNotNullParameter(groups, "groups");
        this.count = i11;
        this.items = items;
        this.profiles = profiles;
        this.groups = groups;
        this.poll = boardTopicPoll;
    }

    public static /* synthetic */ BoardGetCommentsExtendedResponse copy$default(BoardGetCommentsExtendedResponse boardGetCommentsExtendedResponse, int i11, List list, List list2, List list3, BoardTopicPoll boardTopicPoll, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = boardGetCommentsExtendedResponse.count;
        }
        if ((i12 & 2) != 0) {
            list = boardGetCommentsExtendedResponse.items;
        }
        if ((i12 & 4) != 0) {
            list2 = boardGetCommentsExtendedResponse.profiles;
        }
        if ((i12 & 8) != 0) {
            list3 = boardGetCommentsExtendedResponse.groups;
        }
        if ((i12 & 16) != 0) {
            boardTopicPoll = boardGetCommentsExtendedResponse.poll;
        }
        BoardTopicPoll boardTopicPoll2 = boardTopicPoll;
        List list4 = list2;
        return boardGetCommentsExtendedResponse.copy(i11, list, list4, list3, boardTopicPoll2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<BoardTopicComment> component2() {
        return this.items;
    }

    @NotNull
    public final List<UsersUser> component3() {
        return this.profiles;
    }

    @NotNull
    public final List<GroupsGroup> component4() {
        return this.groups;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final BoardTopicPoll getPoll() {
        return this.poll;
    }

    @NotNull
    public final BoardGetCommentsExtendedResponse copy(int count, @NotNull List<BoardTopicComment> items, @NotNull List<UsersUser> profiles, @NotNull List<GroupsGroup> groups, @Nullable BoardTopicPoll poll) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        Intrinsics.checkNotNullParameter(groups, "groups");
        return new BoardGetCommentsExtendedResponse(count, items, profiles, groups, poll);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoardGetCommentsExtendedResponse)) {
            return false;
        }
        BoardGetCommentsExtendedResponse boardGetCommentsExtendedResponse = (BoardGetCommentsExtendedResponse) other;
        return this.count == boardGetCommentsExtendedResponse.count && Intrinsics.areEqual(this.items, boardGetCommentsExtendedResponse.items) && Intrinsics.areEqual(this.profiles, boardGetCommentsExtendedResponse.profiles) && Intrinsics.areEqual(this.groups, boardGetCommentsExtendedResponse.groups) && Intrinsics.areEqual(this.poll, boardGetCommentsExtendedResponse.poll);
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<GroupsGroup> getGroups() {
        return this.groups;
    }

    @NotNull
    public final List<BoardTopicComment> getItems() {
        return this.items;
    }

    @Nullable
    public final BoardTopicPoll getPoll() {
        return this.poll;
    }

    @NotNull
    public final List<UsersUser> getProfiles() {
        return this.profiles;
    }

    public int hashCode() {
        int iHashCode = ((((((this.count * 31) + this.items.hashCode()) * 31) + this.profiles.hashCode()) * 31) + this.groups.hashCode()) * 31;
        BoardTopicPoll boardTopicPoll = this.poll;
        return iHashCode + (boardTopicPoll == null ? 0 : boardTopicPoll.hashCode());
    }

    @NotNull
    public String toString() {
        return "BoardGetCommentsExtendedResponse(count=" + this.count + ", items=" + this.items + ", profiles=" + this.profiles + ", groups=" + this.groups + ", poll=" + this.poll + ")";
    }

    public /* synthetic */ BoardGetCommentsExtendedResponse(int i11, List list, List list2, List list3, BoardTopicPoll boardTopicPoll, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, list, list2, list3, (i12 & 16) != 0 ? null : boardTopicPoll);
    }
}
