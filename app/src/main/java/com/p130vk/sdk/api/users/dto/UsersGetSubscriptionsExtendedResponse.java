package com.p130vk.sdk.api.users.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lcom/vk/sdk/api/users/dto/UsersGetSubscriptionsExtendedResponse;", "", "count", "", "items", "", "Lcom/vk/sdk/api/users/dto/UsersSubscriptionsItem;", "(ILjava/util/List;)V", "getCount", "()I", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UsersGetSubscriptionsExtendedResponse {

    @SerializedName("count")
    private final int count;

    @SerializedName("items")
    @NotNull
    private final List<UsersSubscriptionsItem> items;

    /* JADX WARN: Multi-variable type inference failed */
    public UsersGetSubscriptionsExtendedResponse(int i11, @NotNull List<? extends UsersSubscriptionsItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.count = i11;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UsersGetSubscriptionsExtendedResponse copy$default(UsersGetSubscriptionsExtendedResponse usersGetSubscriptionsExtendedResponse, int i11, List list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = usersGetSubscriptionsExtendedResponse.count;
        }
        if ((i12 & 2) != 0) {
            list = usersGetSubscriptionsExtendedResponse.items;
        }
        return usersGetSubscriptionsExtendedResponse.copy(i11, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<UsersSubscriptionsItem> component2() {
        return this.items;
    }

    @NotNull
    public final UsersGetSubscriptionsExtendedResponse copy(int count, @NotNull List<? extends UsersSubscriptionsItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new UsersGetSubscriptionsExtendedResponse(count, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsersGetSubscriptionsExtendedResponse)) {
            return false;
        }
        UsersGetSubscriptionsExtendedResponse usersGetSubscriptionsExtendedResponse = (UsersGetSubscriptionsExtendedResponse) other;
        return this.count == usersGetSubscriptionsExtendedResponse.count && Intrinsics.areEqual(this.items, usersGetSubscriptionsExtendedResponse.items);
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final List<UsersSubscriptionsItem> getItems() {
        return this.items;
    }

    public int hashCode() {
        return (this.count * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "UsersGetSubscriptionsExtendedResponse(count=" + this.count + ", items=" + this.items + ")";
    }
}
