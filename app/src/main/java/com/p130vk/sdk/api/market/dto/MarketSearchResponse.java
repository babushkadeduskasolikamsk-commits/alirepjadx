package com.p130vk.sdk.api.market.dto;

import com.google.gson.annotations.SerializedName;
import com.p130vk.sdk.api.groups.dto.GroupsGroupFull;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, m57991d2 = {"Lcom/vk/sdk/api/market/dto/MarketSearchResponse;", "", "count", "", "viewType", "Lcom/vk/sdk/api/market/dto/MarketServicesViewType;", "items", "", "Lcom/vk/sdk/api/market/dto/MarketMarketItem;", "variants", "groups", "Lcom/vk/sdk/api/groups/dto/GroupsGroupFull;", "(ILcom/vk/sdk/api/market/dto/MarketServicesViewType;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCount", "()I", "getGroups", "()Ljava/util/List;", "getItems", "getVariants", "getViewType", "()Lcom/vk/sdk/api/market/dto/MarketServicesViewType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MarketSearchResponse {

    @SerializedName("count")
    private final int count;

    @SerializedName("groups")
    @Nullable
    private final List<GroupsGroupFull> groups;

    @SerializedName("items")
    @NotNull
    private final List<MarketMarketItem> items;

    @SerializedName("variants")
    @Nullable
    private final List<MarketMarketItem> variants;

    @SerializedName("view_type")
    @NotNull
    private final MarketServicesViewType viewType;

    public MarketSearchResponse(int i11, @NotNull MarketServicesViewType viewType, @NotNull List<MarketMarketItem> items, @Nullable List<MarketMarketItem> list, @Nullable List<GroupsGroupFull> list2) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(items, "items");
        this.count = i11;
        this.viewType = viewType;
        this.items = items;
        this.variants = list;
        this.groups = list2;
    }

    public static /* synthetic */ MarketSearchResponse copy$default(MarketSearchResponse marketSearchResponse, int i11, MarketServicesViewType marketServicesViewType, List list, List list2, List list3, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = marketSearchResponse.count;
        }
        if ((i12 & 2) != 0) {
            marketServicesViewType = marketSearchResponse.viewType;
        }
        if ((i12 & 4) != 0) {
            list = marketSearchResponse.items;
        }
        if ((i12 & 8) != 0) {
            list2 = marketSearchResponse.variants;
        }
        if ((i12 & 16) != 0) {
            list3 = marketSearchResponse.groups;
        }
        List list4 = list3;
        List list5 = list;
        return marketSearchResponse.copy(i11, marketServicesViewType, list5, list2, list4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final MarketServicesViewType getViewType() {
        return this.viewType;
    }

    @NotNull
    public final List<MarketMarketItem> component3() {
        return this.items;
    }

    @Nullable
    public final List<MarketMarketItem> component4() {
        return this.variants;
    }

    @Nullable
    public final List<GroupsGroupFull> component5() {
        return this.groups;
    }

    @NotNull
    public final MarketSearchResponse copy(int count, @NotNull MarketServicesViewType viewType, @NotNull List<MarketMarketItem> items, @Nullable List<MarketMarketItem> variants, @Nullable List<GroupsGroupFull> groups) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(items, "items");
        return new MarketSearchResponse(count, viewType, items, variants, groups);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketSearchResponse)) {
            return false;
        }
        MarketSearchResponse marketSearchResponse = (MarketSearchResponse) other;
        return this.count == marketSearchResponse.count && this.viewType == marketSearchResponse.viewType && Intrinsics.areEqual(this.items, marketSearchResponse.items) && Intrinsics.areEqual(this.variants, marketSearchResponse.variants) && Intrinsics.areEqual(this.groups, marketSearchResponse.groups);
    }

    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final List<GroupsGroupFull> getGroups() {
        return this.groups;
    }

    @NotNull
    public final List<MarketMarketItem> getItems() {
        return this.items;
    }

    @Nullable
    public final List<MarketMarketItem> getVariants() {
        return this.variants;
    }

    @NotNull
    public final MarketServicesViewType getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        int iHashCode = ((((this.count * 31) + this.viewType.hashCode()) * 31) + this.items.hashCode()) * 31;
        List<MarketMarketItem> list = this.variants;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<GroupsGroupFull> list2 = this.groups;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MarketSearchResponse(count=" + this.count + ", viewType=" + this.viewType + ", items=" + this.items + ", variants=" + this.variants + ", groups=" + this.groups + ")";
    }

    public /* synthetic */ MarketSearchResponse(int i11, MarketServicesViewType marketServicesViewType, List list, List list2, List list3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, marketServicesViewType, list, (i12 & 8) != 0 ? null : list2, (i12 & 16) != 0 ? null : list3);
    }
}
