package com.p130vk.sdk.api.apps.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.users.dto.UsersUserFull;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m57991d2 = {"Lcom/vk/sdk/api/apps/dto/AppsGetFriendsListExtendedResponse;", "", "count", "", "items", "", "Lcom/vk/sdk/api/users/dto/UsersUserFull;", "(ILjava/util/List;)V", "getCount", "()I", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AppsGetFriendsListExtendedResponse {

    @SerializedName("count")
    private final int count;

    @SerializedName("items")
    @Nullable
    private final List<UsersUserFull> items;

    public AppsGetFriendsListExtendedResponse(int i11, @Nullable List<UsersUserFull> list) {
        this.count = i11;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppsGetFriendsListExtendedResponse copy$default(AppsGetFriendsListExtendedResponse appsGetFriendsListExtendedResponse, int i11, List list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = appsGetFriendsListExtendedResponse.count;
        }
        if ((i12 & 2) != 0) {
            list = appsGetFriendsListExtendedResponse.items;
        }
        return appsGetFriendsListExtendedResponse.copy(i11, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final List<UsersUserFull> component2() {
        return this.items;
    }

    @NotNull
    public final AppsGetFriendsListExtendedResponse copy(int count, @Nullable List<UsersUserFull> items) {
        return new AppsGetFriendsListExtendedResponse(count, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppsGetFriendsListExtendedResponse)) {
            return false;
        }
        AppsGetFriendsListExtendedResponse appsGetFriendsListExtendedResponse = (AppsGetFriendsListExtendedResponse) other;
        return this.count == appsGetFriendsListExtendedResponse.count && Intrinsics.areEqual(this.items, appsGetFriendsListExtendedResponse.items);
    }

    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final List<UsersUserFull> getItems() {
        return this.items;
    }

    public int hashCode() {
        int i11 = this.count * 31;
        List<UsersUserFull> list = this.items;
        return i11 + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "AppsGetFriendsListExtendedResponse(count=" + this.count + ", items=" + this.items + ")";
    }

    public /* synthetic */ AppsGetFriendsListExtendedResponse(int i11, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i12 & 2) != 0 ? null : list);
    }
}
