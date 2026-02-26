package com.p130vk.sdk.api.stories.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.groups.dto.GroupsGroup;
import com.p130vk.sdk.api.users.dto.UsersUserFull;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0014JX\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006#"}, m57991d2 = {"Lcom/vk/sdk/api/stories/dto/StoriesGetV5113Response;", "", "count", "", "items", "", "Lcom/vk/sdk/api/stories/dto/StoriesFeedItem;", "profiles", "Lcom/vk/sdk/api/users/dto/UsersUserFull;", "groups", "Lcom/vk/sdk/api/groups/dto/GroupsGroup;", "needUploadScreen", "", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)V", "getCount", "()I", "getGroups", "()Ljava/util/List;", "getItems", "getNeedUploadScreen", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getProfiles", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)Lcom/vk/sdk/api/stories/dto/StoriesGetV5113Response;", "equals", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StoriesGetV5113Response {

    @SerializedName("count")
    private final int count;

    @SerializedName("groups")
    @Nullable
    private final List<GroupsGroup> groups;

    @SerializedName("items")
    @NotNull
    private final List<StoriesFeedItem> items;

    @SerializedName("need_upload_screen")
    @Nullable
    private final Boolean needUploadScreen;

    @SerializedName("profiles")
    @Nullable
    private final List<UsersUserFull> profiles;

    public StoriesGetV5113Response(int i11, @NotNull List<StoriesFeedItem> items, @Nullable List<UsersUserFull> list, @Nullable List<GroupsGroup> list2, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.count = i11;
        this.items = items;
        this.profiles = list;
        this.groups = list2;
        this.needUploadScreen = bool;
    }

    public static /* synthetic */ StoriesGetV5113Response copy$default(StoriesGetV5113Response storiesGetV5113Response, int i11, List list, List list2, List list3, Boolean bool, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = storiesGetV5113Response.count;
        }
        if ((i12 & 2) != 0) {
            list = storiesGetV5113Response.items;
        }
        if ((i12 & 4) != 0) {
            list2 = storiesGetV5113Response.profiles;
        }
        if ((i12 & 8) != 0) {
            list3 = storiesGetV5113Response.groups;
        }
        if ((i12 & 16) != 0) {
            bool = storiesGetV5113Response.needUploadScreen;
        }
        Boolean bool2 = bool;
        List list4 = list2;
        return storiesGetV5113Response.copy(i11, list, list4, list3, bool2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<StoriesFeedItem> component2() {
        return this.items;
    }

    @Nullable
    public final List<UsersUserFull> component3() {
        return this.profiles;
    }

    @Nullable
    public final List<GroupsGroup> component4() {
        return this.groups;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Boolean getNeedUploadScreen() {
        return this.needUploadScreen;
    }

    @NotNull
    public final StoriesGetV5113Response copy(int count, @NotNull List<StoriesFeedItem> items, @Nullable List<UsersUserFull> profiles, @Nullable List<GroupsGroup> groups, @Nullable Boolean needUploadScreen) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new StoriesGetV5113Response(count, items, profiles, groups, needUploadScreen);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoriesGetV5113Response)) {
            return false;
        }
        StoriesGetV5113Response storiesGetV5113Response = (StoriesGetV5113Response) other;
        return this.count == storiesGetV5113Response.count && Intrinsics.areEqual(this.items, storiesGetV5113Response.items) && Intrinsics.areEqual(this.profiles, storiesGetV5113Response.profiles) && Intrinsics.areEqual(this.groups, storiesGetV5113Response.groups) && Intrinsics.areEqual(this.needUploadScreen, storiesGetV5113Response.needUploadScreen);
    }

    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final List<GroupsGroup> getGroups() {
        return this.groups;
    }

    @NotNull
    public final List<StoriesFeedItem> getItems() {
        return this.items;
    }

    @Nullable
    public final Boolean getNeedUploadScreen() {
        return this.needUploadScreen;
    }

    @Nullable
    public final List<UsersUserFull> getProfiles() {
        return this.profiles;
    }

    public int hashCode() {
        int iHashCode = ((this.count * 31) + this.items.hashCode()) * 31;
        List<UsersUserFull> list = this.profiles;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<GroupsGroup> list2 = this.groups;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.needUploadScreen;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StoriesGetV5113Response(count=" + this.count + ", items=" + this.items + ", profiles=" + this.profiles + ", groups=" + this.groups + ", needUploadScreen=" + this.needUploadScreen + ")";
    }

    public /* synthetic */ StoriesGetV5113Response(int i11, List list, List list2, List list3, Boolean bool, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, list, (i12 & 4) != 0 ? null : list2, (i12 & 8) != 0 ? null : list3, (i12 & 16) != 0 ? null : bool);
    }
}
