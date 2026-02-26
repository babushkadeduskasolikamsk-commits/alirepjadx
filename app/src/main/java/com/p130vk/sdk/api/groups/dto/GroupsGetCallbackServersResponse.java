package com.p130vk.sdk.api.groups.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lcom/vk/sdk/api/groups/dto/GroupsGetCallbackServersResponse;", "", "count", "", "items", "", "Lcom/vk/sdk/api/groups/dto/GroupsCallbackServer;", "(ILjava/util/List;)V", "getCount", "()I", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GroupsGetCallbackServersResponse {

    @SerializedName("count")
    private final int count;

    @SerializedName("items")
    @NotNull
    private final List<GroupsCallbackServer> items;

    public GroupsGetCallbackServersResponse(int i11, @NotNull List<GroupsCallbackServer> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.count = i11;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GroupsGetCallbackServersResponse copy$default(GroupsGetCallbackServersResponse groupsGetCallbackServersResponse, int i11, List list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = groupsGetCallbackServersResponse.count;
        }
        if ((i12 & 2) != 0) {
            list = groupsGetCallbackServersResponse.items;
        }
        return groupsGetCallbackServersResponse.copy(i11, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<GroupsCallbackServer> component2() {
        return this.items;
    }

    @NotNull
    public final GroupsGetCallbackServersResponse copy(int count, @NotNull List<GroupsCallbackServer> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new GroupsGetCallbackServersResponse(count, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupsGetCallbackServersResponse)) {
            return false;
        }
        GroupsGetCallbackServersResponse groupsGetCallbackServersResponse = (GroupsGetCallbackServersResponse) other;
        return this.count == groupsGetCallbackServersResponse.count && Intrinsics.areEqual(this.items, groupsGetCallbackServersResponse.items);
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<GroupsCallbackServer> getItems() {
        return this.items;
    }

    public int hashCode() {
        return (this.count * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "GroupsGetCallbackServersResponse(count=" + this.count + ", items=" + this.items + ")";
    }
}
