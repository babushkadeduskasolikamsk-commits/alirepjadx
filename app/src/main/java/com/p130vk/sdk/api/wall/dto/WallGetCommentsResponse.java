package com.p130vk.sdk.api.wall.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u000eJX\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0015\u0010\u000eR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0018\u0010\u000e¨\u0006&"}, m57991d2 = {"Lcom/vk/sdk/api/wall/dto/WallGetCommentsResponse;", "", "count", "", "items", "", "Lcom/vk/sdk/api/wall/dto/WallWallComment;", "currentLevelCount", "canPost", "", "showReplyButton", "groupsCanPost", "(ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getCanPost", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCount", "()I", "getCurrentLevelCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGroupsCanPost", "getItems", "()Ljava/util/List;", "getShowReplyButton", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/vk/sdk/api/wall/dto/WallGetCommentsResponse;", "equals", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WallGetCommentsResponse {

    @SerializedName("can_post")
    @Nullable
    private final Boolean canPost;

    @SerializedName("count")
    private final int count;

    @SerializedName("current_level_count")
    @Nullable
    private final Integer currentLevelCount;

    @SerializedName("groups_can_post")
    @Nullable
    private final Boolean groupsCanPost;

    @SerializedName("items")
    @NotNull
    private final List<WallWallComment> items;

    @SerializedName("show_reply_button")
    @Nullable
    private final Boolean showReplyButton;

    public WallGetCommentsResponse(int i11, @NotNull List<WallWallComment> items, @Nullable Integer num, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.count = i11;
        this.items = items;
        this.currentLevelCount = num;
        this.canPost = bool;
        this.showReplyButton = bool2;
        this.groupsCanPost = bool3;
    }

    public static /* synthetic */ WallGetCommentsResponse copy$default(WallGetCommentsResponse wallGetCommentsResponse, int i11, List list, Integer num, Boolean bool, Boolean bool2, Boolean bool3, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = wallGetCommentsResponse.count;
        }
        if ((i12 & 2) != 0) {
            list = wallGetCommentsResponse.items;
        }
        if ((i12 & 4) != 0) {
            num = wallGetCommentsResponse.currentLevelCount;
        }
        if ((i12 & 8) != 0) {
            bool = wallGetCommentsResponse.canPost;
        }
        if ((i12 & 16) != 0) {
            bool2 = wallGetCommentsResponse.showReplyButton;
        }
        if ((i12 & 32) != 0) {
            bool3 = wallGetCommentsResponse.groupsCanPost;
        }
        Boolean bool4 = bool2;
        Boolean bool5 = bool3;
        return wallGetCommentsResponse.copy(i11, list, num, bool, bool4, bool5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<WallWallComment> component2() {
        return this.items;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getCurrentLevelCount() {
        return this.currentLevelCount;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Boolean getCanPost() {
        return this.canPost;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Boolean getShowReplyButton() {
        return this.showReplyButton;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Boolean getGroupsCanPost() {
        return this.groupsCanPost;
    }

    @NotNull
    public final WallGetCommentsResponse copy(int count, @NotNull List<WallWallComment> items, @Nullable Integer currentLevelCount, @Nullable Boolean canPost, @Nullable Boolean showReplyButton, @Nullable Boolean groupsCanPost) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new WallGetCommentsResponse(count, items, currentLevelCount, canPost, showReplyButton, groupsCanPost);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WallGetCommentsResponse)) {
            return false;
        }
        WallGetCommentsResponse wallGetCommentsResponse = (WallGetCommentsResponse) other;
        return this.count == wallGetCommentsResponse.count && Intrinsics.areEqual(this.items, wallGetCommentsResponse.items) && Intrinsics.areEqual(this.currentLevelCount, wallGetCommentsResponse.currentLevelCount) && Intrinsics.areEqual(this.canPost, wallGetCommentsResponse.canPost) && Intrinsics.areEqual(this.showReplyButton, wallGetCommentsResponse.showReplyButton) && Intrinsics.areEqual(this.groupsCanPost, wallGetCommentsResponse.groupsCanPost);
    }

    @Nullable
    public final Boolean getCanPost() {
        return this.canPost;
    }

    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final Integer getCurrentLevelCount() {
        return this.currentLevelCount;
    }

    @Nullable
    public final Boolean getGroupsCanPost() {
        return this.groupsCanPost;
    }

    @NotNull
    public final List<WallWallComment> getItems() {
        return this.items;
    }

    @Nullable
    public final Boolean getShowReplyButton() {
        return this.showReplyButton;
    }

    public int hashCode() {
        int iHashCode = ((this.count * 31) + this.items.hashCode()) * 31;
        Integer num = this.currentLevelCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.canPost;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.showReplyButton;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.groupsCanPost;
        return iHashCode4 + (bool3 != null ? bool3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WallGetCommentsResponse(count=" + this.count + ", items=" + this.items + ", currentLevelCount=" + this.currentLevelCount + ", canPost=" + this.canPost + ", showReplyButton=" + this.showReplyButton + ", groupsCanPost=" + this.groupsCanPost + ")";
    }

    public /* synthetic */ WallGetCommentsResponse(int i11, List list, Integer num, Boolean bool, Boolean bool2, Boolean bool3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, list, (i12 & 4) != 0 ? null : num, (i12 & 8) != 0 ? null : bool, (i12 & 16) != 0 ? null : bool2, (i12 & 32) != 0 ? null : bool3);
    }
}
