package com.p130vk.sdk.api.photos.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.groups.dto.GroupsGroupFull;
import com.p130vk.sdk.api.users.dto.UsersUserFull;
import com.p130vk.sdk.api.wall.dto.WallWallComment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014JT\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, m57991d2 = {"Lcom/vk/sdk/api/photos/dto/PhotosGetCommentsExtendedResponse;", "", "count", "", "items", "", "Lcom/vk/sdk/api/wall/dto/WallWallComment;", "profiles", "Lcom/vk/sdk/api/users/dto/UsersUserFull;", "groups", "Lcom/vk/sdk/api/groups/dto/GroupsGroupFull;", "realOffset", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "getCount", "()I", "getGroups", "()Ljava/util/List;", "getItems", "getProfiles", "getRealOffset", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)Lcom/vk/sdk/api/photos/dto/PhotosGetCommentsExtendedResponse;", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PhotosGetCommentsExtendedResponse {

    @SerializedName("count")
    private final int count;

    @SerializedName("groups")
    @NotNull
    private final List<GroupsGroupFull> groups;

    @SerializedName("items")
    @NotNull
    private final List<WallWallComment> items;

    @SerializedName("profiles")
    @NotNull
    private final List<UsersUserFull> profiles;

    @SerializedName("real_offset")
    @Nullable
    private final Integer realOffset;

    public PhotosGetCommentsExtendedResponse(int i11, @NotNull List<WallWallComment> items, @NotNull List<UsersUserFull> profiles, @NotNull List<GroupsGroupFull> groups, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        Intrinsics.checkNotNullParameter(groups, "groups");
        this.count = i11;
        this.items = items;
        this.profiles = profiles;
        this.groups = groups;
        this.realOffset = num;
    }

    public static /* synthetic */ PhotosGetCommentsExtendedResponse copy$default(PhotosGetCommentsExtendedResponse photosGetCommentsExtendedResponse, int i11, List list, List list2, List list3, Integer num, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = photosGetCommentsExtendedResponse.count;
        }
        if ((i12 & 2) != 0) {
            list = photosGetCommentsExtendedResponse.items;
        }
        if ((i12 & 4) != 0) {
            list2 = photosGetCommentsExtendedResponse.profiles;
        }
        if ((i12 & 8) != 0) {
            list3 = photosGetCommentsExtendedResponse.groups;
        }
        if ((i12 & 16) != 0) {
            num = photosGetCommentsExtendedResponse.realOffset;
        }
        Integer num2 = num;
        List list4 = list2;
        return photosGetCommentsExtendedResponse.copy(i11, list, list4, list3, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<WallWallComment> component2() {
        return this.items;
    }

    @NotNull
    public final List<UsersUserFull> component3() {
        return this.profiles;
    }

    @NotNull
    public final List<GroupsGroupFull> component4() {
        return this.groups;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Integer getRealOffset() {
        return this.realOffset;
    }

    @NotNull
    public final PhotosGetCommentsExtendedResponse copy(int count, @NotNull List<WallWallComment> items, @NotNull List<UsersUserFull> profiles, @NotNull List<GroupsGroupFull> groups, @Nullable Integer realOffset) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        Intrinsics.checkNotNullParameter(groups, "groups");
        return new PhotosGetCommentsExtendedResponse(count, items, profiles, groups, realOffset);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotosGetCommentsExtendedResponse)) {
            return false;
        }
        PhotosGetCommentsExtendedResponse photosGetCommentsExtendedResponse = (PhotosGetCommentsExtendedResponse) other;
        return this.count == photosGetCommentsExtendedResponse.count && Intrinsics.areEqual(this.items, photosGetCommentsExtendedResponse.items) && Intrinsics.areEqual(this.profiles, photosGetCommentsExtendedResponse.profiles) && Intrinsics.areEqual(this.groups, photosGetCommentsExtendedResponse.groups) && Intrinsics.areEqual(this.realOffset, photosGetCommentsExtendedResponse.realOffset);
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<GroupsGroupFull> getGroups() {
        return this.groups;
    }

    @NotNull
    public final List<WallWallComment> getItems() {
        return this.items;
    }

    @NotNull
    public final List<UsersUserFull> getProfiles() {
        return this.profiles;
    }

    @Nullable
    public final Integer getRealOffset() {
        return this.realOffset;
    }

    public int hashCode() {
        int iHashCode = ((((((this.count * 31) + this.items.hashCode()) * 31) + this.profiles.hashCode()) * 31) + this.groups.hashCode()) * 31;
        Integer num = this.realOffset;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "PhotosGetCommentsExtendedResponse(count=" + this.count + ", items=" + this.items + ", profiles=" + this.profiles + ", groups=" + this.groups + ", realOffset=" + this.realOffset + ")";
    }

    public /* synthetic */ PhotosGetCommentsExtendedResponse(int i11, List list, List list2, List list3, Integer num, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, list, list2, list3, (i12 & 16) != 0 ? null : num);
    }
}
