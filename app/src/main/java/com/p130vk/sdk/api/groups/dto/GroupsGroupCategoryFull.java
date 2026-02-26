package com.p130vk.sdk.api.groups.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006 "}, m57991d2 = {"Lcom/vk/sdk/api/groups/dto/GroupsGroupCategoryFull;", "", "id", "", "name", "", "pageCount", "pagePreviews", "", "Lcom/vk/sdk/api/groups/dto/GroupsGroup;", "subcategories", "Lcom/vk/sdk/api/groups/dto/GroupsGroupCategory;", "(ILjava/lang/String;ILjava/util/List;Ljava/util/List;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getPageCount", "getPagePreviews", "()Ljava/util/List;", "getSubcategories", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GroupsGroupCategoryFull {

    @SerializedName("id")
    private final int id;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("page_count")
    private final int pageCount;

    @SerializedName("page_previews")
    @NotNull
    private final List<GroupsGroup> pagePreviews;

    @SerializedName("subcategories")
    @Nullable
    private final List<GroupsGroupCategory> subcategories;

    public GroupsGroupCategoryFull(int i11, @NotNull String name, int i12, @NotNull List<GroupsGroup> pagePreviews, @Nullable List<GroupsGroupCategory> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pagePreviews, "pagePreviews");
        this.id = i11;
        this.name = name;
        this.pageCount = i12;
        this.pagePreviews = pagePreviews;
        this.subcategories = list;
    }

    public static /* synthetic */ GroupsGroupCategoryFull copy$default(GroupsGroupCategoryFull groupsGroupCategoryFull, int i11, String str, int i12, List list, List list2, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = groupsGroupCategoryFull.id;
        }
        if ((i13 & 2) != 0) {
            str = groupsGroupCategoryFull.name;
        }
        if ((i13 & 4) != 0) {
            i12 = groupsGroupCategoryFull.pageCount;
        }
        if ((i13 & 8) != 0) {
            list = groupsGroupCategoryFull.pagePreviews;
        }
        if ((i13 & 16) != 0) {
            list2 = groupsGroupCategoryFull.subcategories;
        }
        List list3 = list2;
        int i14 = i12;
        return groupsGroupCategoryFull.copy(i11, str, i14, list, list3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPageCount() {
        return this.pageCount;
    }

    @NotNull
    public final List<GroupsGroup> component4() {
        return this.pagePreviews;
    }

    @Nullable
    public final List<GroupsGroupCategory> component5() {
        return this.subcategories;
    }

    @NotNull
    public final GroupsGroupCategoryFull copy(int id2, @NotNull String name, int pageCount, @NotNull List<GroupsGroup> pagePreviews, @Nullable List<GroupsGroupCategory> subcategories) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pagePreviews, "pagePreviews");
        return new GroupsGroupCategoryFull(id2, name, pageCount, pagePreviews, subcategories);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupsGroupCategoryFull)) {
            return false;
        }
        GroupsGroupCategoryFull groupsGroupCategoryFull = (GroupsGroupCategoryFull) other;
        return this.id == groupsGroupCategoryFull.id && Intrinsics.areEqual(this.name, groupsGroupCategoryFull.name) && this.pageCount == groupsGroupCategoryFull.pageCount && Intrinsics.areEqual(this.pagePreviews, groupsGroupCategoryFull.pagePreviews) && Intrinsics.areEqual(this.subcategories, groupsGroupCategoryFull.subcategories);
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    @NotNull
    public final List<GroupsGroup> getPagePreviews() {
        return this.pagePreviews;
    }

    @Nullable
    public final List<GroupsGroupCategory> getSubcategories() {
        return this.subcategories;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id * 31) + this.name.hashCode()) * 31) + this.pageCount) * 31) + this.pagePreviews.hashCode()) * 31;
        List<GroupsGroupCategory> list = this.subcategories;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "GroupsGroupCategoryFull(id=" + this.id + ", name=" + this.name + ", pageCount=" + this.pageCount + ", pagePreviews=" + this.pagePreviews + ", subcategories=" + this.subcategories + ")";
    }

    public /* synthetic */ GroupsGroupCategoryFull(int i11, String str, int i12, List list, List list2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, i12, list, (i13 & 16) != 0 ? null : list2);
    }
}
